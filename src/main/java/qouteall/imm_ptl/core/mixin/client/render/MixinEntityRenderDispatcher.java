package qouteall.imm_ptl.core.mixin.client.render;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import ipl.sable.render.route.IplEntityPortalModels;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import qouteall.imm_ptl.core.render.CrossPortalEntityRenderer;


@Mixin(EntityRenderDispatcher.class)
public class MixinEntityRenderDispatcher {
    @Inject(
        method = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;shouldRender(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/culling/Frustum;DDD)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private void onShouldRenderEntity(
        Entity entity_1,
        Frustum frustum_1,
        double double_1,
        double double_2,
        double double_3,
        CallbackInfoReturnable<Boolean> cir
    ) {
        if (!CrossPortalEntityRenderer.shouldRenderEntityNow(entity_1)) {
            cir.setReturnValue(false);
            cir.cancel();
        }
    }

    @ModifyReturnValue(
        method = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;shouldRender(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/culling/Frustum;DDD)Z",
        at = @At("RETURN")
    )
    private boolean ip_rescueOversizedModelFrustum(
        boolean original, Entity entity, Frustum frustum, double camX, double camY, double camZ
    ) {
        return IplEntityPortalModels.inFrustum(entity, frustum, original);
    }
    
    @WrapMethod(
        method = "render(Lnet/minecraft/world/entity/Entity;DDDFFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"
    )
    private void ip_drawSeenFromOutside(
        Entity entity, double x, double y, double z, float yaw, float partialTick,
        PoseStack poseStack, MultiBufferSource buffers, int light, Operation<Void> original
    ) {
        if (!CrossPortalEntityRenderer.isDrawnFromOutside(entity)) {
            original.call(entity, x, y, z, yaw, partialTick, poseStack, buffers, light);
            return;
        }
        CrossPortalEntityRenderer.beginDrawFromOutside();
        try {
            original.call(entity, x, y, z, yaw, partialTick, poseStack, buffers, light);
        }
        finally {
            CrossPortalEntityRenderer.endDrawFromOutside();
        }
    }
}
