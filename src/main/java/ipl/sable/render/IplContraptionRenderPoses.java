package ipl.sable.render;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.sublevel.ClientSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.neoforge.compatibility.flywheel.FlywheelCompatNeoForge;
import dev.ryanhcode.sable.neoforge.compatibility.flywheel.FlywheelCompatNeoForge.SubLevelFlwRenderState;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import ipl.sable.client.IplStraddleRenderState;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMaps;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;

/**
 * Per-level Flywheel render poses and embedding tracking for Create contraptions on sub-levels.
 *
 * <p>Isolates Sable's {@code RENDER_POSES} per {@link Level} so portal passes never clobber the
 * player level's contraption poses, seeds missing pose entries on the very first frame a
 * {@code ContraptionVisual} constructs, and refreshes rebased poses immediately on same-dimension
 * or cross-dimension handoffs. Loaded only when Sable's Flywheel compatibility is active.
 */
public final class IplContraptionRenderPoses {

    private static final Map<Level, Long2ObjectMap<SubLevelFlwRenderState>> BY_LEVEL =
        Collections.synchronizedMap(new WeakHashMap<>());
    private static final ThreadLocal<Level> VISUAL_LEVEL = new ThreadLocal<>();
    private static final Set<Entity> VISUALIZED =
        Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
    private static final Map<Entity, Object> EMBEDDINGS =
        Collections.synchronizedMap(new WeakHashMap<>());
    @Nullable
    private static volatile Optional<Field> embeddingField;

    private IplContraptionRenderPoses() {}

    public static Long2ObjectMap<SubLevelFlwRenderState> of(@Nullable Level level) {
        Level key = level != null ? level : VISUAL_LEVEL.get();
        if (key == null) key = Minecraft.getInstance().level;
        if (key == null) return Long2ObjectMaps.synchronize(new Long2ObjectOpenHashMap<>());
        return BY_LEVEL.computeIfAbsent(key, k -> Long2ObjectMaps.synchronize(new Long2ObjectOpenHashMap<>()));
    }

    /** Records a visualized contraption and ensures its sub-level pose entry is populated before matrix setup. */
    public static void remember(Entity contraption, @Nullable Object visual, Level level, float partialTick) {
        VISUALIZED.add(contraption);
        if (visual != null) {
            Object emb = extractEmbedding(visual);
            if (emb != null) EMBEDDINGS.put(contraption, emb);
        }
        if (RenderSystem.isOnRenderThread()) {
            SubLevel body = Sable.HELPER.getContaining(contraption);
            if (body instanceof ClientSubLevel clientSub) {
                ensureSubLevelState(level, clientSub, partialTick);
            }
        }
    }

    @Nullable
    public static Object embeddingOf(Entity contraption) {
        return EMBEDDINGS.get(contraption);
    }

    public static void ensure(Level level) {
        List<Entity> contraptions;
        synchronized (VISUALIZED) {
            VISUALIZED.removeIf(Entity::isRemoved);
            contraptions = new ArrayList<>(VISUALIZED);
        }
        float pt = Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false);
        for (Entity contraption : contraptions) {
            if (contraption.level() != level) continue;
            SubLevel body = Sable.HELPER.getContaining(contraption);
            if (body instanceof ClientSubLevel clientSub) {
                ensureSubLevelState(level, clientSub, pt);
            }
        }
    }

    /** Immediately updates the cached Flywheel pose of {@code sub} after a coordinate-frame rebase. */
    public static void refreshSubLevel(ClientSubLevel sub) {
        if (!RenderSystem.isOnRenderThread()) return;
        Level level = sub.getLevel();
        if (level == null) return;
        float pt = Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false);
        ensureSubLevelState(level, sub, pt);
    }

    private static void ensureSubLevelState(Level level, ClientSubLevel sub, float partialTick) {
        if (!(SubLevelContainer.getContainer(level) instanceof ClientSubLevelContainer container)) return;
        IplStraddleRenderState.suspendPose();
        try {
            FlywheelCompatNeoForge.createRenderInfo(level, sub);
            ChunkPos plotPos = sub.getPlot().plotPos;
            long plotCoord = ChunkPos.asLong(plotPos.x - container.getOrigin().x, plotPos.z - container.getOrigin().y);
            SubLevelFlwRenderState state = of(level).get(plotCoord);
            if (state != null) {
                Pose3dc pose = sub.renderPose(partialTick);
                state.sceneID = container.getLightingSceneId(sub);
                state.subLevelID = sub.getUniqueId();
                state.renderPose.set(pose);
                state.latestSkyLightScale = sub.getLatestSkyLightScale();
                state.centerChunk = sub.getPlot().getCenterChunk();
            }
        } finally {
            IplStraddleRenderState.resumePose();
        }
    }

    public static void withVisualLevel(Level level, Runnable update) {
        Level previous = VISUAL_LEVEL.get();
        VISUAL_LEVEL.set(level);
        try {
            update.run();
        } finally {
            VISUAL_LEVEL.set(previous);
        }
    }

    @Nullable
    private static Object extractEmbedding(Object visual) {
        Optional<Field> cached = embeddingField;
        if (cached == null) {
            cached = Optional.empty();
            for (Class<?> c = visual.getClass(); c != null && cached.isEmpty(); c = c.getSuperclass()) {
                for (Field f : c.getDeclaredFields()) {
                    if (f.getName().equals("embedding")) {
                        f.setAccessible(true);
                        cached = Optional.of(f);
                        break;
                    }
                }
            }
            embeddingField = cached;
        }
        if (cached.isEmpty()) return null;
        try {
            return cached.get().get(visual);
        } catch (IllegalAccessException e) {
            return null;
        }
    }
}
