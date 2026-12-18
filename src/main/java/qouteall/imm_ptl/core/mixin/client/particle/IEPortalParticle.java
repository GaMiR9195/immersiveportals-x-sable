package qouteall.imm_ptl.core.mixin.client.particle;

import net.minecraft.client.particle.PortalParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/** The point a portal particle's path is drawn around (its position is that point plus an offset shrinking with age). */
@Mixin(PortalParticle.class)
public interface IEPortalParticle {
    @Accessor("xStart")
    double ip_getXStart();

    @Accessor("yStart")
    double ip_getYStart();

    @Accessor("zStart")
    double ip_getZStart();

    @Mutable
    @Accessor("xStart")
    void ip_setXStart(double value);

    @Mutable
    @Accessor("yStart")
    void ip_setYStart(double value);

    @Mutable
    @Accessor("zStart")
    void ip_setZStart(double value);
}
