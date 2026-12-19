package ipl.sable.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.visual.AbstractEntityVisual;
import ipl.sable.render.IplContraptionRenderPoses;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/**
 * Binds each contraption visual's transform update to its own client level and ensures its
 * sub-level render pose entry exists even on the visual's construction frame.
 */
@Pseudo
@Mixin(
    targets = {
        "com.simibubi.create.content.contraptions.render.ContraptionVisual",
        "com.simibubi.create.content.trains.entity.CarriageContraptionVisual"
    },
    remap = false
)
public abstract class ContraptionVisualLevelMixin extends AbstractEntityVisual<Entity> {

    private ContraptionVisualLevelMixin(VisualizationContext ctx, Entity entity, float partialTick) {
        super(ctx, entity, partialTick);
    }

    @WrapMethod(method = "setEmbeddingMatrices(F)V")
    private void ipl$setEmbeddingMatrices(float partialTick, Operation<Void> original) {
        IplContraptionRenderPoses.remember(this.entity, this, this.level, partialTick);
        IplContraptionRenderPoses.withVisualLevel(this.level, () -> original.call(partialTick));
    }

    @WrapMethod(method = "animate(F)V")
    private void ipl$animate(float partialTick, Operation<Void> original) {
        IplContraptionRenderPoses.remember(this.entity, this, this.level, partialTick);
        IplContraptionRenderPoses.withVisualLevel(this.level, () -> original.call(partialTick));
    }
}
