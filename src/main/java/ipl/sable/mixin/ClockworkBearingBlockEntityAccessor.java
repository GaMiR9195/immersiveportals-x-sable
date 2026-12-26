package ipl.sable.mixin;

import com.simibubi.create.content.contraptions.ControlledContraptionEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Access to Create clockwork bearing hand attachments and client sync diffs. */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.contraptions.bearing.ClockworkBearingBlockEntity", remap = false)
public interface ClockworkBearingBlockEntityAccessor {

    @Accessor("hourHand")
    ControlledContraptionEntity ipl$hourHand();

    @Accessor("minuteHand")
    ControlledContraptionEntity ipl$minuteHand();

    @Accessor("hourAngle")
    void ipl$setHourAngle(float angle);

    @Accessor("minuteAngle")
    void ipl$setMinuteAngle(float angle);

    @Accessor("clientHourAngleDiff")
    void ipl$setClientHourAngleDiff(float diff);

    @Accessor("clientMinuteAngleDiff")
    void ipl$setClientMinuteAngleDiff(float diff);
}
