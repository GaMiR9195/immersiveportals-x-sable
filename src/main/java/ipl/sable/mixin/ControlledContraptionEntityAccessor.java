package ipl.sable.mixin;

import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Access to Create controlled-contraption controller link and sub-tick rotation angles. */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.contraptions.ControlledContraptionEntity", remap = false)
public interface ControlledContraptionEntityAccessor {

    @Accessor("controllerPos")
    BlockPos ipl$controllerPos();

    @Accessor("controllerPos")
    void ipl$setControllerPos(BlockPos pos);

    @Accessor("angle")
    float ipl$angle();

    @Accessor("angle")
    void ipl$setAngle(float angle);

    @Accessor("prevAngle")
    float ipl$prevAngle();

    @Accessor("prevAngle")
    void ipl$setPrevAngle(float prevAngle);

    @Accessor("angleDelta")
    float ipl$angleDelta();

    @Accessor("angleDelta")
    void ipl$setAngleDelta(float angleDelta);
}
