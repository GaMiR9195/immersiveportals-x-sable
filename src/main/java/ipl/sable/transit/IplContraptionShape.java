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
 * A kinematic contraption (a Create bearing, piston, pulley, gantry or cart structure) on a body,
 * in the body's plot frame at one moment: the body block it hangs on (its holder) and the centres
 * of its blocks.
 *
 * <p>Its blocks carry piece labels like the body's voxels ({@link IplPieceMap#contraptionLabels})
 * and follow the voxels' rules ({@link IplPieceMap#classify}): a block changes piece only when its
 * centre passes an aperture rectangle, front to back into the child piece, back to front into the
 * parent ({@link IplContraptionMaterial}), and only a block on its piece's side of a plane, inside
 * the rectangle, is cut by it. A block that went around the frame stays whole in its piece.
 *
 * <p>Labels are made at physics samples; a block moving on between two of them is carried through
 * the rectangles its centre passed since, from where it stood when they were made
 * ({@link IplPieceMap#contraptionFrame}). The natives apply the same rule within a physics step.
 *
 * <p>Crossings are found like a body's: the apertures are taken into the contraption's own block
 * frame, where its blocks stand still as voxels do in a plot, and swept past them
 * ({@link #sweep}), a turning contraption in short turns.
 */
public final class IplContraptionShape {
    /** Half diagonal of a block: a block whose centre is this close to a plane may cross it. */
    static final double BLOCK_RADIUS = 0.8660254037844386;
    /** Lateral slack of a block passing an aperture back to front (the voxels' bridge slack). */
    static final double BACKWARD_MARGIN = 0.5;
    /** Longest turn of one straight step along a turning block's arc: the chord stays within 1% of the radius. */
    private static final double MAX_STEP_ANGLE = Math.PI / 12;

    public final Entity entity;
    /** Centre of the body block the contraption hangs on. */
    public final double tx, ty, tz;
    /** Local block positions; {@link #centres} holds their plot centres in the same order. */
    public final BlockPos[] blocks;
    final double[] centres;
    /** {@code [cx, cy, cz, r]}: the sphere a rotating contraption sweeps; null for translating ones. */
    @Nullable final double[] sweep;
    /** Local block frame in the plot: origin, then the images of the unit x, y and z axes. */
    final double[] frame;
    /** Least corner and edge of a cube holding every block, in the block frame. */
    private final double[] localMin = {Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY};
    private final double localSize;

    private IplContraptionShape(Entity entity, double tx, double ty, double tz, BlockPos[] blocks, double[] centres,
                               @Nullable double[] sweep, double[] frame) {
        this.entity = entity;
        this.tx = tx;
        this.ty = ty;
        this.tz = tz;
        this.blocks = blocks;
        this.centres = centres;
        this.sweep = sweep;
        this.frame = frame;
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

    /** Builds a shape from the contraption's local-to-plot transform ({@code o + ex·x + ey·y + ez·z}). */
    public static IplContraptionShape of(Entity entity, double tx, double ty, double tz, BlockPos[] blocks,
                                         double[] frame, @Nullable double[] sweepCentre) {
        double[] centres = new double[blocks.length * 3];
        for (int i = 0; i < blocks.length; i++) centre(frame, blocks[i], centres, i * 3);
        double[] sweep = null;
        if (sweepCentre != null) {
            double r = 0.0;
            for (int i = 0; i < centres.length; i += 3) {
                double dx = centres[i] - sweepCentre[0], dy = centres[i + 1] - sweepCentre[1], dz = centres[i + 2] - sweepCentre[2];
                r = Math.max(r, dx * dx + dy * dy + dz * dz);
            }
            sweep = new double[]{sweepCentre[0], sweepCentre[1], sweepCentre[2], Math.sqrt(r) + BLOCK_RADIUS};
        }
        return new IplContraptionShape(entity, tx, ty, tz, blocks, centres, sweep, frame);
    }

    /** Plot centre of local block {@code block} under {@code frame}, written to {@code out[at..at+2]}. */
    private static void centre(double[] frame, BlockPos block, double[] out, int at) {
        double lx = block.getX() + 0.5, ly = block.getY() + 0.5, lz = block.getZ() + 0.5;
        for (int k = 0; k < 3; k++) {
            out[at + k] = frame[k] + frame[3 + k] * lx + frame[6 + k] * ly + frame[9 + k] * lz;
        }
    }

    /** {@code plane} of the plot frame expressed in the contraption's local block frame. */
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

    /** Half extents of one block's box in the plot frame (a turned block covers more). */
    public double[] blockExtent() {
        double[] out = new double[3];
        for (int k = 0; k < 3; k++) {
            out[k] = 0.5 * (Math.abs(frame[3 + k]) + Math.abs(frame[6 + k]) + Math.abs(frame[9 + k]));
        }
        return out;
    }

    /** Local block positions as {@link BlockPos#asLong}, the keys of the contraption's labels. */
    public long[] packedBlocks() {
        long[] out = new long[blocks.length];
        for (int i = 0; i < out.length; i++) out[i] = blocks[i].asLong();
        return out;
    }

    /** Label of block {@code i}; {@code labels} null means every block is native. */
    public int label(@Nullable Long2ByteMap labels, int i) {
        return labels == null ? IplPieceMap.NATIVE : labels.get(blocks[i].asLong()) & 0xFF;
    }

    // ------------------------------------------------------------------ pieces

    /**
     * Where the contraption is at this moment: each block in its piece and, when it lies across
     * the aperture of an edge of that piece, in the edge's other piece too. {@code labelFrame} is
     * the contraption's frame when the labels were made; null takes the labels as made now.
     */
    public Split split(IplPieceMap.Edge[] edges, @Nullable Long2ByteMap labels, @Nullable double[] labelFrame) {
        int[] pieces = new int[blocks.length];
        int[] across = new int[blocks.length];
        int[] acrossEdge = new int[blocks.length];
        BitSet nodes = new BitSet();
        List<IplPieceMap.Edge> cut = new ArrayList<>(1);
        double[] then = labelFrame == null ? null : new double[3];
        Motion motion = labelFrame == null ? null : motionSince(labelFrame);
        LocalSweep[] sweeps = motion == null ? null : new LocalSweep[edges.length];
        if (sweeps != null) {
            for (int k = 0; k < edges.length; k++) sweeps[k] = sweep(edges[k].reference, edges[k].aperture, motion, 0.0, 1.0);
        }
        for (int i = 0; i < blocks.length; i++) {
            int label = label(labels, i);
            if (then != null) centre(labelFrame, blocks[i], then, 0);
            int piece = sweeps == null ? label : carried(edges, sweeps, label, i);
            pieces[i] = piece;
            across[i] = -1;
            acrossEdge[i] = -1;
            nodes.set(piece);
            for (int k = 0; k < edges.length; k++) {
                IplPieceMap.Edge e = edges[k];
                if (!splits(e, label, piece, then, i)) continue;
                across[i] = piece == e.parent ? e.child : e.parent;
                acrossEdge[i] = k;
                nodes.set(across[i]);
                if (!cut.contains(e)) cut.add(e);
                break;
            }
        }
        for (IplPieceMap.Edge e : edges) {
            if (nodes.get(e.parent) && nodes.get(e.child) && !cut.contains(e)) cut.add(e);
        }
        return new Split(pieces, across, acrossEdge, nodes, cut);
    }

    /**
     * {@link #split} of one moment: block {@code i} is in {@code pieces[i]} and, when it lies across
     * the aperture of edge {@code acrossEdge[i]} (an index into the edges split by), also in
     * {@code across[i]} (both -1 otherwise); {@code cut} holds the edges between pieces the
     * contraption is in.
     */
    public record Split(int[] pieces, int[] across, int[] acrossEdge, BitSet nodes, List<IplPieceMap.Edge> cut) {

        /** Whether block {@code i} is (partly) in piece {@code node}. */
        public boolean holds(int i, int node) {
            return pieces[i] == node || across[i] == node;
        }
    }

    /**
     * Piece of block {@code i} labelled {@code label} when the contraption stood where the sweeps
     * start: moved through every rectangle it passed since, in time order
     * ({@link IplPieceMap#voxelLabel} for a moving block). {@code sweeps[k]} sweeps {@code edges[k]}.
     */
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

    /**
     * Whether edge {@code e} cuts block {@code i} of {@code piece} ({@link IplPieceMap.Edge#splits}):
     * its centre lies near the plane on the piece's side, inside the rectangle, and, when it kept
     * its label since {@code then}, stood on that side when the labels were made.
     */
    private boolean splits(IplPieceMap.Edge e, int label, int piece, @Nullable double[] then, int i) {
        if (piece != e.parent && piece != e.child) return false;
        double now = e.side(x(i), y(i), z(i));
        if (piece == e.parent ? now < 0.0 : now >= 0.0) return false;
        if (then != null && piece == label) {
            double old = e.reference.side(then[0], then[1], then[2]);
            if (piece == e.parent ? old < 0.0 : old >= 0.0) return false;
        }
        return Math.abs(now) <= BLOCK_RADIUS && e.laterallyInside(x(i), y(i), z(i), 0.0);
    }

    // ------------------------------------------------------------------ sweeps

    /** {@code a} (plot frame) in the block frame {@code frame}: origin, then the unit axes, in the plot. */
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

    /** {@code a} (plot frame) in the contraption's block frame now. */
    public IplPieceMap.Aperture inFrame(IplPieceMap.Aperture a) {
        return inFrame(a, frame);
    }

    /**
     * The part {@code [from, to]} of {@code motion} (null: the contraption stands still), in which the
     * aperture moves from {@code before} to {@code now} (plot frame), seen from the contraption's
     * blocks: the aperture in their frame at every step of the turn.
     */
    public LocalSweep sweep(IplPieceMap.Aperture before, IplPieceMap.Aperture now, @Nullable Motion motion,
                            double from, double to) {
        int steps = motion == null ? 1 : motion.steps(to - from);
        IplPieceMap.Aperture[] at = new IplPieceMap.Aperture[steps + 1];
        for (int k = 0; k <= steps; k++) {
            double u = (double) k / steps;
            IplPieceMap.Aperture plot = k == 0 ? before : k == steps ? now : IplApertureSweep.interpolate(before, now, u);
            at[k] = inFrame(plot, motion == null ? frame : motion.frame(lerp(from, to, u)));
        }
        return new LocalSweep(at);
    }

    /** An aperture swept past the contraption's blocks, in their frame ({@link #sweep}). */
    public final class LocalSweep {
        private final IplPieceMap.Aperture[] at;

        private LocalSweep(IplPieceMap.Aperture[] at) {
            this.at = at;
        }

        /**
         * Fraction of the sweep at which the centre of block {@code i} passes the rectangle
         * ({@code margin} around it), front to back when {@code forward}, else back to front; NaN
         * when it does not. The voxels' test ({@link IplApertureSweep#crossing}) at every step.
         */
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

        /** Whether the sweep may reach the cube of the contraption's blocks at all. */
        public boolean mayReach(double margin) {
            for (int k = 1; k < at.length; k++) {
                if (IplApertureSweep.boxMayIntersect(at[k - 1], at[k], localMin[0], localMin[1], localMin[2],
                    localSize, margin)) return true;
            }
            return false;
        }
    }

    /**
     * The rigid motion of the contraption from frame {@code then} (another moment) to now: a turn
     * about its sweep centre (its origin for a translating one) and the move left over.
     */
    public Motion motionSince(double[] then) {
        Matrix3d turn = basis(frame).mul(basis(then).transpose());
        Quaterniond rotation = new Quaterniond().setFromUnnormalized(turn);
        if (rotation.w < 0.0) rotation.set(-rotation.x, -rotation.y, -rotation.z, -rotation.w);
        AxisAngle4d axisAngle = new AxisAngle4d(rotation);
        Vector3d pivot = sweep != null ? new Vector3d(sweep[0], sweep[1], sweep[2]) : new Vector3d(then[0], then[1], then[2]);
        Vector3d originThen = new Vector3d(then[0], then[1], then[2]).sub(pivot);
        rotation.transform(originThen);
        Vector3d rest = new Vector3d(frame[0], frame[1], frame[2]).sub(pivot).sub(originThen);
        return new Motion(then, pivot, new Vector3d(axisAngle.x, axisAngle.y, axisAngle.z), axisAngle.angle, rest);
    }

    private static Matrix3d basis(double[] frame) {
        return new Matrix3d(frame[3], frame[4], frame[5], frame[6], frame[7], frame[8], frame[9], frame[10], frame[11]);
    }

    /**
     * {@link #motionSince}: a block's centre turns by {@code angle} about {@code axis} through
     * {@code pivot} and moves by {@code rest}, both in proportion; exact at both ends.
     */
    public static final class Motion {
        private final double[] then;
        private final Vector3d pivot;
        private final Vector3d axis;
        private final double angle;
        private final Vector3d rest;
        private final Vector3d scratch = new Vector3d();

        private Motion(double[] then, Vector3d pivot, Vector3d axis, double angle, Vector3d rest) {
            this.then = then;
            this.pivot = pivot;
            this.axis = axis;
            this.angle = angle;
            this.rest = rest;
        }

        /** Straight steps that follow the arc over {@code fraction} of the motion. */
        int steps(double fraction) {
            return Math.max(1, (int) Math.ceil(angle * fraction / MAX_STEP_ANGLE));
        }

        /** The contraption's block frame at fraction {@code t} of the motion (origin, then the unit axes). */
        double[] frame(double t) {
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

    /** {@code [minX, minY, minZ, maxX, maxY, maxZ]} of everything the contraption covers or sweeps. */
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

    /** {@code frame} moved by {@code (dx, 0, dz)}; null stays null. */
    @Nullable
    public static double[] shifted(@Nullable double[] frame, double dx, double dz) {
        if (frame == null || dx == 0.0 && dz == 0.0) return frame;
        double[] out = frame.clone();
        out[0] += dx;
        out[2] += dz;
        return out;
    }

    private static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }
}
