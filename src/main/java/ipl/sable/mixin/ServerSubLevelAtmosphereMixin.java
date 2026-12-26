package ipl.sable.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import ipl.sable.transit.IplAtmosphereGradient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/**
 * Advances the per-sub-level atmosphere and gravity filter once per physics substep and applies
 * differential rigid-body gravity tilt and universal drag compensation.
 */
@Pseudo
@Mixin(value = ServerSubLevel.class, remap = false)
public abstract class ServerSubLevelAtmosphereMixin {

    @WrapMethod(method = "prePhysicsTick")
    private void ipl$scopeAtmosphereGradient(
        SubLevelPhysicsSystem physicsSystem,
        RigidBodyHandle handle,
        double timeStep,
        Operation<Void> original
    ) {
        IplAtmosphereGradient.enterSubLevel((ServerSubLevel) (Object) this, timeStep);
        try {
            original.call(physicsSystem, handle, timeStep);
            IplAtmosphereGradient.applyRigidBodyCompensation(physicsSystem, timeStep);
        } finally {
            IplAtmosphereGradient.exitSubLevel();
        }
    }
}
