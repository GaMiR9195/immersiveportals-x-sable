package ipl.sable.transit;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.plot.PlotChunkHolder;
import dev.ryanhcode.sable.sublevel.plot.ServerLevelPlot;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import qouteall.imm_ptl.core.portal.Portal;
import qouteall.imm_ptl.core.teleportation.ServerTeleportationManager;

import java.lang.reflect.Method;
import java.util.Optional;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.ArrayList;
import java.util.List;

/**
 * Entities living in a body's plot (contraptions, seats, frames) when the body moves to another
 * dimension: they go to the same plot-local place in the successor's plot, with the non-player
 * entities riding them. A controlled contraption keeps its controller (the bearing keeps turning
 * it) even when the successor got another slot. Clients receive them in the destination level
 * with their spawn data ({@code MixinClientPayloadHandler}).
 */
final class IplPlotEntityTransit {
    private static final Logger LOG = LoggerFactory.getLogger("ipl-sable-flip");

    private IplPlotEntityTransit() {}

    /**
     * Moves the entities of {@code source}'s plot in {@code from} into {@code target}'s plot in
     * {@code to}. Sable's box queries also return world entities around the body and entities of
     * other plots: only entities of this plot move.
     */
    static void moveAll(ServerSubLevel source, ServerSubLevel target, ServerLevel from, ServerLevel to) {
        ServerLevelPlot srcPlot = source.getPlot();
        ServerLevelPlot dstPlot = target.getPlot();
        for (PlotChunkHolder holder : new ArrayList<>(srcPlot.getLoadedChunks())) {
            ChunkPos srcChunk = holder.getChunk().getPos();
            ChunkPos dstChunk = dstPlot.toGlobal(srcPlot.toLocal(srcChunk));
            int dx = dstChunk.getMinBlockX() - srcChunk.getMinBlockX();
            int dz = dstChunk.getMinBlockZ() - srcChunk.getMinBlockZ();
            AABB box = new AABB(srcChunk.getMinBlockX(), from.getMinBuildHeight(), srcChunk.getMinBlockZ(),
                srcChunk.getMinBlockX() + 16.0, from.getMaxBuildHeight(), srcChunk.getMinBlockZ() + 16.0);
            for (Entity entity : from.getEntitiesOfClass(Entity.class, box)) {
                if (entity instanceof Portal || entity instanceof ServerPlayer || entity.isRemoved()
                    || entity.getVehicle() != null || Sable.HELPER.getContaining(entity) != source) continue;
                move(entity, dx, dz, to, source);
            }
        }
    }

    /** Moves {@code entity} and the non-player entities riding it; returns its successor, or null. */
    @Nullable
    private static Entity move(Entity entity, int dx, int dz, ServerLevel to, ServerSubLevel source) {
        List<Entity> riders = new ArrayList<>();
        for (Entity rider : entity.getPassengers()) if (!(rider instanceof ServerPlayer)) riders.add(rider);
        boolean shifted = IplContraptions.shiftController(entity, dx, dz);
        Entity moved;
        try {
            moved = ServerTeleportationManager.teleportEntityGeneral(entity, entity.position().add(dx, 0.0, dz), to);
        } catch (RuntimeException e) {
            if (shifted) IplContraptions.shiftController(entity, -dx, -dz);
            LOG.warn("[IPL-MOVE] failed to relocate plot entity {} of {}", entity, source.getUniqueId(), e);
            return null;
        }
        if (moved == null) {
            if (shifted) IplContraptions.shiftController(entity, -dx, -dz);
            return null;
        }
        if (moved.isRemoved()) return null;
        moved.setDeltaMovement(entity.getDeltaMovement());
        boolean driven = IplContraptions.attachController(moved);
        if (IplContraptions.isContraption(moved)) {
            joinBodyNow(moved);
            LOG.info("[IPL-MOVE] contraption #{} of {} -> {} at {} (plot shift {}, {}), controller {}", moved.getId(),
                source.getUniqueId(), to.dimension().location(), moved.blockPosition(), dx, dz,
                driven ? "attached" : "missing");
        }
        for (Entity rider : riders) {
            Entity movedRider = move(rider, dx, dz, to, source);
            if (movedRider != null) movedRider.startRiding(moved, true);
        }
        return moved;
    }

    /** Sable's first-tick set-up of a contraption (into its body's plot and physics); null when absent. */
    @Nullable
    private static volatile Optional<Method> sableSetUp;

    /**
     * Puts a moved contraption into the successor's plot and physics now. Sable does it at the
     * contraption's first tick, after the next physics step: for that step the successor had
     * neither the contraption's collider nor its mass, and the same staff spring or thrust
     * kicked a lighter body (the bump at the exit).
     */
    private static void joinBodyNow(Entity contraption) {
        Optional<Method> setUp = sableSetUp;
        if (setUp == null) sableSetUp = setUp = findSableSetUp(contraption.getClass());
        if (setUp.isEmpty()) return;
        try {
            setUp.get().invoke(contraption, new CallbackInfo("tick", false));
        } catch (ReflectiveOperationException | RuntimeException e) {
            LOG.debug("[IPL-MOVE] contraption {} joins its body at its first tick", contraption, e);
        }
    }

    /** Sable's injector merged into the contraption class (Mixin prefixes handler names). */
    private static Optional<Method> findSableSetUp(Class<?> type) {
        for (Class<?> c = type; c != null; c = c.getSuperclass()) {
            for (Method method : c.getDeclaredMethods()) {
                if (!method.getName().endsWith("sable$contraptionInitialize")) continue;
                if (method.getParameterCount() != 1 || method.getParameterTypes()[0] != CallbackInfo.class) continue;
                method.setAccessible(true);
                return Optional.of(method);
            }
        }
        LOG.warn("[IPL-MOVE] Sable's contraption set-up not found; moved contraptions join their body a tick late");
        return Optional.empty();
    }
}
