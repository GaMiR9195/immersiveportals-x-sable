package ipl.sable.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import ipl.sable.render.IplContraptionPieceRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Routes straddling Create contraption draws through per-piece block, BE, and actor rendering. */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.contraptions.render.ContraptionEntityRenderer", remap = false)
public abstract class ContraptionEntityRendererMixin {

    @Inject(
        method = "render(Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void ipl$renderArmedPiece(AbstractContraptionEntity entity, float yaw, float partialTicks,
                                      PoseStack poseStack, MultiBufferSource buffers, int overlay, CallbackInfo ci) {
        if (IplContraptionPieceRenderer.tryRenderArmed(entity, partialTicks, poseStack, buffers)) {
            ci.cancel();
        }
    }
}
