package ipl.sable.mixin.client;

import ipl.sable.client.IplParentDimSync;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Contraptions of a transit ghost leave with the ghost, not when the server moves them ({@link IplParentDimSync#keepWithGhost}). */
@Mixin(ClientLevel.class)
public abstract class ClientLevelGhostEntityMixin {

    @Inject(method = "removeEntity", at = @At("HEAD"), cancellable = true)
    private void ipl$keepWithGhost(int entityId, Entity.RemovalReason reason, CallbackInfo ci) {
        if (IplParentDimSync.keepWithGhost((ClientLevel) (Object) this, entityId)) ci.cancel();
    }
}
