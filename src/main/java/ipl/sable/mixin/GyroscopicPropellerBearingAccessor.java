package ipl.sable.mixin;

import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Optional access to Aeronautics gyroscopic propeller bearing tilt state. */
@Pseudo
@Mixin(targets = "dev.eriksonn.aeronautics.content.blocks.propeller.bearing.gyroscopic_propeller_bearing.GyroscopicPropellerBearingBlockEntity", remap = false)
public interface GyroscopicPropellerBearingAccessor {

    @Accessor("previousTiltQuat")
    Quaternionf ipl$previousTiltQuat();

    @Accessor("tiltQuat")
    Quaternionf ipl$tiltQuat();

    @Accessor("tiltVector")
    Vector3d ipl$tiltVector();

    @Accessor("initialized")
    boolean ipl$initialized();

    @Accessor("initialized")
    void ipl$setInitialized(boolean initialized);

    @Accessor("currentGravity")
    double ipl$currentGravity();

    @Accessor("currentGravity")
    void ipl$setCurrentGravity(double gravity);
}
