package qouteall.imm_ptl.core.render;

import ipl.sable.mixin.ClipContextAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import qouteall.imm_ptl.core.IPGlobal;
import qouteall.imm_ptl.core.portal.Portal;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Camera collision through portals, for every camera: vanilla's and those of camera mods.
 *
 * <p>While a camera is set up ({@code Camera.setup}), block clips in the camera entity's level
 * that pass portal openings continue beyond them, through as many openings as the ray reaches
 * ({@link PortalCameraPath}): blocks stop the ray only on the stretch where it really is, and the
 * result is returned where it is seen through the portals (along the ray, in this level's space).
 * A ray starting beyond an opening next to the eyes (the corner rays of a camera whose eyes touch
 * a portal) is traced from there. However a camera places itself (distance, shoulder offsets,
 * animated zoom), it lands where it would be behind the portals, and
 * {@link CrossPortalViewRendering} renders the view from there. Render thread only; other
 * threads always clip normally.
 */
public final class PortalCameraClip {
    /**
     * Blocks this close to an opening do not stop a ray: the wall the opening is placed on, which
     * rays through the opening graze around its plane, on either side.
     */
    static final double OPENING_TOLERANCE = 0.2;
    
    private static volatile boolean active;
    @Nullable private static Thread owner;
    @Nullable private static Level level;
    @Nullable private static Entity entity;
    private static Vec3 eyes = Vec3.ZERO;
    /** A clip of this class is being traced: its own sub-clips are plain. */
    private static boolean tracing;
    /** The first portal the last ray continued through during the current or last setup. */
    @Nullable private static Portal lastPortal;
    
    private PortalCameraClip() {}
    
    /** Runs a camera setup with portal-aware block clips. */
    public static void setup(BlockGetter area, @Nullable Entity focused, float partialTick, Runnable setup) {
        if (active || !IPGlobal.enableCrossPortalView || !(area instanceof Level areaLevel)
            || focused == null || focused.level() != areaLevel) {
            setup.run();
            return;
        }
        owner = Thread.currentThread();
        level = areaLevel;
        entity = focused;
        eyes = focused.getEyePosition(partialTick);
        lastPortal = null;
        active = true;
        try {
            setup.run();
        }
        finally {
            active = false;
            owner = null;
            level = null;
            entity = null;
        }
    }
    
    /** Whether {@code viewer}'s camera passes {@code portal}. */
    public static Predicate<Portal> passableFor(Entity viewer) {
        return portal -> portal.canTeleportEntity(viewer);
    }
    
    /** The result of {@code context} seen through the portals it passes, or null to clip normally. */
    @Nullable
    public static BlockHitResult clip(BlockGetter getter, ClipContext context) {
        if (!active || tracing || getter != level || Thread.currentThread() != owner) {
            return null;
        }
        Predicate<Portal> passable = passableFor(entity);
        Vec3 start = context.getFrom();
        Vec3 end = context.getTo();
        
        List<Portal> passed = new ArrayList<>(2);
        Level world = level;
        Vec3 from = start;
        Vec3 to = end;
        double skip = 0;
        PortalCameraPath.Opening entry = PortalCameraPath.nextOpening(level, eyes, start, passable);
        if (entry != null) {
            Portal portal = entry.portal();
            lastPortal = portal;
            passed.add(portal);
            world = portal.getDestinationWorld();
            from = portal.transformPoint(start);
            to = portal.transformPoint(end);
            skip = Math.max(0, OPENING_TOLERANCE - portal.transformPoint(entry.point()).distanceTo(from));
        }
        
        PortalCameraPath.Opening next = PortalCameraPath.nextOpening(world, from, to, passable);
        if (next == null && passed.isEmpty()) {
            return null;
        }
        tracing = true;
        try {
            while (true) {
                Vec3 segmentEnd = next != null ? next.point() : to;
                BlockHitResult blocks = clipSegment(world, context, from, segmentEnd, skip, next != null ? OPENING_TOLERANCE : 0);
                if (blocks != null) {
                    return passed.isEmpty() ? blocks : seenFromStart(blocks, new PortalCameraPath(passed));
                }
                if (next == null || passed.size() >= PortalCameraPath.MAX_PORTALS) {
                    return BlockHitResult.miss(end, faceOf(start, end), BlockPos.containing(end));
                }
                Portal portal = next.portal();
                if (passed.isEmpty()) {
                    lastPortal = portal;
                }
                passed.add(portal);
                world = portal.getDestinationWorld();
                from = portal.transformPoint(next.point());
                to = portal.transformPoint(to);
                skip = OPENING_TOLERANCE;
                next = PortalCameraPath.nextOpening(world, from, to, passable);
            }
        }
        finally {
            tracing = false;
        }
    }
    
    /**
     * The portals behind {@code cameraPos} when it lies behind the portal the last camera setup
     * looked through and over its opening (the camera went through it although the straight line
     * from the eyes does not, e.g. with a shoulder offset); empty otherwise.
     */
    public static PortalCameraPath pathBehind(Vec3 cameraPos, Predicate<Portal> passable) {
        Portal portal = lastPortal;
        if (portal == null || portal.isRemoved() || portal.isInFrontOfPortal(cameraPos)) {
            return PortalCameraPath.NONE;
        }
        double overOpening = portal.getDistanceToNearestPointInPortal(cameraPos) - portal.getDistanceToPlane(cameraPos);
        if (overOpening >= 1.0e-3) {
            return PortalCameraPath.NONE;
        }
        var opening = new PortalCameraPath.Opening(portal, portal.getPointProjectedToPlane(cameraPos));
        return PortalCameraPath.through(opening, cameraPos, passable);
    }
    
    /**
     * The first block hit between {@code from} and {@code to}, ignoring blocks closer than
     * {@code skipStart} to its start or {@code skipEnd} to its end; null if none.
     */
    @Nullable
    private static BlockHitResult clipSegment(
        Level world, ClipContext context, Vec3 from, Vec3 to, double skipStart, double skipEnd
    ) {
        Vec3 ray = to.subtract(from);
        double length = ray.length();
        if (length <= skipStart + skipEnd) {
            return null;
        }
        Vec3 clipFrom = from.add(ray.scale(skipStart / length));
        BlockHitResult hit = world.clip(withRay(context, clipFrom, to));
        if (hit.getType() == HitResult.Type.MISS || hit.getLocation().distanceTo(from) > length - skipEnd) {
            return null;
        }
        return hit;
    }
    
    private static BlockHitResult seenFromStart(BlockHitResult hit, PortalCameraPath path) {
        Vec3 location = path.inverseTransform(hit.getLocation());
        Vec3 normal = path.inverseTransformDirection(Vec3.atLowerCornerOf(hit.getDirection().getNormal()));
        Direction face = Direction.getNearest(normal.x, normal.y, normal.z);
        return new BlockHitResult(location, face, BlockPos.containing(location), hit.isInside());
    }
    
    private static ClipContext withRay(ClipContext context, Vec3 from, Vec3 to) {
        ClipContextAccessor modes = (ClipContextAccessor) context;
        return new ClipContext(from, to, modes.ipl$getBlock(), modes.ipl$getFluid(), modes.ipl$getCollisionContext());
    }
    
    private static Direction faceOf(Vec3 from, Vec3 to) {
        Vec3 back = from.subtract(to);
        return Direction.getNearest(back.x, back.y, back.z);
    }
}
