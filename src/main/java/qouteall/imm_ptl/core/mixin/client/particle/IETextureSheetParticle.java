package qouteall.imm_ptl.core.mixin.client.particle;

import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(TextureSheetParticle.class)
public interface IETextureSheetParticle {
    @Accessor("sprite")
    TextureAtlasSprite ip_getSprite();
}
