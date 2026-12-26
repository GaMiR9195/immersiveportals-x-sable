package ipl.sable.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Access to Create bearing rotation and client sync fields. */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.contraptions.bearing.MechanicalBearingBlockEntity", remap = false)
public interface MechanicalBearingBlockEntityAccessor {

    @Accessor("angle")
    float ipl$angle();

    @Accessor("angle")
    void ipl$setAngle(float angle);

    @Accessor("prevAngle")
    float ipl$prevAngle();

    @Accessor("prevAngle")
    void ipl$setPrevAngle(float prevAngle);

    @Accessor("clientAngleDiff")
    void ipl$setClientAngleDiff(float diff);

    @Accessor("assembleNextTick")
    boolean ipl$assembleNextTick();

    @Accessor("assembleNextTick")
    void ipl$setAssembleNextTick(boolean assemble);
}
