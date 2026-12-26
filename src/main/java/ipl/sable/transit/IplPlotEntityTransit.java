package ipl.sable.transit;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.physics.PhysicsPipeline;
import dev.ryanhcode.sable.api.physics.mass.MassTracker;
import dev.ryanhcode.sable.api.sublevel.KinematicContraption;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.plot.PlotChunkHolder;
import dev.ryanhcode.sable.sublevel.plot.ServerLevelPlot;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import qouteall.imm_ptl.core.portal.Portal;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * Two-phase cross-dimension relocation of plot-resident entities and kinematic contraptions.
 *
 * <p>Phase 1 ({@link #moveToPlot}) transfers entities and passenger hierarchies while preserving
 * UUIDs, controller links, sub-tick rotation history, and plot-local coordinates, then builds
 * contraption mass properties and registers contraptions into the destination plot so the
 * successor sub-level computes its exact merged centre of mass.
 *
 * <p>Phase 2 ({@link #activatePhysics}) registers those contraptions into the destination Rapier
 * pipeline once the successor's merged centre of mass has been uploaded.
 */
final class IplPlotEntityTransit {
    private static final Logger LOG = LoggerFactory.getLogger("ipl-sable-flip");

    record PreparedTransit(
        List<KinematicContraption> pipelineQueue,
        List<Entity> fallbackQueue,
        List<Entity> spawnedRoots
    ) {}

    private record EntityTree(
        Entity original,
        UUID uuid,
        EntityType<?> type,
        Vec3 targetPos,
        Vec3 deltaMovement,
        float yRot,
        float xRot,
        CompoundTag nbt,
        @Nullable Object contraptionState,
        List<EntityTree> passengers
    ) {}

    @Nullable private static volatile Optional<Method> sableBuildProperties;
    @Nullable private static volatile Optional<Field> sableInitializedField;
    @Nullable private static volatile Optional<Method> sableFallbackInit;

    private IplPlotEntityTransit() {}

    static PreparedTransit moveToPlot(ServerSubLevel source, ServerSubLevel target,
                                      ServerLevel from, ServerLevel to) {
        ServerLevelPlot srcPlot = source.getPlot();
        ServerLevelPlot dstPlot = target.getPlot();
        Set<UUID> visited = new HashSet<>();
        List<KinematicContraption> pipelineQueue = new ArrayList<>(2);
        List<Entity> fallbackQueue = new ArrayList<>(0);
        List<Entity> spawnedRoots = new ArrayList<>(2);

        for (PlotChunkHolder holder : new ArrayList<>(srcPlot.getLoadedChunks())) {
            ChunkPos srcChunk = holder.getChunk().getPos();
            ChunkPos dstChunk = dstPlot.toGlobal(srcPlot.toLocal(srcChunk));
            int dx = dstChunk.getMinBlockX() - srcChunk.getMinBlockX();
            int dz = dstChunk.getMinBlockZ() - srcChunk.getMinBlockZ();
            AABB box = new AABB(srcChunk.getMinBlockX(), from.getMinBuildHeight(), srcChunk.getMinBlockZ(),
                srcChunk.getMinBlockX() + 16.0, from.getMaxBuildHeight(), srcChunk.getMinBlockZ() + 16.0);
            for (Entity entity : from.getEntitiesOfClass(Entity.class, box)) {
                if (entity instanceof Portal || entity instanceof ServerPlayer || entity.isRemoved()
                    || entity.getVehicle() != null || !visited.add(entity.getUUID())
                    || Sable.HELPER.getContaining(entity) != source) {
                    continue;
                }
                Entity spawned = moveRoot(entity, dx, dz, source, target, to, pipelineQueue, fallbackQueue);
                if (spawned != null) spawnedRoots.add(spawned);
            }
        }
        return new PreparedTransit(pipelineQueue, fallbackQueue, spawnedRoots);
    }

    static void activatePhysics(PreparedTransit transit, ServerSubLevel target, ServerLevel to) {
        if (!transit.pipelineQueue().isEmpty()) {
            PhysicsPipeline pipeline = SubLevelPhysicsSystem.require(to).getPipeline();
            for (KinematicContraption kc : transit.pipelineQueue()) {
                if (!kc.sable$isValid()) continue;
                try {
                    pipeline.add(kc);
                    markSableInitialized(kc);
                } catch (RuntimeException e) {
                    LOG.error("[IPL-MOVE] failed to register contraption {} in destination physics", kc, e);
                }
            }
        }
        if (!transit.fallbackQueue().isEmpty()) {
            for (Entity entity : transit.fallbackQueue()) {
                invokeFallbackInit(entity);
            }
            target.updateMergedMassData(1.0f);
            var com = target.getMassTracker().getCenterOfMass();
            if (com != null) {
                target.logicalPose().rotationPoint().set(com);
                SubLevelPhysicsSystem.require(to).getPipeline().onStatsChanged(target);
            }
        }
    }

    /**
     * When a body flips into a destination dimension that already completed its {@code ServerLevel.tick}
     * in the current server tick (for example Nether -> Overworld), neither the source nor destination
     * level would tick the relocated plot entities and block entities this tick. Run their single tick
     * in vanilla order (entities, then block entities) so contraption angles and kinetic controllers
     * advance continuously without a 1-tick freeze or sub-tick COM snapback.
     */
    @SuppressWarnings("unchecked")
    static void catchUpMissedLevelTick(PreparedTransit transit, ServerSubLevel target, ServerLevel to) {
        for (Entity root : transit.spawnedRoots()) {
            if (root.isRemoved() || root.getVehicle() != null) continue;
            try {
                to.tickNonPassenger(root);
            } catch (RuntimeException e) {
                LOG.warn("[IPL-MOVE] catch-up entity tick failed for {}", root, e);
            }
        }
        for (PlotChunkHolder holder : target.getPlot().getLoadedChunks()) {
            var chunk = holder.getChunk();
            if (chunk == null) continue;
            for (var be : new ArrayList<>(chunk.getBlockEntities().values())) {
                if (be.isRemoved() || !be.hasLevel()) continue;
                var state = be.getBlockState();
                var ticker = (net.minecraft.world.level.block.entity.BlockEntityTicker<net.minecraft.world.level.block.entity.BlockEntity>)
                    state.getTicker(to, (net.minecraft.world.level.block.entity.BlockEntityType<net.minecraft.world.level.block.entity.BlockEntity>) be.getType());
                if (ticker == null) continue;
                try {
                    ticker.tick(to, be.getBlockPos(), state, be);
                } catch (RuntimeException e) {
                    LOG.warn("[IPL-MOVE] catch-up block-entity tick failed at {}", be.getBlockPos(), e);
                }
            }
        }
    }

    @Nullable
    private static Entity moveRoot(Entity root, int dx, int dz, ServerSubLevel source, ServerSubLevel target,
                                   ServerLevel to, List<KinematicContraption> pipelineQueue, List<Entity> fallbackQueue) {
        EntityTree tree;
        try {
            tree = captureTree(root, dx, dz);
        } catch (RuntimeException e) {
            LOG.warn("[IPL-MOVE] failed to snapshot plot entity {} of {}", root, source.getUniqueId(), e);
            return null;
        }
        removeTreeBottomUp(tree);
        return spawnTreeTopDown(tree, dx, dz, source, target, to, pipelineQueue, fallbackQueue);
    }

    private static EntityTree captureTree(Entity entity, int dx, int dz) {
        List<EntityTree> children = new ArrayList<>();
        for (Entity passenger : entity.getPassengers()) {
            if (passenger instanceof ServerPlayer || passenger.isRemoved()) continue;
            children.add(captureTree(passenger, dx, dz));
        }
        Object contraptionState = IplContraptions.captureTransferState(entity);
        Vec3 targetPos = entity.position().add(dx, 0.0, dz);
        CompoundTag tag = entity.saveWithoutId(new CompoundTag());
        tag.remove("Passengers");
        ListTag posList = new ListTag();
        posList.add(DoubleTag.valueOf(targetPos.x));
        posList.add(DoubleTag.valueOf(targetPos.y));
        posList.add(DoubleTag.valueOf(targetPos.z));
        tag.put("Pos", posList);
        if ((dx != 0 || dz != 0) && tag.contains("Contraption", Tag.TAG_COMPOUND)) {
            CompoundTag cTag = tag.getCompound("Contraption");
            NbtUtils.readBlockPos(cTag, "Anchor").ifPresent(
                anchor -> cTag.put("Anchor", NbtUtils.writeBlockPos(anchor.offset(dx, 0, dz)))
            );
        }
        return new EntityTree(
            entity,
            entity.getUUID(),
            entity.getType(),
            targetPos,
            entity.getDeltaMovement(),
            entity.getYRot(),
            entity.getXRot(),
            tag,
            contraptionState,
            children
        );
    }

    /**
     * Removes passengers before their vehicle with actor-stop muted so riding contraptions
     * (such as stabilized sub-contraptions or minecart contraptions) never disassemble on dismount.
     */
    private static void removeTreeBottomUp(EntityTree node) {
        for (EntityTree child : node.passengers()) {
            removeTreeBottomUp(child);
        }
        IplContraptions.prepareCrossDimRemoval(node.original());
        if (!node.original().isRemoved()) {
            node.original().remove(Entity.RemovalReason.CHANGED_DIMENSION);
        }
    }

    @Nullable
    private static Entity spawnTreeTopDown(EntityTree node, int dx, int dz, ServerSubLevel source,
                                           ServerSubLevel target, ServerLevel to,
                                           List<KinematicContraption> pipelineQueue, List<Entity> fallbackQueue) {
        Entity moved = node.type().create(to);
        if (moved == null) return null;
        moved.setUUID(node.uuid());
        // Position must be in the destination plot BEFORE load() so relative BlockPos tags resolve properly.
        moved.moveTo(node.targetPos().x, node.targetPos().y, node.targetPos().z, node.yRot(), node.xRot());
        moved.load(node.nbt());
        moved.moveTo(node.targetPos().x, node.targetPos().y, node.targetPos().z, node.yRot(), node.xRot());
        moved.setDeltaMovement(node.deltaMovement());

        if (!to.addFreshEntity(moved) || moved.isRemoved()) {
            LOG.warn("[IPL-MOVE] could not add relocated plot entity {} to {}", node.uuid(), to.dimension().location());
            return null;
        }

        for (EntityTree child : node.passengers()) {
            Entity movedChild = spawnTreeTopDown(child, dx, dz, source, target, to, pipelineQueue, fallbackQueue);
            if (movedChild != null) {
                movedChild.startRiding(moved, true);
            }
        }

        if (IplContraptions.isContraption(moved)) {
            boolean driven = IplContraptions.applyTransferState(moved, node.contraptionState(), dx, dz);
            stageContraptionOnPlot(moved, target, pipelineQueue, fallbackQueue);
            LOG.debug("[IPL-MOVE] contraption {} of {} -> {} at {} (shift {}, {}), controller {}",
                moved.getUUID(), source.getUniqueId(), to.dimension().location(),
                BlockPos.containing(moved.position()), dx, dz, driven ? "attached" : "uncontrolled");
        }
        return moved;
    }

    private static void stageContraptionOnPlot(Entity moved, ServerSubLevel target,
                                               List<KinematicContraption> pipelineQueue, List<Entity> fallbackQueue) {
        if (!(moved instanceof KinematicContraption kc)) return;
        Optional<Method> buildProps = resolveBuildProperties(moved.getClass());
        Optional<Field> initField = resolveInitializedField(moved.getClass());
        if (buildProps.isEmpty() || initField.isEmpty()) {
            fallbackQueue.add(moved);
            return;
        }
        try {
            buildProps.get().invoke(moved);
            MassTracker tracker = kc.sable$getMassTracker();
            if (tracker == null || tracker.getCenterOfMass() == null) {
                initField.get().setBoolean(moved, true);
                return;
            }
            target.getPlot().addContraption(kc);
            pipelineQueue.add(kc);
        } catch (ReflectiveOperationException | RuntimeException e) {
            LOG.debug("[IPL-MOVE] staging contraption {} via fallback init", moved, e);
            fallbackQueue.add(moved);
        }
    }

    private static void markSableInitialized(KinematicContraption kc) {
        Optional<Field> field = resolveInitializedField(kc.getClass());
        if (field.isPresent()) {
            try {
                field.get().setBoolean(kc, true);
            } catch (IllegalAccessException e) {
                LOG.debug("[IPL-MOVE] could not set sable$initialized on {}", kc, e);
            }
        }
    }

    private static Optional<Method> resolveBuildProperties(Class<?> type) {
        Optional<Method> cached = sableBuildProperties;
        if (cached != null) return cached;
        for (Class<?> c = type; c != null; c = c.getSuperclass()) {
            for (Method method : c.getDeclaredMethods()) {
                if (method.getName().endsWith("sable$buildProperties") && method.getParameterCount() == 0) {
                    method.setAccessible(true);
                    return sableBuildProperties = Optional.of(method);
                }
            }
        }
        return sableBuildProperties = Optional.empty();
    }

    private static Optional<Field> resolveInitializedField(Class<?> type) {
        Optional<Field> cached = sableInitializedField;
        if (cached != null) return cached;
        for (Class<?> c = type; c != null; c = c.getSuperclass()) {
            for (Field field : c.getDeclaredFields()) {
                if (field.getName().endsWith("sable$initialized") && field.getType() == boolean.class) {
                    field.setAccessible(true);
                    return sableInitializedField = Optional.of(field);
                }
            }
        }
        return sableInitializedField = Optional.empty();
    }

    private static void invokeFallbackInit(Entity contraption) {
        Optional<Method> init = sableFallbackInit;
        if (init == null) {
            init = Optional.empty();
            for (Class<?> c = contraption.getClass(); c != null && init.isEmpty(); c = c.getSuperclass()) {
                for (Method method : c.getDeclaredMethods()) {
                    if (method.getName().endsWith("sable$contraptionInitialize")
                        && method.getParameterCount() == 1
                        && method.getParameterTypes()[0] == CallbackInfo.class) {
                        method.setAccessible(true);
                        init = Optional.of(method);
                    }
                }
            }
            sableFallbackInit = init;
        }
        if (init.isEmpty()) return;
        try {
            init.get().invoke(contraption, new CallbackInfo("tick", false));
        } catch (ReflectiveOperationException | RuntimeException e) {
            LOG.debug("[IPL-MOVE] fallback contraption init deferred to first tick for {}", contraption, e);
        }
    }
}
