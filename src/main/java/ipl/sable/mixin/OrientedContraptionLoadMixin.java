package ipl.sable.mixin;

import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Initializes {@code prevYaw} and {@code prevPitch} on loaded or spawned oriented contraptions
 * (stabilized sub-contraptions, minecart contraptions) so their first rendered frame does not
 * interpolate from zero.
 */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.contraptions.OrientedContraptionEntity", remap = false)
public abstract class OrientedContraptionLoadMixin {

    @Shadow
    public float yaw;

    @Shadow
    public float prevYaw;

    @Shadow
    public float pitch;

    @Shadow
    public float prevPitch;

    @Inject(method = "readAdditional", at = @At("TAIL"))
    private void ipl$restAtLoadedOrientation(CompoundTag compound, boolean spawnPacket, CallbackInfo ci) {
        if (!compound.contains("ForceYaw")) {
            prevYaw = yaw;
        }
        prevPitch = pitch;
    }
}
