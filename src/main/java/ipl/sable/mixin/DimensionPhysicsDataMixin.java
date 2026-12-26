package ipl.sable.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import ipl.sable.transit.IplAtmosphereGradient;
import net.minecraft.world.level.Level;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/**
 * Routes air-pressure and gravity queries through {@link IplAtmosphereGradient} during and after
 * portal crossings.
 */
@Pseudo
@Mixin(value = DimensionPhysicsData.class, remap = false)
public abstract class DimensionPhysicsDataMixin {

    @WrapMethod(method = "getAirPressure")
    private static double ipl$blendAirPressure(Level level, Vector3dc pos, Operation<Double> original) {
        double raw = original.call(level, pos);
        return IplAtmosphereGradient.resolveAndBlendAirPressure(level, pos, raw);
    }

    @WrapMethod(method = "getGravity(Lnet/minecraft/world/level/Level;Lorg/joml/Vector3dc;Lorg/joml/Vector3d;)Lorg/joml/Vector3d;")
    private static Vector3d ipl$blendGravity(Level level, Vector3dc pos, Vector3d dest, Operation<Vector3d> original) {
        Vector3d raw = original.call(level, pos, dest);
        return IplAtmosphereGradient.resolveAndBlendGravity(level, pos, raw);
    }
}
