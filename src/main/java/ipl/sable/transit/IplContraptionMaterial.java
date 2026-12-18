package ipl.sable.transit;

import java.util.HashSet;
import java.util.Set;
import dev.ryanhcode.sable.api.sublevel.KinematicContraption;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import ipl.sable.natives.IplRapierNatives;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

/**
 * Server side of contraptions on straddling bodies ({@link IplContraptionShape}). Their blocks are
 * material of the body like its voxels, under the voxels' rules: they carry piece labels in the
 * body's map, change piece when their centre passes an aperture rectangle (swept in their own
 * block frame, applied with the voxels' crossings in time order), open a session by touching its
 * aperture ({@link #touch}), count as the material of their piece for holding sessions and for
 * the flip ({@link #tally}, {@link IplMaterialSnapshot}), and keep the flip waiting while they lie
 * across the opening. The natives clip contraption contacts by the same labels.
 *
 * <p>Labels are made where the natives hold the contraption. Sable moves each native contraption
 * at every substep, from its previous tick's pose to its current one, before the entities tick;
 * a label made at the entity's current pose would lead the native collider by up to a tick and
 * leave blocks the collider still has behind a plane labelled in front of it.
 */
public final class IplContraptionMaterial {

    /** Native id of a kinematic contraption, the label state last handed to it and the pose it holds. */
    private static final class NativeEntry {
        final long scene;
        final int id;
        @Nullable IplPieceMap map;
        long revision = -1;
        /** Partial tick of the pose last given to the natives, taken in the entity's tick {@link #poseTick}. */
        double posePartial = 1.0;
        int poseTick = Integer.MIN_VALUE;

        NativeEntry(long scene, int id) {
            this.scene = scene;
            this.id = id;
        }
    }

    /** A contraption block passing an aperture: front to back when {@code forward}, at {@code time} of the sweep. */
    record Crossing(UUID contraption, long block, double time, boolean forward) {}

    /** A shape and the pose it was built for. */
    private record Cached(IplContraptionShape shape, int tick, float partial) {}

    private static final Map<KinematicContraption, NativeEntry> NATIVE = new WeakHashMap<>();
    /** Shape of each contraption at the pose the natives hold, while that pose stands. */
    private static final Map<Entity, Cached> SHAPES = new WeakHashMap<>();

    private IplContraptionMaterial() {}

    static List<IplContraptionShape> shapes(ServerSubLevel ship) {
        if (!IplContraptions.any()) return List.of();
        Collection<KinematicContraption> contraptions = ship.getPlot().getContraptions();
        if (contraptions.isEmpty()) return List.of();
        List<IplContraptionShape> out = new ArrayList<>(contraptions.size());
        for (KinematicContraption contraption : contraptions) {
            if (!(contraption instanceof Entity entity) || entity.isRemoved()) continue;
            IplContraptionShape shape = atNativePose(contraption, entity);
            if (shape != null) out.add(shape);
        }
        return out;
    }

    @Nullable
    private static IplContraptionShape atNativePose(KinematicContraption contraption, Entity entity) {
        float partial = nativePartial(contraption, entity);
        Cached cached = SHAPES.get(entity);
        if (cached != null && cached.tick == entity.tickCount && cached.partial == partial) return cached.shape;
        IplContraptionShape shape = IplContraptions.shape(entity, partial);
        if (shape == null) SHAPES.remove(entity);
        else SHAPES.put(entity, new Cached(shape, entity.tickCount, partial));
        return shape;
    }

    /** Partial tick of the entity's current fields at which it stands where the natives hold it. */
    private static float nativePartial(KinematicContraption contraption, Entity entity) {
        NativeEntry entry = NATIVE.get(contraption);
        if (entry == null || entry.poseTick == Integer.MIN_VALUE) return 1.0f;
        // Every entity tick since makes the held pose one tick older.
        return (float) Math.max(0.0, entry.posePartial - (entity.tickCount - entry.poseTick));
    }

    /**
     * Grows plot bounds {@code [minX, minY, minZ, maxX, maxY, maxZ]} by what the contraptions cover
     * or sweep. Runs for every body each tick (portal lookup), so it never walks contraption blocks.
     */
    static void extendBounds(ServerSubLevel ship, double[] box) {
        for (double[] b : reaches(ship)) {
            for (int i = 0; i < 3; i++) {
                box[i] = Math.min(box[i], b[i]);
                box[i + 3] = Math.max(box[i + 3], b[i + 3]);
            }
        }
    }

    /** World bounds of the body grown by everything its contraptions cover or sweep. */
    public static BoundingBox3d worldBounds(ServerSubLevel ship) {
        BoundingBox3d out = new BoundingBox3d(ship.boundingBox());
        for (double[] b : reaches(ship)) {
            out.expandTo(new BoundingBox3d(b[0], b[1], b[2], b[3], b[4], b[5]).transform(ship.logicalPose()));
        }
        return out;
    }

    /** Plot boxes holding each contraption of the body ({@link IplContraptionKind#reach}). */
    private static List<double[]> reaches(ServerSubLevel ship) {
        if (!IplContraptions.any()) return List.of();
        Collection<KinematicContraption> contraptions = ship.getPlot().getContraptions();
        if (contraptions.isEmpty()) return List.of();
        List<double[]> out = new ArrayList<>(contraptions.size());
        for (KinematicContraption contraption : contraptions) {
            if (!(contraption instanceof Entity entity) || entity.isRemoved()) continue;
            double[] reach = IplContraptions.reach(entity);
            if (reach != null) out.add(reach);
        }
        return out;
    }

    // ------------------------------------------------------------------ labels

    /**
     * Starts labelling contraptions the map does not know yet: every block takes the piece of the
     * body block the contraption hangs on (a contraption assembled or loaded while its body
     * straddles). Known contraptions keep their labels, also across flips and moves to another
     * dimension (the entity keeps its UUID); a contraption gone from the body drops its labels.
     */
    static void seed(ServerSubLevel ship, IplPieceMap map) {
        Set<UUID> present = new HashSet<>();
        for (KinematicContraption contraption : ship.getPlot().getContraptions()) {
            if (contraption instanceof Entity entity && !entity.isRemoved()) present.add(entity.getUUID());
        }
        map.retainContraptions(present);
        IplPieceMap.Edge[] edges = map.edges();
        for (IplContraptionShape shape : shapes(ship)) {
            UUID id = shape.entity.getUUID();
            if (map.knowsContraption(id)) continue;
            map.addContraption(id, shape.packedBlocks(), map.classify(edges, shape.tx, shape.ty, shape.tz));
        }
    }

    /**
     * Contraption blocks that passed the aperture of edge {@code parent -> child} ({@code child < 0}
     * before the session opens) during the part {@code [from, to]} of this sample, while the aperture
     * moved from {@code before} to {@code now} (plot frame of {@code parent}). A block of the parent
     * passes front to back, one of the child back to front ({@code backwardMargin} around the
     * rectangle, like the voxels' bridge slack). The aperture is swept in each contraption's block
     * frame, from where the last sample saw it, a turning one along its arc.
     */
    static List<Crossing> crossings(ServerSubLevel ship, IplPieceMap map, int parent, int child,
                                    IplPieceMap.Aperture before, IplPieceMap.Aperture now,
                                    double from, double to, double backwardMargin) {
        List<Crossing> out = null;
        for (IplContraptionShape shape : shapes(ship)) {
            UUID id = shape.entity.getUUID();
            double[] sampled = map.contraptionFrame(id);
            Long2ByteMap labels = map.contraptionLabels(id);
            // Unsampled (just seeded): it stood where it stands, like a voxel; the aperture still sweeps.
            IplContraptionShape.Motion motion = sampled == null ? null : shape.motionSince(sampled);
            IplContraptionShape.LocalSweep sweep = shape.sweep(before, now, motion, from, to);
            if (!sweep.mayReach(IplContraptionShape.BLOCK_RADIUS + backwardMargin)) continue;
            for (int i = 0; i < shape.blocks.length; i++) {
                int label = shape.label(labels, i);
                boolean forward = label == parent;
                if (!forward && (child < 0 || label != child)) continue;
                double t = sweep.crossing(i, forward, forward ? 0.0 : backwardMargin);
                if (Double.isNaN(t)) continue;
                if (out == null) out = new ArrayList<>(4);
                out.add(new Crossing(id, shape.blocks[i].asLong(), t, forward));
            }
        }
        return out == null ? List.of() : out;
    }

    /** {@link #touch}: material of the edge's pieces overlaps the plane inside the rectangle. */
    static final int BRIDGING = 1;
    /** {@link #touch}: some of that material still lies (partly) on the entry side of the plane. */
    static final int CUT = 2;

    /**
     * What the contraption blocks of pieces {@code node} and {@code child} ({@code -1} before the
     * session opens) do at aperture {@code now} (plot frame of {@code node}), by the voxels' rule
     * in each block's frame ({@code IplPieceTracker.sweepSection}): {@link #BRIDGING} and
     * {@link #CUT} flags. Only material of this edge counts: a parent block on the entry side, a
     * child block on the far side.
     */
    static int touch(ServerSubLevel ship, IplPieceMap map, int node, int child, IplPieceMap.Aperture now) {
        int out = 0;
        for (IplContraptionShape shape : shapes(ship)) {
            Long2ByteMap labels = map.contraptionLabels(shape.entity.getUUID());
            IplPieceMap.Aperture local = shape.inFrame(now);
            double reach = local.voxelReach();
            double near = reach + IplPieceTracker.HELD_SLACK + reach;
            if (!shape.sweep(now, now, null, 0.0, 1.0).mayReach(near + IplPieceTracker.BRIDGE_SLACK)) continue;
            for (int i = 0; i < shape.blocks.length && out != (BRIDGING | CUT); i++) {
                int label = shape.label(labels, i);
                if (label != node && label != child) continue;
                boolean onChildSide = label == child;
                double cx = shape.blocks[i].getX() + 0.5, cy = shape.blocks[i].getY() + 0.5, cz = shape.blocks[i].getZ() + 0.5;
                double side = local.side(cx, cy, cz);
                if (onChildSide ? side >= 0.0 : side < 0.0) continue;
                if (Math.abs(side) <= near && side > -(reach + IplPieceTracker.HELD_SLACK)
                    && local.laterallyInside(cx, cy, cz, IplContraptionShape.BLOCK_RADIUS)) out |= CUT;
                double preArm = !onChildSide && child < 0 ? IplPieceTracker.PRE_ARM : IplPieceTracker.HELD_SLACK;
                if (Math.abs(side) <= reach + preArm
                    && local.laterallyInside(cx, cy, cz, IplPieceTracker.BRIDGE_SLACK)) out |= BRIDGING;
            }
        }
        return out;
    }

    /** Adds the contraption blocks of the body to {@code totals}, by piece. */
    static void tally(ServerSubLevel ship, IplPieceMap map, int[] totals) {
        for (IplContraptionShape shape : shapes(ship)) {
            Long2ByteMap labels = map.contraptionLabels(shape.entity.getUUID());
            for (int i = 0; i < shape.blocks.length; i++) totals[shape.label(labels, i)]++;
        }
    }

    /** End of a sample of the body: its labels are made for where the contraptions stand now. */
    static void sampled(ServerSubLevel ship, IplPieceMap map) {
        for (IplContraptionShape shape : shapes(ship)) map.setContraptionFrame(shape.entity.getUUID(), shape.frame);
    }

    /**
     * Labels that disagree with where a block stands at the end of a sample, at aperture
     * {@code now} (plot frame) of edge {@code parent -> child}. Crossings are swept, but a block
     * can still pass the plane unseen: beside the frame, or a part turning or pulled faster than
     * a sweep step resolves.
     * <ul>
     *   <li>A child block more than half a block in front of the plane returns to the parent.
     *       Its piece drew it behind the exit, out of sight, and held the session open.</li>
     *   <li>A parent block more than half a block behind the plane, inside the rectangle, of a
     *       contraption whose body block is already in the child, follows it there. It kept the
     *       native piece holding material, so the flip waited until the body came back to the
     *       portal.</li>
     * </ul>
     */
    static void settleStrays(ServerSubLevel ship, IplPieceMap map, int parent, int child, IplPieceMap.Aperture now) {
        for (IplContraptionShape shape : shapes(ship)) {
            UUID id = shape.entity.getUUID();
            boolean bodyThrough = map.label(floor(shape.tx), floor(shape.ty), floor(shape.tz)) == child;
            if (!bodyThrough && map.contraptionLabels(id) == null) continue;
            for (int i = 0; i < shape.blocks.length; i++) {
                long block = shape.blocks[i].asLong();
                int label = map.contraptionLabel(id, block);
                if (label != child && (label != parent || !bodyThrough)) continue;
                double side = now.side(shape.x(i), shape.y(i), shape.z(i));
                if (label == child && side > IplContraptionShape.BLOCK_RADIUS) {
                    map.setContraptionLabel(id, block, parent);
                } else if (label == parent && side < -IplContraptionShape.BLOCK_RADIUS
                    && now.laterallyInside(shape.x(i), shape.y(i), shape.z(i), IplPieceTracker.BRIDGE_SLACK)) {
                    map.setContraptionLabel(id, block, child);
                }
            }
        }
    }

    private static int floor(double v) {
        return (int) Math.floor(v);
    }

    // ------------------------------------------------------------------ natives

    /** A kinematic contraption entered the scene as native collider {@code id}; it gets labels with the body's next push. */
    public static void onNativeAdded(KinematicContraption contraption, long scene, int id) {
        NATIVE.put(contraption, new NativeEntry(scene, id));
    }

    public static void onNativeRemoved(KinematicContraption contraption) {
        NATIVE.remove(contraption);
    }

    /** Sable places native contraption {@code contraption} at {@code partialTick} of its entity's current tick. */
    public static void onNativePose(KinematicContraption contraption, double partialTick) {
        NativeEntry entry = NATIVE.get(contraption);
        if (entry == null || !(contraption instanceof Entity entity)) return;
        entry.posePartial = Math.min(1.0, partialTick);
        entry.poseTick = entity.tickCount;
    }

    /** Hands the natives the labels of the body's contraptions, when they changed since the last push. */
    static void pushNatives(ServerSubLevel ship, IplPieceMap map) {
        if (!IplContraptions.any() || !IplRapierNatives.contraptionsSupported()) return;
        long revision = map.contraptionRevision();
        for (KinematicContraption contraption : ship.getPlot().getContraptions()) {
            NativeEntry entry = NATIVE.get(contraption);
            if (entry == null || !(contraption instanceof Entity entity)) continue;
            if (entry.map == map && entry.revision == revision) continue;
            entry.map = map;
            entry.revision = revision;
            Long2ByteMap labels = map.contraptionLabels(entity.getUUID());
            int n = labels == null ? 0 : labels.size();
            int[] blocks = new int[n * 3];
            byte[] pieces = new byte[n];
            if (labels != null) {
                int i = 0;
                for (Long2ByteMap.Entry e : labels.long2ByteEntrySet()) {
                    long block = e.getLongKey();
                    blocks[i * 3] = BlockPos.getX(block);
                    blocks[i * 3 + 1] = BlockPos.getY(block);
                    blocks[i * 3 + 2] = BlockPos.getZ(block);
                    pieces[i++] = e.getByteValue();
                }
            }
            IplRapierNatives.setContraptionLabels(entry.scene, entry.id, blocks, pieces);
        }
    }
}
