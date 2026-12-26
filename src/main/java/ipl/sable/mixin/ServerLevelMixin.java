package ipl.sable.mixin;

import ipl.sable.atlas.IplFusedStep;
import ipl.sable.transit.IplProjectionRaycast;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

/**
 * Server twin of {@code ClientLevelMixin}: projectiles, mob line of sight,
 * explosions' exposure rays, Create's raycasts, item use validation — every server
 * {@code clip} hits straddling ships piece-by-piece (each piece only on its own blocks,
 * images through every session including chains, foreign images included).
 * Без этого стрела проходила бы сквозь видимую часть корабля за порталом и попадала в
 * "призрака" на исходной стороне.
 */
@Mixin(value = ServerLevel.class, priority = 1200)
public abstract class ServerLevelMixin implements BlockGetter {

    @Inject(method = "tick(Ljava/util/function/BooleanSupplier;)V", at = @At("RETURN"))
    private void ipl$recordLevelTickCompleted(BooleanSupplier hasTimeLeft, CallbackInfo ci) {
        IplFusedStep.markLevelTickCompleted((ServerLevel) (Object) this);
    }

    @Override
    public BlockHitResult clip(ClipContext ctx) {
        IplProjectionRaycast.Plan plan = IplProjectionRaycast.plan((ServerLevel) (Object) this, ctx);
        if (plan == null) {
            return BlockGetter.super.clip(ctx);
        }
        BlockHitResult base;
        plan.mask();
        try {
            base = BlockGetter.super.clip(ctx);
        } finally {
            plan.unmask();
        }
        return plan.finish(base);
    }
}
