package qouteall.imm_ptl.core.mixin.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Particle.class)
public interface IEParticle {
    @Accessor("level")
    ClientLevel portal_getWorld();

    @Mutable
    @Accessor("level")
    void ip_setWorld(ClientLevel level);

    @Accessor("xo")
    double ip_getXo();

    @Accessor("alpha")
    float ip_getAlpha();

    @Accessor("alpha")
    void ip_setAlpha(float value);

    @Accessor("rCol")
    float ip_getRed();

    @Accessor("gCol")
    float ip_getGreen();

    @Accessor("bCol")
    float ip_getBlue();

    @Accessor("yo")
    double ip_getYo();

    @Accessor("zo")
    double ip_getZo();

    @Accessor("age")
    int ip_getAge();

    @Accessor("x")
    void ip_setX(double value);

    @Accessor("y")
    void ip_setY(double value);

    @Accessor("z")
    void ip_setZ(double value);

    @Accessor("xo")
    void ip_setXo(double value);

    @Accessor("yo")
    void ip_setYo(double value);

    @Accessor("zo")
    void ip_setZo(double value);

    @Accessor("xd")
    double ip_getXd();

    @Accessor("yd")
    double ip_getYd();

    @Accessor("zd")
    double ip_getZd();
}
