package ipl.sable.transit;

import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;
import org.joml.AxisAngle4d;
import org.joml.Matrix3d;
import org.joml.Quaterniond;
import org.joml.Vector3d;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/**
 * Active block geometry and rotational state of a mounted kinematic contraption in its body's plot frame.
 *
 * <p>Only real, assembled non-air contraption blocks participate. Each block owns a piece label in
 * {@link IplPieceMap#contraptionLabels} and transitions between pieces strictly when its centre
 * sweeps through a finite portal aperture along the contraption's observed rotational arc.
 *
 * <p>Frame layout ({@link #FRAME_LEN} doubles):
 * <ul>
 *   <li>{@code [0..2]}: plot position of local block origin {@code (0, 0, 0)}</li>
 *   <li>{@code [3..5]}, {@code [6..8]}, {@code [9..11]}: rotated local unit axes {@code ex, ey, ez}</li>
 *   <li>{@code [12..14]}: plot position of the contraption's rotation pivot (anchor block centre)</li>
 *   <li>{@code [15..17]}: unit rotation axis in plot space when single-axis rotation is tracked</li>
 *   <li>{@code [18]}: unwrapped cumulative rotation angle in radians ({@code NaN} for general 3D rotation)</li>
 * </ul>
 */
public final class IplContraptionShape {
    public static final int FRAME_LEN = 19;
    /** Half diagonal of a unit block. */
    public static final double BLOCK_RADIUS = 0.8660254037844386;
    /** Lateral slack when a block sweeps back out of a child piece (matches sub-level voxel bridge slack). */
    public static final double BACKWARD_MARGIN = 0.5;
    /** Maximum angular step (10 deg) per chord segment when subdividing a rotational sweep. */
    private static final double MAX_STEP_ANGLE = Math.PI / 18.0;
    /** Maximum arc displacement (blocks) of the farthest active block per chord segment. */
    private static final double MAX_ARC_STEP = 0.35;
    private static final int MAX_SWEEP_STEPS = 128;

    public final Entity entity;
    /** Plot centre of the body block (controller or nearest hull support) holding this contraption. */
    public final double tx, ty, tz;
    /** Active contraption-local block positions; {@link #centres} stores their plot centres in parallel. */
    public final BlockPos[] blocks;
    final double[] centres;
    /** {@code [px, py, pz, radius]} bounding sphere of a rotating contraption; null for pure translation. */
    @Nullable final double[] sweep;
    /** Local-to-plot frame and rotational state ({@link #FRAME_LEN} doubles). */
    public final double[] frame;
    private final double maxPivotRadius;
    private final double[] localMin = {Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY};
    private final double localSize;

    private IplContraptionShape(Entity entity, double tx, double ty, double tz, BlockPos[] blocks, double[] centres,
                                @Nullable double[] sweep, double[] frame, double maxPivotRadius) {
        this.entity = entity;
        this.tx = tx;
        this.ty = ty;
        this.tz = tz;
        this.blocks = blocks;
        this.centres = centres;
        this.sweep = sweep;
        this.frame = frame;
        this.maxPivotRadius = maxPivotRadius;
        double[] max = {Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY};
        for (BlockPos block : blocks) {
            localMin[0] = Math.min(localMin[0], block.getX());
            localMin[1] = Math.min(localMin[1], block.getY());
            localMin[2] = Math.min(localMin[2], block.getZ());
            max[0] = Math.max(max[0], block.getX() + 1.0);
            max[1] = Math.max(max[1], block.getY() + 1.0);
            max[2] = Math.max(max[2], block.getZ() + 1.0);
        }
        localSize = Math.max(max[0] - localMin[0], Math.max(max[1] - localMin[1], max[2] - localMin[2]));
    }

    /** Builds a contraption shape from its active blocks and local-to-plot rotational frame. */
    public static IplContraptionShape of(Entity entity, double tx, double ty, double tz, BlockPos[] blocks,
                                         double[] frame, boolean rotating) {
        double[] normalized = normalizeFrame(frame);
        double[] centres = new double[blocks.length * 3];
        double px = normalized[12], py = normalized[13], pz = normalized[14];
        double maxR2 = 0.0;
        for (int i = 0; i < blocks.length; i++) {
            int at = i * 3;
            centre(normalized, blocks[i], centres, at);
            double dx = centres[at] - px, dy = centres[at + 1] - py, dz = centres[at + 2] - pz;
            maxR2 = Math.max(maxR2, dx * dx + dy * dy + dz * dz);
        }
        double maxRadius = Math.sqrt(maxR2);
        double[] sweep = rotating ? new double[]{px, py, pz, maxRadius + BLOCK_RADIUS} : null;
        return new IplContraptionShape(entity, tx, ty, tz, blocks, centres, sweep, normalized, maxRadius);
    }

    private static double[] normalizeFrame(double[] raw) {
        if (raw.length == FRAME_LEN) return raw;
        double[] out = new double[FRAME_LEN];
        System.arraycopy(raw, 0, out, 0, Math.min(raw.length, FRAME_LEN));
        if (raw.length < 15) {
            out[12] = raw[0] + 0.5 * (raw[3] + raw[6] + raw[9]);
            out[13] = raw[1] + 0.5 * (raw[4] + raw[7] + raw[10]);
            out[14] = raw[2] + 0.5 * (raw[5] + raw[8] + raw[11]);
        }
        if (raw.length < FRAME_LEN) {
            out[18] = Double.NaN;
        }
        return out;
    }

    /** Plot centre of local block {@code block} under {@code frame}, written to {@code out[at..at+2]}. */
    public static void centre(double[] frame, BlockPos block, double[] out, int at) {
        double lx = block.getX() + 0.5, ly = block.getY() + 0.5, lz = block.getZ() + 0.5;
        for (int k = 0; k < 3; k++) {
            out[at + k] = frame[k] + frame[3 + k] * lx + frame[6 + k] * ly + frame[9 + k] * lz;
        }
    }

    /** Expresses a plot-space half-space plane in the contraption's local block coordinates. */
    public IplStraddlePoseMap.LocalHalfSpace toLocal(IplStraddlePoseMap.LocalHalfSpace plane) {
        double mx = plane.nx() * frame[3] + plane.ny() * frame[4] + plane.nz() * frame[5];
        double my = plane.nx() * frame[6] + plane.ny() * frame[7] + plane.nz() * frame[8];
        double mz = plane.nx() * frame[9] + plane.ny() * frame[10] + plane.nz() * frame[11];
        double length = Math.sqrt(mx * mx + my * my + mz * mz);
        mx /= length;
        my /= length;
        mz /= length;
        double d = plane.signedDistance(frame[0], frame[1], frame[2]) / length;
        return new IplStraddlePoseMap.LocalHalfSpace(-d * mx, -d * my, -d * mz, mx, my, mz);
    }

    public double x(int i) { return centres[i * 3]; }
    public double y(int i) { return centres[i * 3 + 1]; }
    public double z(int i) { return centres[i * 3 + 2]; }

    /** Exact support half-extent of one contraption block along plot unit vector {@code (nx, ny, nz)}. */
    public double blockReach(double nx, double ny, double nz) {
        return 0.5 * (Math.abs(dot(frame, 3, nx, ny, nz))
            + Math.abs(dot(frame, 6, nx, ny, nz))
            + Math.abs(dot(frame, 9, nx, ny, nz)));
    }

    /** Axis-aligned half-extents of a rotated unit contraption block in plot coordinates. */
    public double[] blockExtent() {
        double[] out = new double[3];
        for (int k = 0; k < 3; k++) {
            out[k] = 0.5 * (Math.abs(frame[3 + k]) + Math.abs(frame[6 + k]) + Math.abs(frame[9 + k]));
        }
        return out;
    }

    public long[] packedBlocks() {
        long[] out = new long[blocks.length];
        for (int i = 0; i < out.length; i++) out[i] = blocks[i].asLong();
        return out;
    }

    public int label(@Nullable Long2ByteMap labels, int i) {
        return labels == null ? IplPieceMap.NATIVE : labels.get(blocks[i].asLong()) & 0xFF;
    }

    // ------------------------------------------------------------------ piece classification

    public Split split(IplPieceMap.Edge[] edges, @Nullable Long2ByteMap labels, @Nullable double[] labelFrame) {
        return split(edges, labels, labelFrame, 0.0);
    }

    /**
     * Classifies every active block into its current piece and optional splitting aperture edge.
     * {@code extraReach} widens the split slab for oversized block-entity / actor models when rendering.
     */
    public Split split(IplPieceMap.Edge[] edges, @Nullable Long2ByteMap labels, @Nullable double[] labelFrame,
                       double extraReach) {
        int[] pieces = new int[blocks.length];
        int[] across = new int[blocks.length];
        int[] acrossEdge = new int[blocks.length];
        BitSet nodes = new BitSet();
        List<IplPieceMap.Edge> cut = new ArrayList<>(1);
        double[] then = labelFrame == null ? null : new double[3];
        Motion motion = labelFrame == null ? null : motionSince(labelFrame);
        LocalSweep[] sweeps = motion == null ? null : new LocalSweep[edges.length];
        if (sweeps != null) {
            for (int k = 0; k < edges.length; k++) {
                sweeps[k] = sweep(edges[k].reference, edges[k].aperture, motion, 0.0, 1.0);
            }
        }
        for (int i = 0; i < blocks.length; i++) {
            int label = label(labels, i);
            if (then != null) centre(labelFrame, blocks[i], then, 0);
            int piece = sweeps == null ? label : carried(edges, sweeps, label, i);
            pieces[i] = piece;
            across[i] = -1;
            acrossEdge[i] = -1;
            nodes.set(piece);
            double nearest = Double.POSITIVE_INFINITY;
            for (int k = 0; k < edges.length; k++) {
                IplPieceMap.Edge e = edges[k];
                if (!splits(e, label, piece, then, i, extraReach)) continue;
                double dist = Math.abs(e.side(x(i), y(i), z(i)));
                if (dist < nearest) {
                    nearest = dist;
                    across[i] = piece == e.parent ? e.child : e.parent;
                    acrossEdge[i] = k;
                }
            }
            if (acrossEdge[i] >= 0) {
                nodes.set(across[i]);
                IplPieceMap.Edge chosen = edges[acrossEdge[i]];
                if (!cut.contains(chosen)) cut.add(chosen);
            }
        }
        for (IplPieceMap.Edge e : edges) {
            if (nodes.get(e.parent) && nodes.get(e.child) && !cut.contains(e)) cut.add(e);
        }
        return new Split(pieces, across, acrossEdge, nodes, cut);
    }

    public record Split(int[] pieces, int[] across, int[] acrossEdge, BitSet nodes, List<IplPieceMap.Edge> cut) {
        public boolean holds(int i, int node) {
            return pieces[i] == node || across[i] == node;
        }
    }

    private int carried(IplPieceMap.Edge[] edges, LocalSweep[] sweeps, int label, int i) {
        int piece = label;
        double after = -1.0;
        for (int pass = 0; pass < edges.length; pass++) {
            double first = Double.POSITIVE_INFINITY;
            IplPieceMap.Edge next = null;
            for (int k = 0; k < edges.length; k++) {
                IplPieceMap.Edge e = edges[k];
                if (piece != e.parent && piece != e.child) continue;
                boolean forward = piece == e.parent;
                double t = sweeps[k].crossing(i, forward, forward ? 0.0 : BACKWARD_MARGIN);
                if (t > after && t < first) {
                    first = t;
                    next = e;
                }
            }
            if (next == null) break;
            piece = piece == next.parent ? next.child : next.parent;
            after = first;
        }
        return piece;
    }

    private boolean splits(IplPieceMap.Edge e, int label, int piece, @Nullable double[] then, int i,
                           double extraReach) {
        if (piece != e.parent && piece != e.child) return false;
        double cx = x(i), cy = y(i), cz = z(i);
        double now = e.side(cx, cy, cz);
        if (piece == e.parent ? now < 0.0 : now >= 0.0) return false;
        if (then != null && piece == label) {
            double old = e.reference.side(then[0], then[1], then[2]);
            if (piece == e.parent ? old < 0.0 : old >= 0.0) return false;
        }
        double reach = blockReach(e.aperture.nx(), e.aperture.ny(), e.aperture.nz()) + 0.05 + extraReach;
        return Math.abs(now) <= reach && e.laterallyInside(cx, cy, cz, 0.0);
    }

    // ------------------------------------------------------------------ rotational sweeps

    static IplPieceMap.Aperture inFrame(IplPieceMap.Aperture a, double[] frame) {
        double dx = a.ox() - frame[0], dy = a.oy() - frame[1], dz = a.oz() - frame[2];
        return new IplPieceMap.Aperture(
            dot(frame, 3, dx, dy, dz), dot(frame, 6, dx, dy, dz), dot(frame, 9, dx, dy, dz),
            dot(frame, 3, a.nx(), a.ny(), a.nz()), dot(frame, 6, a.nx(), a.ny(), a.nz()), dot(frame, 9, a.nx(), a.ny(), a.nz()),
            dot(frame, 3, a.wx(), a.wy(), a.wz()), dot(frame, 6, a.wx(), a.wy(), a.wz()), dot(frame, 9, a.wx(), a.wy(), a.wz()),
            a.halfW(),
            dot(frame, 3, a.hx(), a.hy(), a.hz()), dot(frame, 6, a.hx(), a.hy(), a.hz()), dot(frame, 9, a.hx(), a.hy(), a.hz()),
            a.halfH());
    }

    private static double dot(double[] frame, int axis, double x, double y, double z) {
        return frame[axis] * x + frame[axis + 1] * y + frame[axis + 2] * z;
    }

    public IplPieceMap.Aperture inFrame(IplPieceMap.Aperture a) {
        return inFrame(a, frame);
    }

    public LocalSweep sweep(IplPieceMap.Aperture before, IplPieceMap.Aperture now, @Nullable Motion motion,
                            double from, double to) {
        int steps = motion == null ? 1 : motion.steps(to - from, maxPivotRadius);
        IplPieceMap.Aperture[] at = new IplPieceMap.Aperture[steps + 1];
        for (int k = 0; k <= steps; k++) {
            double u = (double) k / steps;
            IplPieceMap.Aperture plot = k == 0 ? before : k == steps ? now : IplApertureSweep.interpolate(before, now, u);
            at[k] = inFrame(plot, motion == null ? frame : motion.frame(lerp(from, to, u)));
        }
        return new LocalSweep(at);
    }

    public final class LocalSweep {
        private final IplPieceMap.Aperture[] at;

        private LocalSweep(IplPieceMap.Aperture[] at) {
            this.at = at;
        }

        public double crossing(int i, boolean forward, double margin) {
            double cx = blocks[i].getX() + 0.5, cy = blocks[i].getY() + 0.5, cz = blocks[i].getZ() + 0.5;
            int steps = at.length - 1;
            for (int k = 1; k <= steps; k++) {
                double s0 = at[k - 1].side(cx, cy, cz), s1 = at[k].side(cx, cy, cz);
                if (forward ? s0 < 0.0 || s1 >= 0.0 : s0 >= 0.0 || s1 < 0.0) continue;
                double t = IplApertureSweep.crossing(at[k - 1], at[k], cx, cy, cz, margin);
                if (!Double.isNaN(t)) return (k - 1 + t) / steps;
            }
            return Double.NaN;
        }

        public boolean mayReach(double margin) {
            for (int k = 1; k < at.length; k++) {
                if (IplApertureSweep.boxMayIntersect(at[k - 1], at[k], localMin[0], localMin[1], localMin[2],
                    localSize, margin)) return true;
            }
            return false;
        }
    }

    /**
     * Reconstructs the continuous rigid motion from {@code then} to {@link #frame}, using the
     * unwrapped cumulative rotation angle when available so fast or multi-quadrant spins follow
     * their true arc rather than a shortest-chord shortcut.
     */
    public Motion motionSince(double[] then) {
        double[] prev = normalizeFrame(then);
        Vector3d pivotThen = new Vector3d(prev[12], prev[13], prev[14]);
        Vector3d axis;
        double angle;

        boolean trackedThen = !Double.isNaN(prev[18]);
        boolean trackedNow = !Double.isNaN(frame[18]);
        double axisDot = prev[15] * frame[15] + prev[16] * frame[16] + prev[17] * frame[17];
        double axisLen2 = frame[15] * frame[15] + frame[16] * frame[16] + frame[17] * frame[17];

        if (trackedThen && trackedNow && axisLen2 > 0.25 && Math.abs(axisDot) > 0.9999) {
            axis = new Vector3d(frame[15], frame[16], frame[17]).normalize();
            double prevAngle = axisDot >= 0.0 ? prev[18] : -prev[18];
            angle = frame[18] - prevAngle;
        } else {
            Matrix3d turn = basis(frame).mul(basis(prev).transpose());
            Quaterniond rotation = new Quaterniond().setFromUnnormalized(turn).normalize();
            if (rotation.w < 0.0) rotation.set(-rotation.x, -rotation.y, -rotation.z, -rotation.w);
            AxisAngle4d axisAngle = new AxisAngle4d(rotation);
            axis = new Vector3d(axisAngle.x, axisAngle.y, axisAngle.z);
            if (axis.lengthSquared() < 1.0e-12) axis.set(0.0, 1.0, 0.0);
            else axis.normalize();
            angle = axisAngle.angle;
        }

        Vector3d originOffset = new Vector3d(prev[0], prev[1], prev[2]).sub(pivotThen);
        if (angle != 0.0) originOffset.rotateAxis(angle, axis.x, axis.y, axis.z);
        Vector3d rest = new Vector3d(frame[0], frame[1], frame[2]).sub(pivotThen).sub(originOffset);
        return new Motion(prev, frame, pivotThen, axis, angle, rest);
    }

    private static Matrix3d basis(double[] frame) {
        return new Matrix3d(frame[3], frame[4], frame[5], frame[6], frame[7], frame[8], frame[9], frame[10], frame[11]);
    }

    public static final class Motion {
        private final double[] then;
        private final double[] target;
        private final Vector3d pivot;
        private final Vector3d axis;
        private final double angle;
        private final Vector3d rest;
        private final Vector3d scratch = new Vector3d();

        private Motion(double[] then, double[] target, Vector3d pivot, Vector3d axis, double angle, Vector3d rest) {
            this.then = then;
            this.target = target;
            this.pivot = pivot;
            this.axis = axis;
            this.angle = angle;
            this.rest = rest;
        }

        int steps(double fraction, double radius) {
            double absTurn = Math.abs(angle) * Math.abs(fraction);
            double byAngle = absTurn / MAX_STEP_ANGLE;
            double byArc = (absTurn * radius) / MAX_ARC_STEP;
            return Math.min(MAX_SWEEP_STEPS, Math.max(1, (int) Math.ceil(Math.max(byAngle, byArc))));
        }

        double[] frame(double t) {
            if (t <= 0.0) return then;
            if (t >= 1.0) return target;
            double[] out = new double[12];
            Vector3d p = scratch.set(then[0], then[1], then[2]).sub(pivot);
            if (angle != 0.0) p.rotateAxis(angle * t, axis.x, axis.y, axis.z);
            p.add(pivot).fma(t, rest);
            out[0] = p.x;
            out[1] = p.y;
            out[2] = p.z;
            for (int k = 3; k < 12; k += 3) {
                p.set(then[k], then[k + 1], then[k + 2]);
                if (angle != 0.0) p.rotateAxis(angle * t, axis.x, axis.y, axis.z);
                out[k] = p.x;
                out[k + 1] = p.y;
                out[k + 2] = p.z;
            }
            return out;
        }
    }

    public double[] bounds() {
        if (sweep != null) {
            double r = sweep[3];
            return new double[]{sweep[0] - r, sweep[1] - r, sweep[2] - r, sweep[0] + r, sweep[1] + r, sweep[2] + r};
        }
        double[] b = {tx, ty, tz, tx, ty, tz};
        for (int i = 0; i < blocks.length; i++) {
            b[0] = Math.min(b[0], x(i)); b[1] = Math.min(b[1], y(i)); b[2] = Math.min(b[2], z(i));
            b[3] = Math.max(b[3], x(i)); b[4] = Math.max(b[4], y(i)); b[5] = Math.max(b[5], z(i));
        }
        for (int i = 0; i < 3; i++) {
            b[i] -= BLOCK_RADIUS;
            b[i + 3] += BLOCK_RADIUS;
        }
        return b;
    }

    @Nullable
    public static double[] shifted(@Nullable double[] frame, double dx, double dz) {
        return IplPieceMap.shiftFrame(frame, dx, dz);
    }

    private static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }
}
