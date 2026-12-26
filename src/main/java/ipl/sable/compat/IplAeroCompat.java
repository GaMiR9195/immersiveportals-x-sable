package ipl.sable.compat;

import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.contraption.PropellerBearingContraptionEntity;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.gyroscopic_propeller_bearing.GyroscopicPropellerBearingBlockEntity;
import ipl.sable.mixin.GyroscopicPropellerBearingAccessor;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;

/** Aeronautics propeller contraption and gyroscopic bearing state continuity; loaded only with Aeronautics. */
public final class IplAeroCompat {

    private record PropellerState(Quaternionf tiltQuat, Quaternionf previousTiltQuat, Direction direction) {}

    private IplAeroCompat() {}

    public static void copyControllerState(BlockEntity src, BlockEntity dst) {
        if (!(src instanceof GyroscopicPropellerBearingBlockEntity)
            || !(dst instanceof GyroscopicPropellerBearingBlockEntity)) {
            return;
        }
        GyroscopicPropellerBearingAccessor s = (GyroscopicPropellerBearingAccessor) src;
        GyroscopicPropellerBearingAccessor d = (GyroscopicPropellerBearingAccessor) dst;
        d.ipl$tiltVector().set(s.ipl$tiltVector());
        d.ipl$tiltQuat().set(s.ipl$tiltQuat());
        d.ipl$previousTiltQuat().set(s.ipl$previousTiltQuat());
        d.ipl$setInitialized(s.ipl$initialized());
        d.ipl$setCurrentGravity(s.ipl$currentGravity());
    }

    @Nullable
    public static Object captureContraptionState(Entity entity) {
        if (!(entity instanceof PropellerBearingContraptionEntity prop)) return null;
        return new PropellerState(
            new Quaternionf(prop.tiltQuat),
            new Quaternionf(prop.previousTiltQuat),
            prop.direction
        );
    }

    public static void applyContraptionState(Entity target, @Nullable Object raw) {
        if (!(target instanceof PropellerBearingContraptionEntity prop)
            || !(raw instanceof PropellerState state)) {
            return;
        }
        prop.tiltQuat = new Quaternionf(state.tiltQuat());
        prop.previousTiltQuat = new Quaternionf(state.previousTiltQuat());
        prop.direction = state.direction();
    }

    public static void syncClientContraption(Entity ghostEntity, Entity successorEntity) {
        if (!(ghostEntity instanceof PropellerBearingContraptionEntity src)
            || !(successorEntity instanceof PropellerBearingContraptionEntity dst)) {
            return;
        }
        dst.tiltQuat = new Quaternionf(src.tiltQuat);
        dst.previousTiltQuat = new Quaternionf(src.previousTiltQuat);
        dst.direction = src.direction;
        copyControllerState(src.getBearingEntity(), dst.getBearingEntity());
    }
}
