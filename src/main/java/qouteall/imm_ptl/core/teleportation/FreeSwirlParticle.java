package qouteall.imm_ptl.core.teleportation;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.phys.Vec3;

/**
 * A portal swirl that left its path at an opening: an ordinary moving particle with block
 * collision and drag, so it goes through portals like any other. It keeps the swirl's look
 * (sprite, colour, size, full glow) and dissolves to fully transparent before it disappears.
 */
final class FreeSwirlParticle extends TextureSheetParticle {
    private static final float DRAG = 0.96f;

    private final float startAlpha;
    private final float fadeFrom;

    /** Continues a swirl seamlessly: same previous and current position, velocity of its last step. */
    FreeSwirlParticle(ClientLevel level, Vec3 old, Vec3 pos, Vec3 velocity, TextureAtlasSprite sprite,
                      float[] color, float alpha, float size, int lifetime, int fadeTicks) {
        super(level, pos.x, pos.y, pos.z);
        setSprite(sprite);
        setColor(color[0], color[1], color[2]);
        this.alpha = alpha;
        this.startAlpha = alpha;
        this.quadSize = size;
        this.lifetime = lifetime;
        this.fadeFrom = lifetime - fadeTicks;
        this.friction = DRAG;
        this.gravity = 0.0f;
        this.hasPhysics = true;
        this.xo = old.x;
        this.yo = old.y;
        this.zo = old.z;
        setParticleSpeed(velocity.x, velocity.y, velocity.z);
    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTick) {
        float age = this.age + partialTick;
        this.alpha = age <= fadeFrom ? startAlpha
            : startAlpha * Math.max(0.0f, 1.0f - (age - fadeFrom) / (lifetime - fadeFrom));
        super.render(consumer, camera, partialTick);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    /** Full block light, as a swirl has at the end of its path; sky light of where it is now. */
    @Override
    protected int getLightColor(float partialTick) {
        return super.getLightColor(partialTick) & 0xFF0000 | 0xF0;
    }
}
