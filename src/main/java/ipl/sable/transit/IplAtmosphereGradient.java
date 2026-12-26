package ipl.sable.transit;

import dev.ryanhcode.sable.api.physics.PhysicsPipeline;
import dev.ryanhcode.sable.api.sublevel.KinematicContraption;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.BoundingBox3dc;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import qouteall.imm_ptl.core.portal.Portal;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;

/**
 * Mandatory C1-continuous atmosphere, gravity-vector, and drag transition across portals.
 *
 * <p>Combines a finite-aperture spatial portal field (so rotating sail blades and balloons retain
 * smooth cross-opening and vertical hydrostatic gradients) with a chart-covariant critically
 * damped temporal filter at the body centre that never resets across flips, portal chains,
 * same-dimension tilted portals, or mid-crossing reversals.
 */
public final class IplAtmosphereGradient {

    private static final double SMOOTH_TIME = 0.85;
    private static final double MAX_PRESSURE_RATE = 1.15;
    private static final double MAX_GRAVITY_RATE = 14.0;
    private static final double MAX_DRAG_RATE = 1.50;

    private static final double PRESSURE_EPSILON = 2.0e-4;
    private static final double PRESSURE_VEL_EPSILON = 1.0e-3;
    private static final double GRAVITY_EPSILON_SQ = 1.0e-6;
    private static final double GRAVITY_VEL_EPSILON_SQ = 4.0e-6;
    private static final double DRAG_EPSILON = 2.0e-4;
    private static final double DRAG_VEL_EPSILON = 1.0e-3;

    private static final double MIN_SPATIAL_HALF_BAND = 1.75;
    private static final double APERTURE_INNER_MARGIN = 0.5;
    private static final double EXTERNAL_QUERY_MARGIN = 20.0;

    private static final Vector3dc ZERO_VEC = new Vector3d();

    private static final class State {
        final Vector3d centerPos = new Vector3d();
        double targetCenterPressure;
        final Vector3d targetCenterGravity = new Vector3d();
        double targetDrag;

        double smoothedPressure;
        double pressureVel;
        final Vector3d smoothedGravity = new Vector3d();
        final Vector3d gravityVel = new Vector3d();
        double smoothedDrag;
        double dragVel;

        void seedFromRaw(ServerLevel level, Vector3dc pos) {
            centerPos.set(pos);
            double p = rawAirPressure(level, pos);
            smoothedPressure = p;
            targetCenterPressure = p;
            pressureVel = 0.0;

            rawGravity(level, pos, smoothedGravity);
            targetCenterGravity.set(smoothedGravity);
            gravityVel.zero();

            double d = rawUniversalDrag(level);
            smoothedDrag = d;
            targetDrag = d;
            dragVel = 0.0;
        }
    }

    private static final Map<UUID, State> STATES = new HashMap<>();

    @Nullable private static ServerSubLevel activeSubLevel;
    @Nullable private static State activeState;
    private static boolean samplingRaw;

    private static final Vector3d TMP_G = new Vector3d();
    private static final Vector3d TMP_SCENE_G = new Vector3d();
    private static final Vector3d TMP_LIN_VEL = new Vector3d();
    private static final Vector3d TMP_ANG_VEL = new Vector3d();
    private static final Vector3d TMP_DELTA_LIN = new Vector3d();
    private static final Vector3d TMP_DELTA_ANG = new Vector3d();

    private IplAtmosphereGradient() {}

    public static void clearAll() {
        STATES.clear();
        activeSubLevel = null;
        activeState = null;
        samplingRaw = false;
    }

    public static void retainLive(Predicate<UUID> alive) {
        if (!STATES.isEmpty()) {
            STATES.keySet().removeIf(id -> !alive.test(id));
        }
    }

    /**
     * Transforms the live C1 atmosphere and gravity state across a completed portal flip without
     * resetting values or velocities.
     */
    public static void onBodyFlipped(
        UUID subLevelId,
        ServerLevel from,
        ServerLevel to,
        IplStraddlePoseMap.StraddleMapping mapping,
        Vector3dc preFlipCenter
    ) {
        State state = STATES.get(subLevelId);
        if (state == null) {
            state = new State();
            state.seedFromRaw(from, preFlipCenter);
            STATES.put(subLevelId, state);
        }
        mapping.mapPoint(preFlipCenter, state.centerPos);
        mapping.mapVec(state.smoothedGravity, state.smoothedGravity);
        mapping.mapVec(state.gravityVel, state.gravityVel);
        mapping.mapVec(state.targetCenterGravity, state.targetCenterGravity);
    }

    public static void enterSubLevel(ServerSubLevel sub, double dt) {
        UUID id = sub.getUniqueId();
        boolean straddling = !IplAtlasStraddleSession.isIdle() && IplAtlasStraddleSession.hasSession(id);
        State state = STATES.get(id);
        if (!straddling && state == null) {
            activeSubLevel = null;
            activeState = null;
            return;
        }

        ServerLevel level = sub.getLevel();
        Vector3dc center = sub.logicalPose().position();
        if (state == null) {
            state = new State();
            state.seedFromRaw(level, center);
            STATES.put(id, state);
        }

        state.centerPos.set(center);
        double halfBand = spatialHalfBand(sub);
        state.targetCenterPressure = evaluateSpatialPressure(sub, center, halfBand);
        evaluateSpatialGravity(sub, center, halfBand, state.targetCenterGravity);
        state.targetDrag = evaluateSpatialDrag(sub, center, halfBand);

        double stepDt = dt > 0.0 && dt <= 0.25 ? dt : 0.05;
        double[] velBox = new double[1];

        velBox[0] = state.pressureVel;
        state.smoothedPressure = Math.max(0.0,
            smoothDampScalar(state.smoothedPressure, state.targetCenterPressure, velBox, MAX_PRESSURE_RATE, stepDt));
        state.pressureVel = velBox[0];

        smoothDampVec(state.smoothedGravity, state.targetCenterGravity, state.gravityVel, MAX_GRAVITY_RATE, stepDt);

        velBox[0] = state.dragVel;
        state.smoothedDrag = Math.max(0.0,
            smoothDampScalar(state.smoothedDrag, state.targetDrag, velBox, MAX_DRAG_RATE, stepDt));
        state.dragVel = velBox[0];

        if (!straddling && isSettled(state)) {
            STATES.remove(id);
            activeSubLevel = null;
            activeState = null;
            return;
        }

        activeSubLevel = sub;
        activeState = state;
    }

    /**
     * Applies the differential rigid-body gravity vector (magnitude and portal-rotated tilt) and
     * universal drag relative to the level's static Rapier scene parameters for the current substep.
     */
    public static void applyRigidBodyCompensation(SubLevelPhysicsSystem physicsSystem, double dt) {
        ServerSubLevel sub = activeSubLevel;
        State state = activeState;
        if (sub == null || state == null || sub.isRemoved() || dt <= 0.0 || dt > 0.25) return;

        PhysicsPipeline pipeline = physicsSystem.getPipeline();
        if (pipeline == null) return;

        ServerLevel level = sub.getLevel();
        rawGravity(level, state.centerPos, TMP_SCENE_G);
        double dGx = state.smoothedGravity.x - TMP_SCENE_G.x;
        double dGy = state.smoothedGravity.y - TMP_SCENE_G.y;
        double dGz = state.smoothedGravity.z - TMP_SCENE_G.z;
        double dG2 = dGx * dGx + dGy * dGy + dGz * dGz;

        double sceneDrag = rawUniversalDrag(level);
        double dDrag = state.smoothedDrag - sceneDrag;

        if (dG2 <= 1.0e-8 && Math.abs(dDrag) <= 1.0e-5) return;

        TMP_DELTA_LIN.set(dGx * dt, dGy * dt, dGz * dt);
        TMP_DELTA_ANG.zero();

        if (Math.abs(dDrag) > 1.0e-5) {
            double factor = Math.exp(-dt * dDrag) - 1.0;
            pipeline.getLinearVelocity(sub, TMP_LIN_VEL);
            pipeline.getAngularVelocity(sub, TMP_ANG_VEL);
            TMP_DELTA_LIN.fma(factor, TMP_LIN_VEL);
            TMP_DELTA_ANG.fma(factor, TMP_ANG_VEL);
        }

        if (TMP_DELTA_LIN.lengthSquared() > 1.0e-12 || TMP_DELTA_ANG.lengthSquared() > 1.0e-12) {
            pipeline.addLinearAndAngularVelocity(sub, TMP_DELTA_LIN, TMP_DELTA_ANG);
        }
    }

    public static void exitSubLevel() {
        activeSubLevel = null;
        activeState = null;
    }

    public static double resolveAndBlendAirPressure(Level level, Vector3dc queriedPos, double localPressure) {
        if (samplingRaw || STATES.isEmpty() || level.isClientSide()) return localPressure;
        ServerSubLevel sub = activeSubLevel;
        State state = activeState;
        if (sub == null || state == null || level != sub.getLevel()) {
            sub = findExternalSubLevel(level, queriedPos);
            if (sub == null) return localPressure;
            state = STATES.get(sub.getUniqueId());
            if (state == null) return localPressure;
        }
        Vector3dc effectivePos = queriedPos == JOMLConversion.ZERO ? state.centerPos : queriedPos;
        if (effectivePos.distanceSquared(state.centerPos) <= 1.0e-8) {
            return Math.max(0.0, state.smoothedPressure);
        }
        double spatialAtPoint = evaluateSpatialPressure(sub, effectivePos, spatialHalfBand(sub));
        return Math.max(0.0, state.smoothedPressure + (spatialAtPoint - state.targetCenterPressure));
    }

    public static Vector3d resolveAndBlendGravity(Level level, Vector3dc queriedPos, Vector3d localGravity) {
        if (samplingRaw || STATES.isEmpty() || level.isClientSide()) return localGravity;
        ServerSubLevel sub = activeSubLevel;
        State state = activeState;
        if (sub == null || state == null || level != sub.getLevel()) {
            sub = findExternalSubLevel(level, queriedPos);
            if (sub == null) return localGravity;
            state = STATES.get(sub.getUniqueId());
            if (state == null) return localGravity;
        }
        Vector3dc effectivePos = queriedPos == JOMLConversion.ZERO ? state.centerPos : queriedPos;
        if (effectivePos.distanceSquared(state.centerPos) <= 1.0e-8) {
            return localGravity.set(state.smoothedGravity);
        }
        evaluateSpatialGravity(sub, effectivePos, spatialHalfBand(sub), TMP_G);
        return localGravity.set(
            state.smoothedGravity.x + (TMP_G.x - state.targetCenterGravity.x),
            state.smoothedGravity.y + (TMP_G.y - state.targetCenterGravity.y),
            state.smoothedGravity.z + (TMP_G.z - state.targetCenterGravity.z)
        );
    }

    @Nullable
    private static ServerSubLevel findExternalSubLevel(Level level, Vector3dc worldPos) {
        if (!(level instanceof ServerLevel serverLevel)) return null;
        ServerSubLevelContainer container = SubLevelContainer.getContainer(serverLevel);
        if (container == null) return null;
        ServerSubLevel best = null;
        double bestDistSq = Double.POSITIVE_INFINITY;
        for (Map.Entry<UUID, State> entry : STATES.entrySet()) {
            if (!(container.getSubLevel(entry.getKey()) instanceof ServerSubLevel candidate) || candidate.isRemoved()) {
                continue;
            }
            BoundingBox3dc box = candidate.boundingBox();
            if (box != null) {
                if (worldPos.x() < box.minX() - EXTERNAL_QUERY_MARGIN || worldPos.x() > box.maxX() + EXTERNAL_QUERY_MARGIN
                    || worldPos.y() < box.minY() - EXTERNAL_QUERY_MARGIN || worldPos.y() > box.maxY() + EXTERNAL_QUERY_MARGIN
                    || worldPos.z() < box.minZ() - EXTERNAL_QUERY_MARGIN || worldPos.z() > box.maxZ() + EXTERNAL_QUERY_MARGIN) {
                    continue;
                }
            }
            double dSq = candidate.logicalPose().position().distanceSquared(worldPos);
            if (dSq < bestDistSq) {
                bestDistSq = dSq;
                best = candidate;
            }
        }
        return best;
    }

    private static double evaluateSpatialPressure(ServerSubLevel sub, Vector3dc worldPos, double halfBand) {
        ServerLevel localLevel = sub.getLevel();
        double baseP = rawAirPressure(localLevel, worldPos);
        UUID id = sub.getUniqueId();
        if (IplAtlasStraddleSession.isIdle() || !IplAtlasStraddleSession.hasSession(id)) {
            return baseP;
        }
        double weightedDelta = 0.0;
        double weightSum = 0.0;
        Vector3d mapped = new Vector3d();
        for (StraddleKey key : IplAtlasStraddleSession.sessionKeysFor(id)) {
            if (!key.via().isEmpty()) continue;
            Portal portal = IplAtlasStraddleSession.sessionPortal(key);
            ServerLevel destLevel = IplAtlasStraddleSession.sessionDest(key);
            IplStraddlePoseMap.StraddleMapping mapping = IplAtlasStraddleSession.sessionMapping(key);
            if (portal == null || destLevel == null || mapping == null) continue;
            double w = portalSpatialWeight(portal, worldPos, halfBand);
            if (w <= 1.0e-6) continue;
            mapping.mapPoint(worldPos, mapped);
            double destP = rawAirPressure(destLevel, mapped);
            weightedDelta += w * (destP - baseP);
            weightSum += w;
        }
        if (weightSum > 1.0) {
            weightedDelta /= weightSum;
        }
        return Math.max(0.0, baseP + weightedDelta);
    }

    private static void evaluateSpatialGravity(ServerSubLevel sub, Vector3dc worldPos, double halfBand, Vector3d out) {
        ServerLevel localLevel = sub.getLevel();
        rawGravity(localLevel, worldPos, out);
        UUID id = sub.getUniqueId();
        if (IplAtlasStraddleSession.isIdle() || !IplAtlasStraddleSession.hasSession(id)) {
            return;
        }
        double baseX = out.x, baseY = out.y, baseZ = out.z;
        double dx = 0.0, dy = 0.0, dz = 0.0;
        double weightSum = 0.0;
        Vector3d mapped = new Vector3d();
        Vector3d destG = new Vector3d();
        for (StraddleKey key : IplAtlasStraddleSession.sessionKeysFor(id)) {
            if (!key.via().isEmpty()) continue;
            Portal portal = IplAtlasStraddleSession.sessionPortal(key);
            ServerLevel destLevel = IplAtlasStraddleSession.sessionDest(key);
            IplStraddlePoseMap.StraddleMapping mapping = IplAtlasStraddleSession.sessionMapping(key);
            if (portal == null || destLevel == null || mapping == null) continue;
            double w = portalSpatialWeight(portal, worldPos, halfBand);
            if (w <= 1.0e-6) continue;
            mapping.mapPoint(worldPos, mapped);
            rawGravity(destLevel, mapped, destG);
            mapping.unmapVec(destG, destG);
            dx += w * (destG.x - baseX);
            dy += w * (destG.y - baseY);
            dz += w * (destG.z - baseZ);
            weightSum += w;
        }
        if (weightSum > 1.0) {
            double inv = 1.0 / weightSum;
            dx *= inv;
            dy *= inv;
            dz *= inv;
        }
        out.set(baseX + dx, baseY + dy, baseZ + dz);
    }

    private static double evaluateSpatialDrag(ServerSubLevel sub, Vector3dc worldPos, double halfBand) {
        ServerLevel localLevel = sub.getLevel();
        double baseDrag = rawUniversalDrag(localLevel);
        UUID id = sub.getUniqueId();
        if (IplAtlasStraddleSession.isIdle() || !IplAtlasStraddleSession.hasSession(id)) {
            return baseDrag;
        }
        double weightedDelta = 0.0;
        double weightSum = 0.0;
        for (StraddleKey key : IplAtlasStraddleSession.sessionKeysFor(id)) {
            if (!key.via().isEmpty()) continue;
            Portal portal = IplAtlasStraddleSession.sessionPortal(key);
            ServerLevel destLevel = IplAtlasStraddleSession.sessionDest(key);
            if (portal == null || destLevel == null) continue;
            double w = portalSpatialWeight(portal, worldPos, halfBand);
            if (w <= 1.0e-6) continue;
            weightedDelta += w * (rawUniversalDrag(destLevel) - baseDrag);
            weightSum += w;
        }
        if (weightSum > 1.0) {
            weightedDelta /= weightSum;
        }
        return Math.max(0.0, baseDrag + weightedDelta);
    }

    private static double portalSpatialWeight(Portal portal, Vector3dc worldPos, double halfBand) {
        Vec3 origin = portal.getOriginPos();
        Vec3 normal = portal.getNormal();
        double rx = worldPos.x() - origin.x;
        double ry = worldPos.y() - origin.y;
        double rz = worldPos.z() - origin.z;

        // Portal normal points toward the entry side; positive depth is toward the destination side.
        double depth = -(rx * normal.x + ry * normal.y + rz * normal.z);
        if (depth <= -halfBand) return 0.0;
        double wNormal = smoothstep((depth + halfBand) / (2.0 * halfBand));

        Vec3 axisW = portal.getAxisW();
        Vec3 axisH = portal.getAxisH();
        double u = Math.abs(rx * axisW.x + ry * axisW.y + rz * axisW.z);
        double v = Math.abs(rx * axisH.x + ry * axisH.y + rz * axisH.z);
        double excessU = Math.max(0.0, u - (0.5 * portal.getWidth() + APERTURE_INNER_MARGIN));
        double excessV = Math.max(0.0, v - (0.5 * portal.getHeight() + APERTURE_INNER_MARGIN));
        if (excessU == 0.0 && excessV == 0.0) {
            return wNormal;
        }
        double lateralDist = Math.hypot(excessU, excessV);
        if (lateralDist >= halfBand) return 0.0;
        double wAperture = 1.0 - smoothstep(lateralDist / halfBand);
        return wNormal * wAperture;
    }

    private static double spatialHalfBand(ServerSubLevel sub) {
        BoundingBox3ic hull = sub.getPlot().getBoundingBox();
        double minX = Double.POSITIVE_INFINITY, minY = Double.POSITIVE_INFINITY, minZ = Double.POSITIVE_INFINITY;
        double maxX = Double.NEGATIVE_INFINITY, maxY = Double.NEGATIVE_INFINITY, maxZ = Double.NEGATIVE_INFINITY;
        if (hull != null) {
            minX = hull.minX();
            minY = hull.minY();
            minZ = hull.minZ();
            maxX = hull.maxX() + 1.0;
            maxY = hull.maxY() + 1.0;
            maxZ = hull.maxZ() + 1.0;
        }
        for (KinematicContraption kc : sub.getPlot().getContraptions()) {
            if (!(kc instanceof Entity entity)) continue;
            double[] reach = IplContraptions.reach(entity);
            if (reach == null) continue;
            minX = Math.min(minX, reach[0]);
            minY = Math.min(minY, reach[1]);
            minZ = Math.min(minZ, reach[2]);
            maxX = Math.max(maxX, reach[3]);
            maxY = Math.max(maxY, reach[4]);
            maxZ = Math.max(maxZ, reach[5]);
        }
        if (minX > maxX) return MIN_SPATIAL_HALF_BAND;
        double maxAxis = Math.max(maxX - minX, Math.max(maxY - minY, maxZ - minZ));
        return Math.max(MIN_SPATIAL_HALF_BAND, 0.45 * maxAxis);
    }

    private static double smoothstep(double t) {
        double c = Math.clamp(t, 0.0, 1.0);
        return c * c * (3.0 - 2.0 * c);
    }

    private static boolean isSettled(State s) {
        if (Math.abs(s.smoothedPressure - s.targetCenterPressure) >= PRESSURE_EPSILON) return false;
        if (Math.abs(s.pressureVel) >= PRESSURE_VEL_EPSILON) return false;
        if (s.smoothedGravity.distanceSquared(s.targetCenterGravity) >= GRAVITY_EPSILON_SQ) return false;
        if (s.gravityVel.lengthSquared() >= GRAVITY_VEL_EPSILON_SQ) return false;
        return Math.abs(s.smoothedDrag - s.targetDrag) < DRAG_EPSILON
            && Math.abs(s.dragVel) < DRAG_VEL_EPSILON;
    }

    private static double smoothDampScalar(double current, double target, double[] velocity, double maxSpeed, double dt) {
        double omega = 2.0 / SMOOTH_TIME;
        double x = omega * dt;
        double exp = 1.0 / (1.0 + x + 0.48 * x * x + 0.235 * x * x * x);
        double change = current - target;
        double originalTo = target;

        double maxChange = maxSpeed * SMOOTH_TIME;
        if (Math.abs(change) > maxChange) {
            change = Math.copySign(maxChange, change);
        }
        target = current - change;

        double temp = (velocity[0] + omega * change) * dt;
        velocity[0] = (velocity[0] - omega * temp) * exp;
        double output = target + (change + temp) * exp;

        if ((originalTo - current > 0.0) == (output > originalTo)) {
            output = originalTo;
            velocity[0] = (output - originalTo) / dt;
        }
        return output;
    }

    private static void smoothDampVec(Vector3d current, Vector3dc target, Vector3d velocity, double maxSpeed, double dt) {
        double omega = 2.0 / SMOOTH_TIME;
        double x = omega * dt;
        double exp = 1.0 / (1.0 + x + 0.48 * x * x + 0.235 * x * x * x);

        double cx = current.x - target.x();
        double cy = current.y - target.y();
        double cz = current.z - target.z();
        double maxChange = maxSpeed * SMOOTH_TIME;
        double lenSq = cx * cx + cy * cy + cz * cz;
        if (lenSq > maxChange * maxChange) {
            double scale = maxChange / Math.sqrt(lenSq);
            cx *= scale;
            cy *= scale;
            cz *= scale;
        }

        double tx = current.x - cx;
        double ty = current.y - cy;
        double tz = current.z - cz;

        double tempX = (velocity.x + omega * cx) * dt;
        double tempY = (velocity.y + omega * cy) * dt;
        double tempZ = (velocity.z + omega * cz) * dt;

        velocity.set(
            (velocity.x - omega * tempX) * exp,
            (velocity.y - omega * tempY) * exp,
            (velocity.z - omega * tempZ) * exp
        );
        double outX = tx + (cx + tempX) * exp;
        double outY = ty + (cy + tempY) * exp;
        double outZ = tz + (cz + tempZ) * exp;

        double origDx = target.x() - current.x;
        double origDy = target.y() - current.y;
        double origDz = target.z() - current.z;
        double overshootDot = (outX - target.x()) * origDx + (outY - target.y()) * origDy + (outZ - target.z()) * origDz;
        if (overshootDot > 0.0) {
            outX = target.x();
            outY = target.y();
            outZ = target.z();
            velocity.zero();
        }
        current.set(outX, outY, outZ);
    }

    private static double rawAirPressure(ServerLevel level, Vector3dc pos) {
        boolean prev = samplingRaw;
        samplingRaw = true;
        try {
            return DimensionPhysicsData.getAirPressure(level, pos);
        } finally {
            samplingRaw = prev;
        }
    }

    private static void rawGravity(ServerLevel level, Vector3dc pos, Vector3d out) {
        boolean prev = samplingRaw;
        samplingRaw = true;
        try {
            DimensionPhysicsData.getGravity(level, pos, out);
        } finally {
            samplingRaw = prev;
        }
    }

    private static double rawUniversalDrag(ServerLevel level) {
        return DimensionPhysicsData.getUniversalDrag(level);
    }
}
