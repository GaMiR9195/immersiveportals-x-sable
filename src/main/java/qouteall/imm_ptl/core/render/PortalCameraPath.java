package qouteall.imm_ptl.core.render;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import qouteall.imm_ptl.core.ClientWorldLoader;
import qouteall.imm_ptl.core.portal.Portal;
import qouteall.imm_ptl.core.portal.PortalUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * The portals a straight camera line passes, in order: the line goes on beyond every opening it
 * reaches, also into further portals right behind an exit (portals facing each other, a portal
 * seen through another). Points are carried along the line, so a point beyond the openings keeps
 * its distance along it.
 */
public record PortalCameraPath(List<Portal> portals) {
    public static final PortalCameraPath NONE = new PortalCameraPath(List.of());
    
    /** Longest chain of openings a camera line follows. */
    public static final int MAX_PORTALS = 8;
    
    /** A segment starting on an opening does not reach that opening again. */
    private static final double START_EPSILON = 1.0e-4;
    
    /** An opening of {@code portal} reached at {@code point}. */
    public record Opening(Portal portal, Vec3 point) {}
    
    /** The portals the line from {@code from} to {@code to} in {@code level} passes. */
    public static PortalCameraPath trace(Level level, Vec3 from, Vec3 to, Predicate<Portal> passable) {
        Opening first = nextOpening(level, from, to, passable);
        return first == null ? NONE : through(first, to, passable);
    }
    
    /** The portals a line passes that enters {@code first} and ends at {@code to} (in the space before it). */
    public static PortalCameraPath through(Opening first, Vec3 to, Predicate<Portal> passable) {
        List<Portal> portals = new ArrayList<>(2);
        Opening next = first;
        while (next != null && portals.size() < MAX_PORTALS) {
            Portal portal = next.portal();
            portals.add(portal);
            to = portal.transformPoint(to);
            next = nextOpening(portal.getDestinationWorld(), portal.transformPoint(next.point()), to, passable);
        }
        return new PortalCameraPath(List.copyOf(portals));
    }
    
    /** The first opening the segment reaches, not counting one it starts on. */
    @Nullable
    public static Opening nextOpening(Level world, Vec3 from, Vec3 to, Predicate<Portal> passable) {
        Vec3 ray = to.subtract(from);
        double length = ray.length();
        if (length <= START_EPSILON) {
            return null;
        }
        Vec3 start = from.add(ray.scale(START_EPSILON / length));
        return PortalUtils.raytracePortals(world, start, to, true, passable)
            .map(hit -> new Opening(hit.getFirst(), hit.getSecond().hitPos()))
            .orElse(null);
    }
    
    public boolean isEmpty() {
        return portals.isEmpty();
    }
    
    public Portal first() {
        return portals.getFirst();
    }
    
    /** The level the line ends in. */
    public ClientLevel endWorld() {
        return ClientWorldLoader.getWorld(portals.getLast().getDestDim());
    }
    
    /** {@code pos} carried through every portal of the path. */
    public Vec3 transform(Vec3 pos) {
        for (Portal portal : portals) {
            pos = portal.transformPoint(pos);
        }
        return pos;
    }
    
    /** {@code pos} beyond the path carried back to where the line starts. */
    public Vec3 inverseTransform(Vec3 pos) {
        for (int i = portals.size() - 1; i >= 0; i--) {
            pos = portals.get(i).inverseTransformPoint(pos);
        }
        return pos;
    }
    
    /** A direction beyond the path turned back to where the line starts. */
    public Vec3 inverseTransformDirection(Vec3 dir) {
        for (int i = portals.size() - 1; i >= 0; i--) {
            dir = portals.get(i).inverseTransformLocalVecNonScale(dir);
        }
        return dir;
    }
    
    /** The camera transformation of a view rendered beyond the whole path, as nested portal views compose it. */
    @Nullable
    public Matrix4f cameraTransformation() {
        Matrix4f combined = null;
        for (Portal portal : portals) {
            Matrix4f matrix = portal.getAdditionalCameraTransformation();
            if (matrix != null) {
                combined = combined == null ? new Matrix4f(matrix) : combined.mul(matrix);
            }
        }
        return combined;
    }
}
