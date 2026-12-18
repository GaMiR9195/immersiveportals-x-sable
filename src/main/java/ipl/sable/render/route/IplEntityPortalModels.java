package ipl.sable.render.route;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.entity.PartEntity;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3d;
import org.joml.Matrix3f;
import org.joml.Matrix4d;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import qouteall.imm_ptl.core.ClientWorldLoader;
import qouteall.imm_ptl.core.IPGlobal;
import qouteall.imm_ptl.core.McHelper;
import qouteall.imm_ptl.core.compat.EntityCullingCompat;
import qouteall.imm_ptl.core.compat.iris_compatibility.IrisInterface;
import qouteall.imm_ptl.core.ducks.IEWorldRenderer;
import qouteall.imm_ptl.core.portal.Mirror;
import qouteall.imm_ptl.core.portal.Portal;
import qouteall.imm_ptl.core.render.CrossPortalEntityRenderer;
import qouteall.imm_ptl.core.render.FrontClipping;
import qouteall.imm_ptl.core.render.context_management.PortalRendering;
import qouteall.imm_ptl.core.render.context_management.RenderStates;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Predicate;

/**
 * Geometry-driven cross-portal model routing for entities, held items, and custom animations.
 *
 * <p>Records candidate entities near portal openings once per render frame in their home world
 * space, measures their actual rendered vertex extent, and cuts primitives across finite portal
 * openings via {@link IplRouteSolver} and {@link IplRoutedModel}. Custom animations (EMF, ETF,
 * GeckoLib, PlayerAnimator) execute once per frame with zero lag across all portal passes.
 *
 * <p>The first-person player is drawn in its own view only when a mod asks for its body there
 * (first-person body mods): that draw is recorded and routed like any model, so the body passes
 * portals as seen from the eyes, while views from outside keep the third-person model.
 */
@OnlyIn(Dist.CLIENT)
public final class IplEntityPortalModels {

	private static final Logger LOG = LoggerFactory.getLogger("ipl-entity-portal-models");

	private static final double LIVE_CAPTURE_REACH = 6.0;
	private static final double PROBE_REACH = 16.0;
	private static final double LARGE_ENTITY_PROBE_REACH = 24.0;
	private static final double ROUTE_MARGIN = 1.0;
	private static final double RELEASE_MARGIN = 2.0;
	private static final double ANIMATION_SLACK = 0.6;
	private static final long RETRY_FRAMES = 600L;

	/** Draws an entity relative to a camera point into a buffer source. */
	@FunctionalInterface
	public interface EntityDraw {
		void draw(double cameraX, double cameraY, double cameraZ, MultiBufferSource buffers);
	}

	/** How a frame of the first-person player shows it in the pass being drawn. */
	private enum SelfView { HIDDEN, EYES, OUTSIDE }

	/** A model of an entry and the frames of it a pass draws (all when null). */
	private record Drawn(IplRoutedModel model, @Nullable Predicate<IplRouteFrame> filter) {}

	private static final class Pass {
		final ClientLevel level;
		final Vec3 camera;
		final float partialTick;
		final Set<Entity> written = Collections.newSetFromMap(new IdentityHashMap<>());

		Pass(ClientLevel level, Vec3 camera, float partialTick) {
			this.level = level;
			this.camera = camera;
			this.partialTick = partialTick;
		}
	}

	private static final class Candidate {
		final Entity entity;
		final ClientLevel level;
		final Vector3d anchorPoint;
		final AABB playerBox;
		final AABB searchBox;
		final double motionLead;
		final boolean firstPersonSelf;
		@Nullable Entry entry;
		/** The first-person body a mod drew in the player's view this frame. */
		@Nullable IplRoutedModel body;
		boolean evaluated;

		Candidate(Entity entity, ClientLevel level, Vector3d anchorPoint, AABB playerBox,
				  AABB searchBox, double motionLead, boolean firstPersonSelf) {
			this.entity = entity;
			this.level = level;
			this.anchorPoint = anchorPoint;
			this.playerBox = playerBox;
			this.searchBox = searchBox;
			this.motionLead = motionLead;
			this.firstPersonSelf = firstPersonSelf;
		}
	}

	private static final class Entry {
		final Candidate candidate;
		final IplRoutedModel model;
		final boolean fallbackDirect;

		Entry(Candidate candidate, IplRoutedModel model, boolean fallbackDirect) {
			this.candidate = candidate;
			this.model = model;
			this.fallbackDirect = fallbackDirect;
		}
	}

	private static final ArrayDeque<Pass> PASSES = new ArrayDeque<>();
	private static final List<Candidate> CANDIDATES = new ArrayList<>();
	private static final Map<Entity, Candidate> BY_ENTITY = new IdentityHashMap<>();
	private static final Map<Entity, IplRouteMemory> MEMORY = new WeakHashMap<>();
	private static final Map<Entity, IplRouteMemory> BODY_MEMORY = new WeakHashMap<>();
	private static final Map<Entity, Long> UNROUTABLE = new WeakHashMap<>();
	private static final Set<EntityType<?>> LOGGED_FAILURES = new HashSet<>();
	private static int captureDepth;
	/** Origin the model being recorded is drawn around (its camera position), null outside recording. */
	@Nullable
	private static Vec3 captureOrigin;
	private static long frameEpoch;
	private static long candidatesEpoch = Long.MIN_VALUE;
	private static int expectedFrameIndex = Integer.MIN_VALUE;

	private IplEntityPortalModels() {}

	public static boolean isCapturing() {
		return captureDepth > 0;
	}

	@Nullable
	public static Vec3 captureOrigin() {
		return captureOrigin;
	}

	public static void cleanUp() {
		PASSES.clear();
		CANDIDATES.clear();
		BY_ENTITY.clear();
		MEMORY.clear();
		BODY_MEMORY.clear();
		UNROUTABLE.clear();
		candidatesEpoch = Long.MIN_VALUE;
		expectedFrameIndex = Integer.MIN_VALUE;
	}

	/** Called once per render frame (and after mid-frame teleports) from {@link CrossPortalEntityRenderer#updateCrossings}. */
	public static void onFrameStart(float partialTick) {
		frameEpoch++;
		expectedFrameIndex = RenderStates.frameIndex + 1;
		candidatesEpoch = Long.MIN_VALUE;
		CANDIDATES.clear();
		BY_ENTITY.clear();
	}

	public static void beginPass(@Nullable ClientLevel level, Vec3 camera, float partialTick) {
		if (level == null) return;
		PASSES.addLast(new Pass(level, camera, partialTick));
	}

	public static void endPass(@Nullable ClientLevel level) {
		if (level == null) return;
		for (Iterator<Pass> it = PASSES.descendingIterator(); it.hasNext(); ) {
			if (it.next().level == level) {
				it.remove();
				return;
			}
		}
	}

	/**
	 * Intercepts {@code LevelRenderer.renderEntity} in the normal entity loop: replays the near-side
	 * piece of a routed entity once (preserving glowing {@code OutlineBufferSource}) or falls back to
	 * direct rendering when unrouted.
	 */
	public static void renderInLevelPass(
		Entity entity, float partialTick, PoseStack poseStack, MultiBufferSource buffers, Vec3 camera, EntityDraw draw
	) {
		Runnable originalDraw = () -> draw.draw(camera.x, camera.y, camera.z, buffers);
		if (captureDepth > 0 || !isEnabled() || IrisInterface.invoker.isRenderingShadowMap()) {
			originalDraw.run();
			return;
		}
		Pass pass = PASSES.peekLast();
		if (pass == null) {
			originalDraw.run();
			return;
		}
		ensureCandidates(partialTick);
		Candidate candidate = BY_ENTITY.get(entity);
		if (candidate == null) {
			originalDraw.run();
			return;
		}
		Entry entry = resolve(candidate, partialTick, pass);
		if (entry == null) {
			originalDraw.run();
			return;
		}
		if (entry.fallbackDirect) {
			CrossPortalEntityRenderer.beforeRenderingEntity(entity, poseStack);
			originalDraw.run();
			CrossPortalEntityRenderer.afterRenderingEntity(entity);
			return;
		}
		if (candidate.firstPersonSelf && !PortalRendering.isRendering()) {
			// Vanilla never draws the first-person player in its own view: a body mod asked for it.
			if (pass.written.add(entity)) drawFirstPersonBody(candidate, pass, buffers, draw);
			return;
		}
		if (pass.written.add(entity)) {
			emitEntry(pass, entry, buffers);
		}
	}

	/**
	 * End of the entity/block-entity stage of the current level pass: emits all routed entity parts
	 * belonging to {@code pass.level} (far-side portal projections and near-side entities whose
	 * narrow hitbox was skipped by vanilla frustum culling).
	 */
	public static void drawPass(MultiBufferSource.BufferSource buffers) {
		if (captureDepth > 0 || !isEnabled() || IrisInterface.invoker.isRenderingShadowMap()) return;
		Pass pass = PASSES.peekLast();
		if (pass == null) return;
		ensureCandidates(pass.partialTick);
		if (CANDIDATES.isEmpty()) return;

		boolean wroteAny = false;
		for (int i = 0, n = CANDIDATES.size(); i < n; i++) {
			Candidate candidate = CANDIDATES.get(i);
			if (pass.written.contains(candidate.entity)) continue;
			if (!mayReachLevel(candidate, pass.level)) continue;
			Entry entry = resolve(candidate, pass.partialTick, pass);
			if (entry == null || entry.fallbackDirect) continue;
			if (!entry.model.drawsIn(pass.level)) continue;
			pass.written.add(candidate.entity);
			IrisInterface.invoker.startEntityGroup(buffers);
			try {
				if (emitEntry(pass, entry, buffers)) {
					wroteAny = true;
				}
			} finally {
				IrisInterface.invoker.endEntityGroup(buffers);
			}
		}
		if (wroteAny) {
			if (IrisInterface.invoker.isShaders()) {
				buffers.endLastBatch();
			} else {
				// Vanilla BufferSource already flushed its fixed sheets (items, armor trims, glint)
				// before onEndRenderingEntities; flush them now before IP returns secondary buffers.
				buffers.endBatch();
			}
		}
		drawSeams(pass, buffers);
	}

	/**
	 * In a portal pass, the parts of routed models right in front of the opening the pass looks
	 * out of ({@link IplRoutedModel#seams}), drawn without the pass's front clip.
	 */
	private static void drawSeams(Pass pass, MultiBufferSource.BufferSource buffers) {
		if (!PortalRendering.isRendering()) return;
		List<Runnable> draws = null;
		for (int i = 0, n = CANDIDATES.size(); i < n; i++) {
			Candidate c = CANDIDATES.get(i);
			Entry entry = c.entry;
			if (entry == null || entry.fallbackDirect || !pass.written.contains(c.entity)) continue;
			for (Drawn d : drawnModels(pass, entry)) {
				List<IplRoutedModel.Seam> seams = d.model.seams(pass.level, d.filter);
				if (seams.isEmpty()) continue;
				if (draws == null) draws = new ArrayList<>(2);
				draws.add(() -> d.model.emitSeams(seams, buffers, pass.camera));
			}
		}
		if (draws == null) return;
		List<Runnable> seamDraws = draws;
		// The clip applies when the buffers are flushed.
		buffers.endBatch();
		FrontClipping.withoutPassClip(() -> {
			for (Runnable draw : seamDraws) {
				IrisInterface.invoker.startEntityGroup(buffers);
				try {
					draw.run();
				} finally {
					IrisInterface.invoker.endEntityGroup(buffers);
				}
			}
			buffers.endBatch();
		});
	}

	/** Entities requiring legacy clip-plane projection fallback because their renderer bypassed buffers. */
	public static List<Entity> fallbackEntities() {
		if (CANDIDATES.isEmpty()) return List.of();
		List<Entity> out = null;
		Pass pass = PASSES.peekLast();
		float partialTick = pass != null ? pass.partialTick : RenderStates.getPartialTick();
		for (int i = 0, n = CANDIDATES.size(); i < n; i++) {
			Candidate c = CANDIDATES.get(i);
			Entry e = c.evaluated ? c.entry : (pass != null ? resolve(c, partialTick, pass) : null);
			if (e != null && e.fallbackDirect) {
				if (out == null) out = new ArrayList<>(2);
				out.add(c.entity);
			}
		}
		return out == null ? List.of() : out;
	}

	/** Best known world-space render bounding box for {@code entity}, expanded by measured model reach. */
	public static AABB effectiveWorldBox(Entity entity, float partialTick) {
		Vec3 rawPos = interpolatedPos(entity, partialTick);
		Vec3 rawEye = rawPos.add(0.0, entity.getEyeHeight(), 0.0);
		Vec3 eye = IplEntitySableBridge.nativeWorldPoint(entity, rawEye, partialTick);
		Vec3 renderOffset = rawPos.subtract(entity.position());
		AABB box = IplEntitySableBridge.nativeWorldBox(
			entity, entity.getBoundingBoxForCulling().move(renderOffset), partialTick);
		IplRouteMemory mem = MEMORY.get(entity);
		if (mem != null && mem.level == entity.level()) {
			if (mem.geometry != null && mem.frame == frameEpoch) {
				box = box.minmax(mem.geometry);
			} else if (mem.measured && mem.localRadius > 0.0) {
				double r = mem.localRadius + ANIMATION_SLACK;
				box = box.minmax(new AABB(eye.x - r, eye.y - r, eye.z - r, eye.x + r, eye.y + r, eye.z + r));
			}
		} else if (entity instanceof LivingEntity living && hasHeldItems(living)) {
			double r = 3.0;
			box = box.minmax(new AABB(eye.x - r, eye.y - r, eye.z - r, eye.x + r, eye.y + r, eye.z + r));
		}
		return box;
	}

	/** Whether {@code entity} has any part of its model on the visible destination side of {@code portal}. */
	public static boolean isVisibleInPortalView(Entity entity, Portal portal, Vec3 eyePos) {
		if (portal.isOnDestinationSide(eyePos, -0.01)) return true;
		AABB box = effectiveWorldBox(entity, RenderStates.getPartialTick());
		for (int i = 0; i < 8; i++) {
			Vec3 corner = new Vec3(
				(i & 1) == 0 ? box.minX : box.maxX,
				(i & 2) == 0 ? box.minY : box.maxY,
				(i & 4) == 0 ? box.minZ : box.maxZ
			);
			if (portal.isOnDestinationSide(corner, -0.01)) return true;
		}
		return false;
	}

	/** Rescues entities whose physics/culling box is off-frustum while their custom model or weapon is in view. */
	public static boolean inFrustum(Entity entity, Frustum frustum, boolean vanillaVisible) {
		if (vanillaVisible || entity instanceof Portal) return vanillaVisible;
		IplRouteMemory mem = MEMORY.get(entity);
		boolean hasOversizedModel = (mem != null && mem.measured && mem.localRadius > 1.2)
			|| (entity instanceof LivingEntity living && hasHeldItems(living))
			|| entity instanceof Display;
		if (!hasOversizedModel) return false;
		return frustum.isVisible(effectiveWorldBox(entity, RenderStates.getPartialTick()));
	}

	// ------------------------------------------------------------------ candidates

	private static void ensureCandidates(float partialTick) {
		if (expectedFrameIndex != RenderStates.frameIndex && expectedFrameIndex != RenderStates.frameIndex + 1) {
			frameEpoch++;
			candidatesEpoch = Long.MIN_VALUE;
			CANDIDATES.clear();
			BY_ENTITY.clear();
		}
		expectedFrameIndex = RenderStates.frameIndex;
		if (candidatesEpoch == frameEpoch) return;
		candidatesEpoch = frameEpoch;
		CANDIDATES.clear();
		BY_ENTITY.clear();
		if (isEnabled()) {
			collectCandidates(partialTick);
		}
	}

	private static void collectCandidates(float partialTick) {
		Minecraft mc = Minecraft.getInstance();
		Entity cameraEntity = mc.getCameraEntity();
		boolean firstPerson = mc.options.getCameraType().isFirstPerson();

		for (ClientLevel level : ClientWorldLoader.getClientWorlds()) {
			if (IplOpenings.of(level).isEmpty()) continue;
			for (Entity entity : level.entitiesForRendering()) {
				if (!isEligible(entity)) continue;
				boolean fpSelf = firstPerson && entity == cameraEntity;
				Candidate candidate = evaluateCandidate(entity, level, partialTick, fpSelf);
				if (candidate != null) {
					CANDIDATES.add(candidate);
					BY_ENTITY.put(entity, candidate);
				}
			}
		}
	}

	private static boolean isEligible(Entity entity) {
		if (entity.isRemoved() || entity instanceof Portal || entity instanceof PartEntity<?>) return false;
		if (!(entity.level() instanceof ClientLevel)) return false;
		if (entity instanceof LocalPlayer && !IPGlobal.renderYourselfInPortal) return false;
		return !IplEntitySableBridge.shouldSkipEntity(entity);
	}

	@Nullable
	private static Candidate evaluateCandidate(Entity entity, ClientLevel level, float partialTick, boolean fpSelf) {
		Vec3 rawPos = interpolatedPos(entity, partialTick);
		Vec3 rawNow = rawPos.add(0.0, entity.getEyeHeight(), 0.0);
		Vec3 rawOld = (entity instanceof LocalPlayer
			? RenderStates.originalPlayerLastTickPos
			: new Vec3(entity.xOld, entity.yOld, entity.zOld)
		).add(0.0, entity.getEyeHeight(), 0.0);

		Vec3 eyeNow = IplEntitySableBridge.nativeWorldPoint(entity, rawNow, partialTick);
		Vec3 eyeOld = IplEntitySableBridge.nativeWorldPoint(entity, rawOld, 0.0f);
		double motionLead = eyeNow.distanceTo(eyeOld);

		Vector3d anchorPoint = new Vector3d(eyeNow.x, eyeNow.y, eyeNow.z);
		IplRouteFrame anchorFrame = IplEntitySableBridge.anchorFrame(entity, level);

		Vec3 renderOffset = rawPos.subtract(entity.position());
		AABB baseBox = IplEntitySableBridge.nativeWorldBox(
			entity, entity.getBoundingBoxForCulling().move(renderOffset), partialTick);
		AABB playerBox = fpSelf && RenderStates.originalPlayerBoundingBox != null
			? RenderStates.originalPlayerBoundingBox
			: IplEntitySableBridge.nativeWorldBox(entity, entity.getBoundingBox().move(renderOffset), partialTick);

		IplRouteMemory mem = MEMORY.get(entity);
		boolean known = mem != null && mem.level == level;
		if (known && mem.holding) {
			double r = Math.max(mem.localRadius, 2.0) + motionLead + RELEASE_MARGIN;
			AABB search = baseBox.minmax(boxAround(anchorPoint, r));
			return new Candidate(entity, level, anchorPoint, playerBox, search, motionLead, fpSelf);
		}

		int sig = signatureOf(entity);
		boolean needsProbe = !known || !mem.measured || mem.measuredSignature != sig;
		double probeReach = isLargeOrDisplay(entity) ? LARGE_ENTITY_PROBE_REACH : PROBE_REACH;

		AABB pointBox = new AABB(eyeNow.x, eyeNow.y, eyeNow.z, eyeNow.x, eyeNow.y, eyeNow.z);
		boolean inLiveZone = anyOpeningNear(anchorFrame, baseBox, LIVE_CAPTURE_REACH + motionLead);
		boolean inProbeZone = needsProbe && anyOpeningNear(anchorFrame, pointBox, probeReach + motionLead);

		double effectiveRadius = known && mem.measured ? mem.localRadius + ANIMATION_SLACK : 0.0;
		AABB modelBox = effectiveRadius > 0.0 ? baseBox.minmax(boxAround(anchorPoint, effectiveRadius)) : baseBox;
		double margin = (known && mem.geometry != null ? RELEASE_MARGIN : ROUTE_MARGIN) + motionLead;
		boolean inModelZone = anyOpeningNear(anchorFrame, modelBox, margin);
		if (known && mem.geometry != null && !inModelZone) {
			inModelZone = anyOpeningNear(anchorFrame, mem.geometry, RELEASE_MARGIN + motionLead);
		}

		if (!inLiveZone && !inProbeZone && !inModelZone) {
			return null;
		}
		double searchRadius = Math.max(effectiveRadius, needsProbe ? probeReach : LIVE_CAPTURE_REACH) + motionLead + RELEASE_MARGIN;
		return new Candidate(
			entity, level, anchorPoint, playerBox,
			modelBox.minmax(boxAround(anchorPoint, searchRadius)), motionLead, fpSelf
		);
	}

	private static boolean anyOpeningNear(IplRouteFrame anchorFrame, AABB box, double margin) {
		for (IplRouteFrame f = anchorFrame; f != null; f = f.parent) {
			for (IplOpening opening : IplOpenings.of(f.level)) {
				if (f.rectOf(opening).near(box, margin)) return true;
			}
		}
		return false;
	}

	private static boolean mayReachLevel(Candidate candidate, ClientLevel targetLevel) {
		if (candidate.evaluated) {
			return candidate.entry != null && !candidate.entry.fallbackDirect && candidate.entry.model.drawsIn(targetLevel);
		}
		IplRouteFrame anchorFrame = IplEntitySableBridge.anchorFrame(candidate.entity, candidate.level);
		if (anchorFrame.level == targetLevel) return true;
		Set<IplRouteFrame> visited = Collections.newSetFromMap(new IdentityHashMap<>());
		ArrayDeque<IplRouteFrame> queue = new ArrayDeque<>();
		for (IplRouteFrame f = anchorFrame; f != null; f = f.parent) queue.add(f);
		while (!queue.isEmpty()) {
			IplRouteFrame f = queue.poll();
			if (!visited.add(f)) continue;
			if (f.level == targetLevel) return true;
			for (IplOpening opening : IplOpenings.of(f.level)) {
				if (!f.rectOf(opening).near(candidate.searchBox, ROUTE_MARGIN)) continue;
				IplRouteFrame next = f.through(opening);
				if (next != null && !visited.contains(next)) {
					if (next.level == targetLevel) return true;
					queue.add(next);
				}
			}
		}
		return false;
	}

	// ------------------------------------------------------------------ capture & routing

	@Nullable
	private static Entry resolve(Candidate candidate, float partialTick, Pass currentPass) {
		if (candidate.evaluated) return candidate.entry;
		candidate.evaluated = true;

		Entity entity = candidate.entity;
		if (isUnroutable(entity)) {
			candidate.entry = new Entry(candidate, IplRoutedModel.EMPTY, true);
			return candidate.entry;
		}

		IplRouteMemory mem = MEMORY.computeIfAbsent(entity, ignored -> new IplRouteMemory());
		mem.frame = frameEpoch;
		mem.measuredSignature = signatureOf(entity);

		IplRouteFrame anchorFrame = IplEntitySableBridge.anchorFrame(entity, candidate.level);
		IplModelRecorder recorder = recordEntity(candidate, anchorFrame, partialTick, currentPass, mem.recorder);
		if (recorder == null) {
			UNROUTABLE.put(entity, frameEpoch + RETRY_FRAMES);
			MEMORY.remove(entity);
			candidate.entry = new Entry(candidate, IplRoutedModel.EMPTY, true);
			return candidate.entry;
		}

		if (recorder.bounds() == null && !entity.isInvisible()) {
			mem.measured = true;
			mem.localRadius = 0.0;
			mem.holding = false;
			mem.geometry = null;
			candidate.entry = new Entry(candidate, IplRoutedModel.EMPTY, true);
			return candidate.entry;
		}

		IplRoutedModel routed = IplRoutedModel.route(
			recorder, candidate.level, candidate.anchorPoint, anchorFrame, mem);
		candidate.entry = new Entry(candidate, routed, false);
		return candidate.entry;
	}

	@Nullable
	private static IplModelRecorder recordEntity(
		Candidate candidate, IplRouteFrame anchorFrame, float partialTick, Pass currentPass, IplModelRecorder recorder
	) {
		Entity entity = candidate.entity;
		Vector3d origin = candidate.anchorPoint;
		recorder.reset(origin);

		Minecraft mc = Minecraft.getInstance();
		LevelRenderer levelRenderer = ClientWorldLoader.getWorldRenderer(candidate.level.dimension());
		if (levelRenderer == null) levelRenderer = mc.levelRenderer;
		LevelRenderer targetRenderer = levelRenderer;

		EntityRenderDispatcher dispatcher = mc.getEntityRenderDispatcher();
		Quaternionf savedCamOrientation = new Quaternionf(dispatcher.cameraOrientation());
		Quaternionf homeCamOrientation = orientToHomeLevel(savedCamOrientation, candidate, anchorFrame, currentPass);

		boolean restoreLocalPlayerPos = entity instanceof LocalPlayer;
		Vec3 savedPos = restoreLocalPlayerPos ? entity.position() : null;
		Vec3 savedLastTickPos = restoreLocalPlayerPos ? McHelper.lastTickPosOf(entity) : null;

		captureDepth++;
		captureOrigin = new Vec3(origin.x, origin.y, origin.z);
		EntityCullingCompat.beginForeignView();
		if (candidate.firstPersonSelf) CrossPortalEntityRenderer.beginDrawFromOutside();
		try {
			if (restoreLocalPlayerPos) {
				McHelper.setPosAndLastTickPos(entity, RenderStates.originalPlayerPos, RenderStates.originalPlayerLastTickPos);
			}
			if (homeCamOrientation != null) dispatcher.overrideCameraOrientation(homeCamOrientation);
			IplEntitySableBridge.runInNativeContext(candidate.level, () ->
				((IEWorldRenderer) targetRenderer).ip_myRenderEntity(
					entity, origin.x, origin.y, origin.z, partialTick, new PoseStack(), recorder
				)
			);
			return recorder;
		} catch (RuntimeException e) {
			if (LOGGED_FAILURES.add(entity.getType())) {
				LOG.warn("Entity portal model capture failed for {}; using clipped fallback", entity.getType(), e);
			}
			return null;
		} finally {
			if (restoreLocalPlayerPos && savedPos != null && savedLastTickPos != null) {
				McHelper.setPosAndLastTickPos(entity, savedPos, savedLastTickPos);
			}
			dispatcher.overrideCameraOrientation(savedCamOrientation);
			if (candidate.firstPersonSelf) CrossPortalEntityRenderer.endDrawFromOutside();
			EntityCullingCompat.endForeignView();
			captureDepth--;
			if (captureDepth == 0) captureOrigin = null;
		}
	}

	/**
	 * Records the first-person body a mod draws in the player's view, routes it, and writes its part
	 * in this view; portal passes of the frame draw the rest from the eyes ({@link #drawnModels}).
	 */
	private static void drawFirstPersonBody(Candidate candidate, Pass pass, MultiBufferSource buffers, EntityDraw draw) {
		Entity entity = candidate.entity;
		IplRouteMemory mem = BODY_MEMORY.computeIfAbsent(entity, ignored -> new IplRouteMemory());
		mem.frame = frameEpoch;
		IplModelRecorder recorder = mem.recorder;
		Vector3d origin = candidate.anchorPoint;
		recorder.reset(origin);
		captureDepth++;
		captureOrigin = new Vec3(origin.x, origin.y, origin.z);
		try {
			IplEntitySableBridge.runInNativeContext(candidate.level, () -> draw.draw(origin.x, origin.y, origin.z, recorder));
		} catch (RuntimeException e) {
			if (LOGGED_FAILURES.add(entity.getType())) {
				LOG.warn("First-person body capture failed for {}", entity.getType(), e);
			}
			return;
		} finally {
			captureDepth--;
			if (captureDepth == 0) captureOrigin = null;
		}
		IplRouteFrame anchorFrame = IplEntitySableBridge.anchorFrame(entity, candidate.level);
		candidate.body = IplRoutedModel.route(recorder, candidate.level, origin, anchorFrame, mem);
		candidate.body.emit(pass.level, buffers, pass.camera);
	}

	@Nullable
	private static Quaternionf orientToHomeLevel(
		Quaternionf current, Candidate candidate, IplRouteFrame anchorFrame, Pass currentPass
	) {
		if (currentPass.level == candidate.level && !PortalRendering.isRendering()) return null;
		IplRouteFrame matched = findFrameInLevel(candidate, anchorFrame, currentPass.level);
		if (matched == null || matched == anchorFrame) return null;
		Matrix3d linear = new Matrix3d();
		matched.toLevel.get3x3(linear);
		if (Math.abs(linear.determinant()) < 1.0e-6) return null;
		linear.invert();
		Matrix3f rot = new Matrix3f(
			(float) linear.m00(), (float) linear.m01(), (float) linear.m02(),
			(float) linear.m10(), (float) linear.m11(), (float) linear.m12(),
			(float) linear.m20(), (float) linear.m21(), (float) linear.m22()
		);
		if (rot.determinant() < 0.0f) {
			rot.m00(-rot.m00()).m10(-rot.m10()).m20(-rot.m20());
		}
		rot.mul(new Matrix3f().rotation(current));
		Quaternionf out = rot.getNormalizedRotation(new Quaternionf());
		return Float.isFinite(out.w) && Float.isFinite(out.x) ? out : null;
	}

	@Nullable
	private static IplRouteFrame findFrameInLevel(
		Candidate candidate, IplRouteFrame anchorFrame, ClientLevel targetLevel
	) {
		if (anchorFrame.level == targetLevel) return anchorFrame;
		for (IplOpening opening : IplOpenings.of(anchorFrame.level)) {
			if (!anchorFrame.rectOf(opening).near(candidate.searchBox, ROUTE_MARGIN)) continue;
			IplRouteFrame next = anchorFrame.through(opening);
			if (next != null && next.level == targetLevel) return next;
		}
		return null;
	}

	private static boolean emitEntry(Pass pass, Entry entry, MultiBufferSource buffers) {
		boolean wrote = false;
		for (Drawn d : drawnModels(pass, entry)) {
			if (!d.model.drawsIn(pass.level, d.filter)) continue;
			AABB bounds = d.model.boundsIn(pass.level);
			if (bounds != null && !IplEntitySableBridge.inPassFrustum(bounds)) continue;
			EntityCullingCompat.onEntityRendered(entry.candidate.entity);
			d.model.emitFiltered(pass.level, buffers, pass.camera, d.filter);
			wrote = true;
		}
		return wrote;
	}

	/**
	 * The models of {@code entry} the pass draws. The first-person player shows its third-person
	 * model only in frames seen from outside (external portal views, mirrors), never in the
	 * player's own view or right in front of its portal camera; frames seen from the eyes show the
	 * body a mod drew this frame, if any.
	 */
	private static List<Drawn> drawnModels(Pass pass, Entry entry) {
		Candidate c = entry.candidate;
		if (!c.firstPersonSelf) return List.of(new Drawn(entry.model, null));
		if (!PortalRendering.isRendering()) return List.of();
		Portal renderingPortal = PortalRendering.getRenderingPortal();
		if (!renderingPortal.getDoRenderPlayer()) return List.of();
		List<Drawn> out = new ArrayList<>(2);
		if (!closeToMirror(c, renderingPortal)) {
			out.add(new Drawn(entry.model, f -> selfView(c, pass, f) == SelfView.OUTSIDE));
		}
		if (c.body != null) out.add(new Drawn(c.body, f -> selfView(c, pass, f) == SelfView.EYES));
		return out;
	}

	private static boolean closeToMirror(Candidate c, Portal portal) {
		if (!(portal instanceof Mirror)) return false;
		Vec3 eye = new Vec3(c.anchorPoint.x, c.anchorPoint.y, c.anchorPoint.z);
		return portal.getDistanceToNearestPointInPortal(eye) < c.entity.getBbWidth() * 0.8;
	}

	private static SelfView selfView(Candidate c, Pass pass, IplRouteFrame frame) {
		for (IplRouteFrame p = frame; p != null; p = p.parent) {
			if (p.entry != null && !p.entry.portal.getDoRenderPlayer()) return SelfView.HIDDEN;
		}
		if (PortalRendering.isRenderingOddNumberOfMirrors()) return SelfView.OUTSIDE;
		Vector3d mappedEye = frame.toLevel.transformPosition(new Vector3d(c.anchorPoint));
		double scale = linearScaleOf(frame.toLevel);
		double valve = Math.max(1.0, (0.65 + c.motionLead) * scale);
		if (mappedEye.distanceSquared(pass.camera.x, pass.camera.y, pass.camera.z) < valve * valve) {
			return SelfView.EYES;
		}
		AABB mappedBox = IplPortalModel.transform(c.playerBox, frame.toLevel).inflate(0.15 * scale);
		return mappedBox.contains(pass.camera) ? SelfView.EYES : SelfView.OUTSIDE;
	}

	private static double linearScaleOf(Matrix4d m) {
		double s0 = m.m00() * m.m00() + m.m01() * m.m01() + m.m02() * m.m02();
		return s0 > 1.0e-9 ? Math.sqrt(s0) : 1.0;
	}

	// ------------------------------------------------------------------ helpers

	private static Vec3 interpolatedPos(Entity entity, float partialTick) {
		if (entity instanceof LocalPlayer) {
			return RenderStates.originalPlayerLastTickPos.lerp(RenderStates.originalPlayerPos, partialTick);
		}
		return entity.getPosition(partialTick);
	}

	private static boolean isEnabled() {
		return IPGlobal.correctCrossPortalEntityRendering;
	}

	private static boolean isUnroutable(Entity entity) {
		Long until = UNROUTABLE.get(entity);
		if (until == null) return false;
		if (frameEpoch < until) return true;
		UNROUTABLE.remove(entity);
		return false;
	}

	private static AABB boxAround(Vector3d p, double r) {
		return new AABB(p.x - r, p.y - r, p.z - r, p.x + r, p.y + r, p.z + r);
	}

	private static boolean hasHeldItems(LivingEntity living) {
		return !living.getMainHandItem().isEmpty() || !living.getOffhandItem().isEmpty();
	}

	private static boolean isLargeOrDisplay(Entity entity) {
		return entity instanceof Display || entity.getBbWidth() > 2.5f || entity.getBbHeight() > 3.0f;
	}

	private static int signatureOf(Entity entity) {
		int h = entity.getPose().ordinal();
		h = 31 * h + Objects.hashCode(entity.getVehicle());
		h = 31 * h + entity.getPassengers().size();
		if (entity instanceof LivingEntity living) {
			for (EquipmentSlot slot : EquipmentSlot.values()) {
				ItemStack stack = living.getItemBySlot(slot);
				h = 31 * h + (stack.isEmpty() ? 0 : System.identityHashCode(stack.getItem()));
			}
		}
		return h;
	}
}
