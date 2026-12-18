package ipl.sable.transit;

import org.jetbrains.annotations.Nullable;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import java.util.ArrayList;
import java.util.List;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.ryanhcode.sable.sublevel.plot.PlotChunkHolder;
import ipl.sable.transit.IplTransitSettlement.Bounds;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import org.joml.Vector3d;

/**
 * Occupied material only (including implicit native sections), captured once for tick-tail
 * settlement: the body's voxels and the blocks of its contraptions where they stand now, each in
 * the piece of its label. Both move between pieces, hold apertures and bound the body alike.
 */
final class IplMaterialSnapshot {
    final int[] counts = new int[IplPieceMap.MAX_PIECE + 1];
    private final LongArrayList[] voxels = new LongArrayList[counts.length];
    /** Contraption blocks per label, as (shape, block index) pairs. */
    private final List<Mounted>[] mounted = newMounted(counts.length);
    private final Bounds[] labelBounds = new Bounds[counts.length];
    private final IplPieceMap map;
    private final Bounds bounds;
    private int total;

    private record Mounted(IplContraptionShape shape, int block) {
        long key() {
            return shape.blocks[block].asLong();
        }
    }

    @SuppressWarnings("unchecked")
    private static List<Mounted>[] newMounted(int n) {
        return (List<Mounted>[]) new List[n];
    }

    IplMaterialSnapshot(LevelPlot plot, IplPieceMap map, List<IplContraptionShape> contraptions) {
        this.map = map;
        int minX = Integer.MAX_VALUE, minY = minX, minZ = minX;
        int maxX = Integer.MIN_VALUE, maxY = maxX, maxZ = maxX;
        for (PlotChunkHolder holder : plot.getLoadedChunks()) {
            LevelChunk chunk = holder.getChunk();
            if (chunk == null) continue;
            int ox = chunk.getPos().x << 4, oz = chunk.getPos().z << 4;
            LevelChunkSection[] sections = chunk.getSections();
            for (int sy = 0; sy < sections.length; sy++) {
                LevelChunkSection section = sections[sy];
                if (section.hasOnlyAir()) continue;
                int oy = chunk.getSectionYFromSectionIndex(sy) << 4;
                for (int i = 0; i < IplPieceMap.SECTION_VOLUME; i++) {
                    int x = i & 15, y = i >> 4 & 15, z = i >> 8 & 15;
                    if (section.getBlockState(x,y,z).isAir()) continue;
                    int gx = ox+x, gy = oy+y, gz = oz+z;
                    add(map.label(gx, gy, gz), gx, gy, gz);
                    minX = Math.min(minX, gx); maxX = Math.max(maxX, gx);
                    minY = Math.min(minY, gy); maxY = Math.max(maxY, gy);
                    minZ = Math.min(minZ, gz); maxZ = Math.max(maxZ, gz);
                }
            }
        }
        Bounds all = total == 0 ? null : new Bounds(minX,minY,minZ,maxX+1.0,maxY+1.0,maxZ+1.0);
        for (IplContraptionShape shape : contraptions) {
            Long2ByteMap labels = map.contraptionLabels(shape.entity.getUUID());
            for (int i = 0; i < shape.blocks.length; i++) {
                int label = shape.label(labels, i);
                if (mounted[label] == null) mounted[label] = new ArrayList<>();
                mounted[label].add(new Mounted(shape, i));
                counts[label]++;
                total++;
                all = union(all, blockBounds(shape, i));
            }
        }
        bounds = all;
    }

    private void add(int label, int x, int y, int z) {
        if (voxels[label] == null) voxels[label] = new LongArrayList();
        voxels[label].add(BlockPos.asLong(x,y,z));
        counts[label]++;
        total++;
    }

    int total() { return total; }

    Bounds allBounds() { return bounds; }

    /** Moves actual blocks, not the 4096 air cells of an allocated label section. */
    boolean move(int from, int to) {
        if (from == to || counts[from] == 0) return false;
        LongArrayList source = voxels[from];
        if (source != null) {
            if (voxels[to] == null) voxels[to] = new LongArrayList(source.size());
            for (int i = 0; i < source.size(); i++) {
                long p = source.getLong(i);
                map.setLabel(BlockPos.getX(p), BlockPos.getY(p), BlockPos.getZ(p), to);
            }
            voxels[to].addAll(source);
        }
        List<Mounted> blocks = mounted[from];
        if (blocks != null) {
            if (mounted[to] == null) mounted[to] = new ArrayList<>(blocks.size());
            for (Mounted m : blocks) map.setContraptionLabel(m.shape.entity.getUUID(), m.key(), to);
            mounted[to].addAll(blocks);
        }
        counts[to] += counts[from]; counts[from] = 0;
        voxels[from] = null;
        mounted[from] = null;
        labelBounds[from] = labelBounds[to] = null;
        return true;
    }

    /** Assigns a completed whole body; the destination map can belong to a newly tracked mate. */
    boolean assign(int target, IplPieceMap destination) {
        boolean changed = false;
        for (int label = 0; label < counts.length; label++) {
            if (label == target || counts[label] == 0) continue;
            LongArrayList source = voxels[label];
            for (int i = 0; source != null && i < source.size(); i++) {
                long p = source.getLong(i);
                destination.setLabel(BlockPos.getX(p), BlockPos.getY(p), BlockPos.getZ(p), target);
            }
            List<Mounted> blocks = mounted[label];
            if (blocks != null) {
                for (Mounted m : blocks) destination.setContraptionLabel(m.shape.entity.getUUID(), m.key(), target);
            }
            changed = true;
        }
        return changed;
    }

    /**
     * Whether any block of a label accepted by {@code labels} has its centre in the slab of
     * aperture {@code a} (plot frame): within {@code depth} of the plane and inside the
     * rectangle grown by {@code margin}. A connected body that is really split by a portal
     * always has material there; one whose two parts meet only around the frame has none.
     */
    boolean occupies(java.util.function.IntPredicate labels, IplPieceMap.Aperture a, double depth, double margin) {
        for (int label = 0; label < counts.length; label++) {
            if (counts[label] == 0 || !labels.test(label)) continue;
            LongArrayList blocks = voxels[label];
            for (int i = 0; blocks != null && i < blocks.size(); i++) {
                long block = blocks.getLong(i);
                if (inSlab(a, BlockPos.getX(block) + 0.5, BlockPos.getY(block) + 0.5, BlockPos.getZ(block) + 0.5,
                    depth, margin)) return true;
            }
            List<Mounted> parts = mounted[label];
            if (parts == null) continue;
            for (Mounted m : parts) {
                if (inSlab(a, m.shape.x(m.block), m.shape.y(m.block), m.shape.z(m.block), depth, margin)) return true;
            }
        }
        return false;
    }

    private static boolean inSlab(IplPieceMap.Aperture a, double x, double y, double z, double depth, double margin) {
        double dx = x - a.ox(), dy = y - a.oy(), dz = z - a.oz();
        return Math.abs(dx * a.nx() + dy * a.ny() + dz * a.nz()) <= depth
            && Math.abs(dx * a.wx() + dy * a.wy() + dz * a.wz()) <= a.halfW() + margin
            && Math.abs(dx * a.hx() + dy * a.hy() + dz * a.hz()) <= a.halfH() + margin;
    }

    /** Plot box of block {@code i} of {@code shape} where it stands. */
    private static Bounds blockBounds(IplContraptionShape shape, int i) {
        double[] e = shape.blockExtent();
        double x = shape.x(i), y = shape.y(i), z = shape.z(i);
        return new Bounds(x - e[0], y - e[1], z - e[2], x + e[0], y + e[1], z + e[2]);
    }

    @Nullable
    private static Bounds union(@Nullable Bounds a, Bounds b) {
        return a == null ? b : IplTransitSettlement.union(a, b);
    }

    /** All members share a rigid parent mapping, so this group envelope is reusable for every path. */
    Bounds boundsIn(Pose3dc pose, Pose3dc reference) {
        return transform(allBounds(), pose, reference);
    }

    /** Tight bounds of this label's actual blocks, never the whole plot or an empty group image. */
    Bounds boundsIn(int label, Pose3dc pose, Pose3dc reference) {
        if (counts[label] == 0) return null;
        Bounds bounds = labelBounds[label];
        if (bounds == null) {
            int minX = Integer.MAX_VALUE, minY = minX, minZ = minX;
            int maxX = Integer.MIN_VALUE, maxY = maxX, maxZ = maxX;
            LongArrayList blocks = voxels[label];
            for (int i = 0; blocks != null && i < blocks.size(); i++) {
                long block = blocks.getLong(i);
                int x = BlockPos.getX(block), y = BlockPos.getY(block), z = BlockPos.getZ(block);
                minX = Math.min(minX, x); maxX = Math.max(maxX, x);
                minY = Math.min(minY, y); maxY = Math.max(maxY, y);
                minZ = Math.min(minZ, z); maxZ = Math.max(maxZ, z);
            }
            if (blocks != null && !blocks.isEmpty()) bounds = new Bounds(minX,minY,minZ,maxX+1.0,maxY+1.0,maxZ+1.0);
            List<Mounted> parts = mounted[label];
            if (parts != null) for (Mounted m : parts) bounds = union(bounds, blockBounds(m.shape, m.block));
            labelBounds[label] = bounds;
        }
        return transform(bounds, pose, reference);
    }

    private static Bounds transform(Bounds b, Pose3dc pose, Pose3dc reference) {
        if (b == null) return null;
        if (pose == reference) return b;
        double minX = Double.POSITIVE_INFINITY, minY = minX, minZ = minX;
        double maxX = Double.NEGATIVE_INFINITY, maxY = maxX, maxZ = maxX;
        Vector3d p = new Vector3d();
        for (int i = 0; i < 8; i++) {
            pose.transformPosition(p.set((i&1)==0 ? b.minX() : b.maxX(),
                (i&2)==0 ? b.minY() : b.maxY(), (i&4)==0 ? b.minZ() : b.maxZ()));
            reference.transformPositionInverse(p);
            minX = Math.min(minX, p.x); maxX = Math.max(maxX, p.x);
            minY = Math.min(minY, p.y); maxY = Math.max(maxY, p.y);
            minZ = Math.min(minZ, p.z); maxZ = Math.max(maxZ, p.z);
        }
        return new Bounds(minX,minY,minZ,maxX,maxY,maxZ);
    }
}
