package ipl.sable.client;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import ipl.sable.SableBridge;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Paths of particles spawned on a sub-level. Sable moves a new particle out of the plot into the
 * world, but a portal particle keeps the plot point its path is drawn around, so its next tick
 * put it back into the plot, far away. The point and the path's rise are taken into the world with it.
 */
public final class IplPortalParticlePaths {

    private IplPortalParticlePaths() {}

    /** {@code point} and {@code direction} in the world when the point lies in a plot; null otherwise. */
    public static Vec3 @Nullable [] plotToWorld(Vec3 point, Vec3 direction) {
        return SableBridge.PRESENT ? Impl.plotToWorld(point, direction) : null;
    }

    private static final class Impl {
        static Vec3 @Nullable [] plotToWorld(Vec3 point, Vec3 direction) {
            ClientSubLevel sub = Sable.HELPER.getContainingClient(point);
            if (sub == null) return null;
            return new Vec3[]{sub.logicalPose().transformPosition(point), sub.logicalPose().transformNormal(direction)};
        }
    }
}
