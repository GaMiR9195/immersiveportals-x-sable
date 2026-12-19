package ipl.sable.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import ipl.sable.client.IplClientProjections;
import ipl.sable.client.IplParentDimSync;
import ipl.sable.client.IplProjectionLevelScope;
import ipl.sable.client.IplStraddleRenderCache;
import ipl.sable.client.IplStraddleRenderState;
import ipl.sable.mixin.client.LevelRendererAccessor;
import ipl.sable.render.clip.IplClipPlanes;
import ipl.sable.render.route.IplOpenings;
import ipl.sable.transit.IplContraptionShape;
import ipl.sable.transit.IplContraptions;
import ipl.sable.transit.IplPieceMap;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.fml.ModList;
import org.jetbrains.annotations.Nullable;
import qouteall.imm_ptl.core.portal.Portal;
import qouteall.imm_ptl.core.render.FrontClipping;
import qouteall.imm_ptl.core.render.context_management.PortalRendering;
import qouteall.q_misc_util.my_util.Plane;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Client rendering coordinator for kinematic contraptions mounted on sub-levels.
 *
 * <p>Manages broad-reach frustum culling across portal views, coordinates zero-gap hand-over
 * between Flywheel instancing and per-piece rendering, retains transit-ghost projections until
 * successor copies are fully drawable, and delegates straddling Create contraptions to
 * {@link IplContraptionPieceRenderer}.
 */
public final class IplContraptionRender {

    private static final double NEAR_OPENING = 2.5;
    private static final double BODY_REACH = 32.0;

    private static final class Flywheel {
        static final boolean LOADED = ModList.get() != null && ModList.get().isLoaded("flywheel");
    }

    private static final class FlywheelVisuals {
        static boolean draw(Entity entity) {
            return IplFlywheelFallback.flywheelDrawsEntity(entity);
        }

        static void refreshSubLevel(ClientSubLevel sub) {
            IplContraptionRenderPoses.refreshSubLevel(sub);
        }
    }

    private static final class CreatePieceBridge {
        static void warm(Entity entity) {
            IplContraptionPieceRenderer.warmClientContraption(entity);
        }

        static void drawArmed(Entity entity, IplContraptionShape shape, IplContraptionShape.Split split,
                              @Nullable Long2ByteMap labels, @Nullable double[] labelFrame,
                              IplPieceMap.Edge[] edges, int node, Pose3dc drawPose,
                              MultiBufferSource.BufferSource source, Runnable draw) {
            IplContraptionPieceRenderer.runArmed(
                entity, shape, split,
                new IplContraptionPieceRenderer.Long2ByteMapView(labels, labelFrame),
                edges, node, drawPose, source, draw
            );
        }
    }

    private record SplitContext(
        IplContraptionShape shape,
        IplContraptionShape.Split split,
        @Nullable Long2ByteMap labels,
        @Nullable double[] labelFrame
    ) {}

    private static final Map<Entity, IplContraptionShape> SHAPES = new IdentityHashMap<>();
    private static final Map<Entity, SplitContext> SPLITS = new IdentityHashMap<>();
    private static final Map<ClientLevel, Map<SubLevel, List<Entity>>> CONTRAPTIONS = new IdentityHashMap<>();
    private static long cacheFrame = Long.MIN_VALUE;

    private IplContraptionRender() {}

    public static void warmRenderData(Entity entity) {
        if (IplContraptions.CREATE) {
            CreatePieceBridge.warm(entity);
        }
    }

    public static void onSubLevelRebased(ClientSubLevel sub) {
        if (Flywheel.LOADED) {
            FlywheelVisuals.refreshSubLevel(sub);
        }
    }

    // ------------------------------------------------------------------ per-frame queries

    private static void refresh() {
        long frame = IplStraddleRenderCache.frameId();
        if (frame == cacheFrame) return;
        cacheFrame = frame;
        SHAPES.clear();
        SPLITS.clear();
        CONTRAPTIONS.clear();
    }

    private static List<Entity> contraptionsOf(ClientSubLevel sub) {
        return contraptionsIn(sub.getLevel()).getOrDefault(sub, List.of());
    }

    private static Map<SubLevel, List<Entity>> contraptionsIn(ClientLevel level) {
        refresh();
        return CONTRAPTIONS.computeIfAbsent(level, l -> {
            Map<SubLevel, List<Entity>> out = new IdentityHashMap<>();
            for (Entity entity : l.entitiesForRendering()) {
                if (entity.isRemoved() || !IplContraptions.isContraption(entity)) continue;
                SubLevel body = Sable.HELPER.getContaining(entity);
                if (body != null) out.computeIfAbsent(body, b -> new ArrayList<>(2)).add(entity);
            }
            return out;
        });
    }

    @Nullable
    private static ClientSubLevel bodyOf(Entity entity) {
        return Sable.HELPER.getContaining(entity) instanceof ClientSubLevel sub ? sub : null;
    }

    @Nullable
    private static IplContraptionShape shape(Entity entity) {
        refresh();
        if (SHAPES.containsKey(entity)) return SHAPES.get(entity);
        float partialTick = Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false);
        IplContraptionShape shape = IplContraptions.shape(entity, partialTick);
        SHAPES.put(entity, shape);
        return shape;
    }

    @Nullable
    private static SplitContext splitContext(Entity entity, IplPieceRender.Frame frame) {
        refresh();
        if (SPLITS.containsKey(entity)) return SPLITS.get(entity);
        IplContraptionShape shape = shape(entity);
        SplitContext ctx = null;
        if (shape != null) {
            IplPieceMap pieces = frame.view.pieces();
            Long2ByteMap labels = pieces.contraptionLabels(entity.getUUID());
            double[] labelFrame = IplContraptionShape.shifted(pieces.contraptionFrame(entity.getUUID()),
                -frame.view.shiftX(), -frame.view.shiftZ());
            IplContraptionShape.Split split = shape.split(frame.edges, labels, labelFrame);
            ctx = new SplitContext(shape, split, labels, labelFrame);
        }
        SPLITS.put(entity, ctx);
        return ctx;
    }

    private static Plane[] planes(IplContraptionShape.Split split, int node, Pose3dc drawPose) {
        List<Plane> out = new ArrayList<>(2);
        for (IplPieceMap.Edge e : split.cut()) {
            if (e.parent != node && e.child != node) continue;
            if (out.size() == IplClipPlanes.PIECE_CUTS) break;
            out.add(IplPieceRender.keepPlane(e, node, drawPose));
        }
        return out.toArray(new Plane[0]);
    }

    private static boolean rendererDraws(Entity entity) {
        return !Flywheel.LOADED || !FlywheelVisuals.draw(entity);
    }

    /** Contraptions of {@code level} that must be rendered by piece/entity rendering rather than Flywheel. */
    static Set<Entity> wantedByRenderer(ClientLevel level) {
        Set<Entity> wanted = Collections.newSetFromMap(new IdentityHashMap<>());
        if (!IplContraptions.any()) return wanted;
        for (Map.Entry<SubLevel, List<Entity>> body : contraptionsIn(level).entrySet()) {
            if (!(body.getKey() instanceof ClientSubLevel sub)) continue;
            if (IplParentDimSync.isGhost(sub)
                || IplParentDimSync.isSuppressedSuccessor(sub)
                || IplPieceRender.frameFor(sub) != null) {
                wanted.addAll(body.getValue());
                continue;
            }
            if (!IplOpenings.anyNear(level, sub.boundingBox().toMojang(), BODY_REACH)) continue;
            for (Entity entity : body.getValue()) {
                if (nearOpening(level, sub, entity)) wanted.add(entity);
            }
        }
        return wanted;
    }

    private static boolean nearOpening(ClientLevel level, ClientSubLevel sub, Entity entity) {
        IplContraptionShape shape = shape(entity);
        if (shape == null) return false;
        double[] b = shape.bounds();
        BoundingBox3d world = new BoundingBox3d(b[0], b[1], b[2], b[3], b[4], b[5]).transform(sub.renderPose());
        return IplOpenings.anyNear(level, world.toMojang(), NEAR_OPENING);
    }

    // ------------------------------------------------------------------ culling

    public static boolean inView(Entity entity, Frustum frustum, boolean visible) {
        if (!IplContraptions.isContraption(entity)) return visible;
        if (!IplContraptions.isRenderReady(entity)) return false;
        if (visible) return true;
        AABB reach = worldReach(entity);
        return reach != null && frustum.isVisible(reach) && beyondViewExit(reach);
    }

    @Nullable
    private static AABB worldReach(Entity entity) {
        ClientSubLevel sub = bodyOf(entity);
        double[] r = sub == null ? null : IplContraptions.reach(entity);
        if (r == null) return null;
        return new BoundingBox3d(r[0], r[1], r[2], r[3], r[4], r[5]).transform(sub.renderPose()).toMojang();
    }

    private static boolean beyondViewExit(AABB box) {
        if (!PortalRendering.isRendering()) return true;
        Portal portal = PortalRendering.getRenderingPortal();
        for (int i = 0; i < 8; i++) {
            Vec3 corner = new Vec3((i & 1) == 0 ? box.minX : box.maxX, (i & 2) == 0 ? box.minY : box.maxY,
                (i & 4) == 0 ? box.minZ : box.maxZ);
            if (portal.isOnDestinationSide(corner, -0.01)) return true;
        }
        return false;
    }

    // ------------------------------------------------------------------ drawing

    public static void drawInOwnPass(Entity entity, MultiBufferSource buffers, Runnable draw) {
        ClientSubLevel sub = IplContraptions.isContraption(entity) ? bodyOf(entity) : null;
        if (sub != null) IplParentDimSync.noteContraptionDraw(entity, sub);
        if (sub != null && IplParentDimSync.isSuppressedSuccessor(sub) && IplParentDimSync.ghostKeeps(entity.getUUID())) {
            return;
        }
        if (sub == null || !rendererDraws(entity)) {
            draw.run();
            return;
        }
        Runnable vanilla = () -> IplSubLevelBlockEntityPass.runForcingVanilla(draw);
        IplPieceRender.Frame frame = IplPieceRender.frameFor(sub);
        if (frame == null || !(buffers instanceof MultiBufferSource.BufferSource source)) {
            vanilla.run();
            return;
        }
        drawPiece(entity, frame, frame.view.nativeNode(), frame.pose, source, vanilla);
    }

    public static void drawProjections(List<IplClientProjections.StraddleProjection> projections, LevelRenderer renderer,
                                       Camera camera, float partialTick, MultiBufferSource.BufferSource source) {
        if (!IplContraptions.any()) return;
        Vec3 cam = camera.getPosition();
        for (IplClientProjections.StraddleProjection projection : projections) {
            List<Entity> contraptions = contraptionsOf(projection.sub());
            if (contraptions.isEmpty()) continue;
            IplPieceRender.Frame frame = IplPieceRender.frameFor(projection.sub());
            if (frame == null) continue;
            IplStraddleRenderState.set(projection);
            try {
                for (Entity entity : contraptions) {
                    if (!IplContraptions.isRenderReady(entity)) continue;
                    IplParentDimSync.noteContraptionDraw(entity, projection.sub());
                    drawPiece(entity, frame, projection.node(), projection.mappedPose(), source, () ->
                        IplProjectionLevelScope.runInOwnerLevel(projection.sub(), () ->
                            IplSubLevelBlockEntityPass.runForcingVanilla(() ->
                                ((LevelRendererAccessor) renderer).ipl$renderEntity(
                                    entity, cam.x, cam.y, cam.z, partialTick, new PoseStack(), source))));
                }
            } finally {
                IplStraddleRenderState.clear();
            }
        }
    }

    private static void drawPiece(Entity entity, IplPieceRender.Frame frame, int node, Pose3dc drawPose,
                                  MultiBufferSource.BufferSource source, Runnable draw) {
        SplitContext ctx = splitContext(entity, frame);
        if (ctx == null) {
            if (node == frame.view.nativeNode()) draw.run();
            return;
        }
        if (node < 0 || !ctx.split().nodes().get(node)) return;

        if (IplContraptions.CREATE) {
            CreatePieceBridge.drawArmed(entity, ctx.shape(), ctx.split(), ctx.labels(), ctx.labelFrame(),
                frame.edges, node, drawPose, source, draw);
            return;
        }

        Plane[] allPlanes = planes(ctx.split(), node, drawPose);
        if (allPlanes.length == 0) {
            draw.run();
            return;
        }
        boolean suppressPassClip = false;
        List<Plane> active = new ArrayList<>(allPlanes.length);
        for (Plane plane : allPlanes) {
            if (FrontClipping.isPassOpening(plane)) {
                suppressPassClip = true;
            } else {
                active.add(plane);
            }
        }
        source.endBatch();
        Runnable flushed = () -> {
            draw.run();
            source.endBatch();
        };
        if (!active.isEmpty()) IplPieceClip.set(active.toArray(new Plane[0]));
        try {
            if (suppressPassClip) FrontClipping.withoutPassClip(flushed);
            else flushed.run();
        } finally {
            if (!active.isEmpty()) IplPieceClip.clear();
        }
    }
}
