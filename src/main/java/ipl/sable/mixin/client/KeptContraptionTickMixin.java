package ipl.sable.mixin.client;

import com.simibubi.create.content.contraptions.IControlContraption;
import ipl.sable.client.IplParentDimSync;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * A controlled contraption a transit ghost still shows keeps turning at its last rate when its
 * controller on the ghost's plot is gone, instead of being discarded: it stays visible and in
 * motion until its copy on the moved ship takes over ({@link IplParentDimSync#keepWithGhost}).
 */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.contraptions.ControlledContraptionEntity", remap = false)
public abstract class KeptContraptionTickMixin {

    @Shadow
    protected BlockPos controllerPos;

    @Shadow
    protected float angle;

    @Shadow
    protected float prevAngle;

    @Shadow
    protected float angleDelta;

    @Shadow
    protected abstract IControlContraption getController();

    @Inject(method = "tickContraption", at = @At("HEAD"), cancellable = true)
    private void ipl$turnWithGhost(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (!self.level().isClientSide() || !IplParentDimSync.ghostKeeps(self.getUUID())) return;
        if (controllerPos != null && self.level().isLoaded(controllerPos) && getController() != null) return;
        prevAngle = angle;
        angle += angleDelta;
        ci.cancel();
    }
}
