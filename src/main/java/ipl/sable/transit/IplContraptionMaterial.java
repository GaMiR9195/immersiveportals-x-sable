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
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;

/**
 * Server-side material tracking for kinematic contraptions mounted on sub-levels.
 *
 * <p>Active contraption blocks participate in piece tracking by the exact same rules as sub-level
 * voxels: labels live in {@link IplPieceMap}, change only when block centres sweep across a finite
 * portal aperture along their observed rotational arc, pre-arm sessions on contact, and hold flips
 * until every rotated block corner clears the aperture plane.
 */
public final class IplContraptionMaterial {

    private static final class NativeEntry {
        final long scene;
        final int id;
        @Nullable IplPieceMap map;
        long revision = -1;
        @Nullable IplContraptionShape liveShape;

        NativeEntry(long scene, int id) {
            this.scene = scene;
            this.id = id;
        }
    }

    record Crossing(UUID contraption, long block, double time, boolean forward) {}

    private static final Map<KinematicContraption, NativeEntry> NATIVE = new WeakHashMap<>();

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
        NativeEntry entry = NATIVE.get(contraption);
        if (entry != null && entry.liveShape != null) {
            return entry.liveShape;
        }
        IplContraptionShape fallback = IplContraptions.shape(entity, 1.0f);
        if (entry != null) {
            entry.liveShape = fallback;
        }
        return fallback;
    }

    static void extendBounds(ServerSubLevel ship, double[] box) {
        for (double[] b : reaches(ship)) {
            for (int i = 0; i < 3; i++) {
                box[i] = Math.min(box[i], b[i]);
                box[i + 3] = Math.max(box[i + 3], b[i + 3]);
            }
        }
    }

    public static BoundingBox3d worldBounds(ServerSubLevel ship) {
        BoundingBox3d out = new BoundingBox3d(ship.boundingBox());
        for (double[] b : reaches(ship)) {
            out.expandTo(new BoundingBox3d(b[0], b[1], b[2], b[3], b[4], b[5]).transform(ship.logicalPose()));
        }
        return out;
    }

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

    // ------------------------------------------------------------------ piece labels & sweeps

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

    static List<Crossing> crossings(ServerSubLevel ship, IplPieceMap map, int parent, int child,
                                    IplPieceMap.Aperture before, IplPieceMap.Aperture now,
                                    double from, double to, double backwardMargin) {
        List<Crossing> out = null;
        for (IplContraptionShape shape : shapes(ship)) {
            UUID id = shape.entity.getUUID();
            double[] sampled = map.contraptionFrame(id);
            Long2ByteMap labels = map.contraptionLabels(id);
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

    static final int BRIDGING = 1;
    static final int CUT = 2;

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
                double cx = shape.blocks[i].getX() + 0.5;
                double cy = shape.blocks[i].getY() + 0.5;
                double cz = shape.blocks[i].getZ() + 0.5;
                double side = local.side(cx, cy, cz);
                if (onChildSide ? side >= 0.0 : side < 0.0) continue;
                if (Math.abs(side) <= near && side > -(reach + IplPieceTracker.HELD_SLACK)
                    && local.laterallyInside(cx, cy, cz, IplContraptionShape.BLOCK_RADIUS)) {
                    out |= CUT;
                }
                double preArm = !onChildSide && child < 0 ? IplPieceTracker.PRE_ARM : IplPieceTracker.HELD_SLACK;
                if (Math.abs(side) <= reach + preArm
                    && local.laterallyInside(cx, cy, cz, IplPieceTracker.BRIDGE_SLACK)) {
                    out |= BRIDGING;
                }
            }
        }
        return out;
    }

    static void tally(ServerSubLevel ship, IplPieceMap map, int[] totals) {
        for (IplContraptionShape shape : shapes(ship)) {
            Long2ByteMap labels = map.contraptionLabels(shape.entity.getUUID());
            for (int i = 0; i < shape.blocks.length; i++) totals[shape.label(labels, i)]++;
        }
    }

    static void sampled(ServerSubLevel ship, IplPieceMap map) {
        for (IplContraptionShape shape : shapes(ship)) {
            map.setContraptionFrame(shape.entity.getUUID(), shape.frame);
        }
    }

    // ------------------------------------------------------------------ native synchronization

    public static void onNativeAdded(KinematicContraption contraption, long scene, int id) {
        NativeEntry entry = new NativeEntry(scene, id);
        if (contraption instanceof Entity entity && !entity.isRemoved()) {
            entry.liveShape = IplContraptions.shape(entity, 1.0f);
        }
        NATIVE.put(contraption, entry);
    }

    public static void onNativeRemoved(KinematicContraption contraption) {
        NATIVE.remove(contraption);
    }

    /** Captures the exact contraption pose and rotational state uploaded to Rapier for this substep. */
    public static void onNativePose(KinematicContraption contraption, double partialTick) {
        if (!(contraption instanceof Entity entity) || entity.isRemoved()) return;
        float clamped = (float) Math.max(0.0, Math.min(1.0, partialTick));
        NativeEntry entry = NATIVE.get(contraption);
        if (entry != null) {
            entry.liveShape = IplContraptions.shape(entity, clamped);
        } else {
            IplContraptions.recordPoseSample(entity, clamped);
        }
    }

    static void invalidateNatives(ServerSubLevel ship) {
        for (KinematicContraption contraption : ship.getPlot().getContraptions()) {
            NativeEntry entry = NATIVE.get(contraption);
            if (entry != null) {
                entry.map = null;
                entry.revision = -1;
            }
        }
    }

    static void pushNatives(ServerSubLevel ship, IplPieceMap map, boolean forceFull) {
        if (!IplContraptions.any() || !IplRapierNatives.contraptionsSupported()) return;
        long revision = map.contraptionRevision();
        for (KinematicContraption contraption : ship.getPlot().getContraptions()) {
            NativeEntry entry = NATIVE.get(contraption);
            if (entry == null || !(contraption instanceof Entity entity)) continue;
            if (!forceFull && entry.map == map && entry.revision == revision) continue;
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
