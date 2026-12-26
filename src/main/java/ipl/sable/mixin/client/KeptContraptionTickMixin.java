package ipl.sable.mixin.client;

import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import com.simibubi.create.content.contraptions.IControlContraption;
import com.simibubi.create.content.contraptions.bearing.MechanicalBearingBlockEntity;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import ipl.sable.client.IplParentDimSync;
import ipl.sable.mixin.MechanicalBearingBlockEntityAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Maintains client rotation continuity for controlled contraptions on sub-levels:
 * <ul>
 *   <li>Keeps transit-ghost contraptions turning smoothly after their source controller disappears.</li>
 *   <li>Prevents freshly spawned plot contraptions from discarding themselves while plot chunk
 *       block entities are still arriving (Sable's client chunk cache reports empty plot slots as loaded).</li>
 *   <li>Seeds initial angular velocity from the live client bearing on first attachment so newly
 *       spawned contraptions never freeze for a tick with {@code prevAngle == angle}.</li>
 * </ul>
 */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.contraptions.ControlledContraptionEntity", remap = false)
public abstract class KeptContraptionTickMixin {

    @Unique
    private static final int IPL_CONTROLLER_ARRIVAL_GRACE_TICKS = 60;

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
    private void ipl$maintainSubLevelContinuity(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (!self.level().isClientSide()) return;

        IControlContraption controller = controllerPos != null && self.level().isLoaded(controllerPos)
            ? getController()
            : null;

        if (controller == null) {
            boolean keptByGhost = IplParentDimSync.ghostKeeps(self.getUUID());
            boolean awaitingPlotChunk = !keptByGhost
                && controllerPos != null
                && self.tickCount < IPL_CONTROLLER_ARRIVAL_GRACE_TICKS
                && Sable.HELPER.getContaining(self) instanceof ClientSubLevel sub
                && !sub.isRemoved()
                && self.level().getBlockState(controllerPos).isAir();
            if (keptByGhost || awaitingPlotChunk) {
                prevAngle = angle;
                angle = (angle + angleDelta) % 360.0f;
                ci.cancel();
            }
            return;
        }

        if (self instanceof AbstractContraptionEntity ace
            && !controller.isAttachedTo(ace)
            && angleDelta == 0.0f
            && prevAngle == angle
            && controller instanceof MechanicalBearingBlockEntity bearing
            && bearing.isRunning()) {
            float speed = bearing.getAngularSpeed();
            if (speed != 0.0f) {
                float liveAngle = ((MechanicalBearingBlockEntityAccessor) bearing).ipl$angle();
                angle = liveAngle;
                prevAngle = liveAngle - speed;
                angleDelta = speed;
            }
        }
    }
}
