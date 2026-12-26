package ipl.sable.transit;

import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

/**
 * Adapter for kinematic structures mounted on sub-level bodies (such as Create contraptions),
 * exposing their active blocks, rotational frame, entity collision, and cross-dimension state transfer.
 */
public interface IplContraptionKind {

    boolean owns(Entity entity);

    boolean isHollow(Entity entity);

    default boolean isRenderReady(Entity entity) {
        return !isHollow(entity);
    }

    @Nullable
    IplContraptionShape shape(Entity entity, float partialTick);

    @Nullable
    double[] reach(Entity entity);

    default void recordPoseSample(Entity entity, float partialTick) {}

    default void collideEntities(Entity entity) {}

    default void prepareCrossDimRemoval(Entity entity) {}

    @Nullable
    default Object captureTransferState(Entity entity) {
        return null;
    }

    default boolean applyTransferState(Entity moved, @Nullable Object state, int dx, int dz) {
        return false;
    }

    default boolean shiftController(Entity entity, int dx, int dz) {
        return false;
    }

    default boolean attachController(Entity entity) {
        return false;
    }

    default void syncClientSuccessor(Entity ghostEntity, Entity successorEntity, double shiftX, double shiftZ) {}
}
