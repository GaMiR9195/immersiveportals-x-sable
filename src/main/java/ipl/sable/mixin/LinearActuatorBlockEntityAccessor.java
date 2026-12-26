package ipl.sable.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Access to Create linear actuator motion flags and client sync diff. */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.contraptions.piston.LinearActuatorBlockEntity", remap = false)
public interface LinearActuatorBlockEntityAccessor {

    @Accessor("waitingForSpeedChange")
    boolean ipl$waitingForSpeedChange();

    @Accessor("waitingForSpeedChange")
    void ipl$setWaitingForSpeedChange(boolean waiting);

    @Accessor("forceMove")
    boolean ipl$forceMove();

    @Accessor("forceMove")
    void ipl$setForceMove(boolean forceMove);

    @Accessor("clientOffsetDiff")
    void ipl$setClientOffsetDiff(float diff);
}
