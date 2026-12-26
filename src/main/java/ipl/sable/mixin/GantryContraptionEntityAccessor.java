package ipl.sable.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Access to Create gantry contraption motion and client offset diff. */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.contraptions.gantry.GantryContraptionEntity", remap = false)
public interface GantryContraptionEntityAccessor {

    @Accessor("axisMotion")
    double ipl$axisMotion();

    @Accessor("axisMotion")
    void ipl$setAxisMotion(double motion);

    @Accessor("clientOffsetDiff")
    void ipl$setClientOffsetDiff(double diff);
}
