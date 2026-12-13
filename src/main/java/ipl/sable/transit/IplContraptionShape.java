package ipl.sable.transit;

import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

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
 */
public final class IplContraptionShape {
    /** Half diagonal of a block: a block whose centre is this close to a plane may cross it. */
    static final double BLOCK_RADIUS = 0.8660254037844386;
    /** Lateral slack of a block passing an aperture back to front (the voxels' bridge slack). */
    static final double BACKWARD_MARGIN = 0.5;
    /**
     * Extra reach in front of an aperture at which an entering block opens its session: the images
     * exist before a fast or turned corner gets within Rapier's contact prediction of the plane.
     */
    static final double PRE_ARM_MARGIN = 0.25;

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
        for (int i = 0; i < blocks.length; i++) {
            int label = label(labels, i);
            if (then != null) centre(labelFrame, blocks[i], then, 0);
            int piece = then == null ? label : carried(edges, label, then, i);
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
     * Piece of block {@code i} labelled {@code label} when its centre stood at {@code then}: moved
     * through every rectangle it passed since, in time order ({@link IplPieceMap#voxelLabel} for a
     * moving block).
     */
    private int carried(IplPieceMap.Edge[] edges, int label, double[] then, int i) {
        int piece = label;
        double after = -1.0;
        for (int pass = 0; pass < edges.length; pass++) {
            double first = Double.POSITIVE_INFINITY;
            IplPieceMap.Edge next = null;
            for (IplPieceMap.Edge e : edges) {
                if (piece != e.parent && piece != e.child) continue;
                boolean forward = piece == e.parent;
                double t = crossing(e.reference, e.aperture, then[0], then[1], then[2], x(i), y(i), z(i),
                    forward, forward ? 0.0 : BACKWARD_MARGIN);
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

    /**
     * Pieces the contraption holds open: the pieces its blocks are in, and across one edge out of
     * them, the other side when it touches that edge's aperture (a block lying across it, or for a
     * turning contraption its swept volume: a turning part comes back). Never transitive: holding
     * a session cannot reach pieces the contraption is not near.
     */
    public BitSet held(IplPieceMap.Edge[] edges, @Nullable Long2ByteMap labels) {
        BitSet in = split(edges, labels, null).nodes();
        BitSet out = (BitSet) in.clone();
        for (IplPieceMap.Edge e : edges) {
            boolean parent = in.get(e.parent), child = in.get(e.child);
            if (parent != child && touches(e.aperture)) out.set(parent ? e.child : e.parent);
        }
        return out;
    }

    /**
     * Whether a block of piece {@code node} lies across {@code aperture} (plot frame of that piece),
     * or is about to ({@link #PRE_ARM_MARGIN}), with its centre in front: the contraption is
     * entering it, like a body voxel touching it.
     */
    public boolean entering(IplPieceMap.Aperture aperture, @Nullable Long2ByteMap labels, int node) {
        for (int i = 0; i < blocks.length; i++) {
            if (label(labels, i) != node) continue;
            double side = aperture.side(x(i), y(i), z(i));
            if (side >= 0.0 && side <= BLOCK_RADIUS + PRE_ARM_MARGIN
                && aperture.laterallyInside(x(i), y(i), z(i), BLOCK_RADIUS)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Fraction of a sweep at which block {@code i} passes the aperture rectangle ({@code margin}
     * around it): front to back when {@code forward}, else back to front; NaN when it does not.
     * The block moves from {@code then} (its centre at the last sample) to its centre now; the
     * sweep covers the part {@code [from, to]} of that motion, in which the aperture moves from
     * {@code before} to {@code now}.
     */
    double crossing(IplPieceMap.Aperture before, IplPieceMap.Aperture now, double[] then,
                    double from, double to, int i, boolean forward, double margin) {
        return crossing(before, now,
            lerp(then[0], x(i), from), lerp(then[1], y(i), from), lerp(then[2], z(i), from),
            lerp(then[0], x(i), to), lerp(then[1], y(i), to), lerp(then[2], z(i), to), forward, margin);
    }

    /** Centre of block {@code i} under {@code frame} (the contraption's frame at another moment). */
    double[] centreAt(double[] frame, int i) {
        double[] out = new double[3];
        centre(frame, blocks[i], out, 0);
        return out;
    }

    private static double crossing(IplPieceMap.Aperture before, IplPieceMap.Aperture now,
                                   double x0, double y0, double z0, double x1, double y1, double z1,
                                   boolean forward, double margin) {
        double s0 = before.side(x0, y0, z0), s1 = now.side(x1, y1, z1);
        if (forward ? s0 < 0.0 || s1 >= 0.0 : s0 >= 0.0 || s1 < 0.0) return Double.NaN;
        double t = s0 / (s0 - s1);
        IplPieceMap.Aperture at = IplApertureSweep.interpolate(before, now, t);
        double hx = lerp(x0, x1, t), hy = lerp(y0, y1, t), hz = lerp(z0, z1, t);
        return Math.abs(at.u(hx, hy, hz)) <= at.halfW() + margin
            && Math.abs(at.v(hx, hy, hz)) <= at.halfH() + margin ? t : Double.NaN;
    }

    /**
     * Whether the contraption lies across {@code aperture}'s plane over its rectangle, or may swing
     * there; a translating one also while a block is about to enter ({@link #PRE_ARM_MARGIN}), so a
     * session it opened is not dropped before the block reaches the plane.
     */
    public boolean touches(IplPieceMap.Aperture a) {
        if (sweep != null) {
            double r = sweep[3];
            return Math.abs(a.side(sweep[0], sweep[1], sweep[2])) <= r
                && Math.abs(a.u(sweep[0], sweep[1], sweep[2])) <= a.halfW() + r
                && Math.abs(a.v(sweep[0], sweep[1], sweep[2])) <= a.halfH() + r;
        }
        for (int i = 0; i < blocks.length; i++) {
            double side = a.side(x(i), y(i), z(i));
            if (side >= -BLOCK_RADIUS && side <= BLOCK_RADIUS + PRE_ARM_MARGIN
                && a.laterallyInside(x(i), y(i), z(i), BLOCK_RADIUS)) return true;
        }
        return false;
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
