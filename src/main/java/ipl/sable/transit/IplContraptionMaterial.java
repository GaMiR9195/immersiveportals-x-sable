package ipl.sable.transit;

import dev.ryanhcode.sable.api.sublevel.KinematicContraption;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import ipl.sable.natives.IplRapierNatives;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.function.IntPredicate;

/**
 * Server side of contraptions on straddling bodies ({@link IplContraptionShape}). Their blocks are
 * material of the body like its voxels: they carry piece labels in the body's map, change piece
 * when their centre passes an aperture rectangle (the crossings are applied with the voxels'
 * ones, in time order), open the sessions they enter, hold the sessions they are in or swing
 * into, and the body flips only once they are through too. The natives clip contraption contacts
 * by the same labels.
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
     * dimension (the entity keeps its UUID).
     */
    static void seed(ServerSubLevel ship, IplPieceMap map) {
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
     * rectangle, like the voxels' bridge slack). Blocks move from where the last sample saw them,
     * a turning part along its arc.
     */
    static List<Crossing> crossings(ServerSubLevel ship, IplPieceMap map, int parent, int child,
                                    IplPieceMap.Aperture before, IplPieceMap.Aperture now,
                                    double from, double to, double backwardMargin) {
        List<Crossing> out = null;
        for (IplContraptionShape shape : shapes(ship)) {
            UUID id = shape.entity.getUUID();
            double[] sampled = map.contraptionFrame(id);
            if (sampled == null) continue;
            Long2ByteMap labels = map.contraptionLabels(id);
            IplContraptionShape.Motion motion = null;
            for (int i = 0; i < shape.blocks.length; i++) {
                int label = shape.label(labels, i);
                boolean forward = label == parent;
                if (!forward && (child < 0 || label != child)) continue;
                if (motion == null) motion = shape.motionSince(sampled);
                double t = shape.crossing(before, now, motion, from, to, i, forward,
                    forward ? 0.0 : backwardMargin);
                if (Double.isNaN(t)) continue;
                if (out == null) out = new ArrayList<>(4);
                out.add(new Crossing(id, shape.blocks[i].asLong(), t, forward));
            }
        }
        return out == null ? List.of() : out;
    }

    /** End of a sample of the body: its labels are made for where the contraptions stand now. */
    static void sampled(ServerSubLevel ship, IplPieceMap map) {
        for (IplContraptionShape shape : shapes(ship)) map.setContraptionFrame(shape.entity.getUUID(), shape.frame);
    }

    /**
     * A block of piece {@code node} lies across {@code now} (plot frame of that piece) with its
     * centre in front: the session must open, like for a body voxel touching the aperture.
     */
    static boolean entering(ServerSubLevel ship, IplPieceMap map, int node, IplPieceMap.Aperture now) {
        for (IplContraptionShape shape : shapes(ship)) {
            if (shape.entering(now, map.contraptionLabels(shape.entity.getUUID()), node)) return true;
        }
        return false;
    }

    /** Pieces some contraption of the body holds open over {@code edges} ({@link IplContraptionShape#held}). */
    static BitSet held(ServerSubLevel ship, IplPieceMap map, IplPieceMap.Edge[] edges) {
        BitSet out = new BitSet();
        for (IplContraptionShape shape : shapes(ship)) {
            out.or(shape.held(edges, map.contraptionLabels(shape.entity.getUUID())));
        }
        return out;
    }

    /**
     * A contraption ends its crossing with its body, in the same flip, and holds it like the body's
     * voxels do ({@code Watch.cut}): while a block of the flipping subtree still lies across the
     * plane of {@code entrance} over its rectangle (its rest still in front), and while a block
     * outside it has not passed that plane yet, so nothing is cut off at the flip and no block ends
     * up inside the terrain behind the exit. A block that went past the plane beside the frame keeps
     * no ship waiting; it flips too.
     */
    static boolean holdsFlip(ServerSubLevel ship, IplPieceMap map, IntPredicate inFlippingSubtree,
                             IplPieceMap.Aperture entrance) {
        for (IplContraptionShape shape : shapes(ship)) {
            Long2ByteMap labels = map.contraptionLabels(shape.entity.getUUID());
            for (int i = 0; i < shape.blocks.length; i++) {
                double x = shape.x(i), y = shape.y(i), z = shape.z(i);
                double side = entrance.side(x, y, z);
                if (side < -IplContraptionShape.BLOCK_RADIUS) continue;
                if (!inFlippingSubtree.test(shape.label(labels, i))
                    || entrance.laterallyInside(x, y, z, IplContraptionShape.BLOCK_RADIUS)) return true;
            }
        }
        return false;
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
