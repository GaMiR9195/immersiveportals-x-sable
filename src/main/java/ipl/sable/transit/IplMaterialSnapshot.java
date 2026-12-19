package ipl.sable.transit;

import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.ryanhcode.sable.sublevel.plot.PlotChunkHolder;
import ipl.sable.transit.IplTransitSettlement.Bounds;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;

/**
 * Snapshot of all occupied body voxels and active contraption blocks for tick-tail session settlement.
 */
final class IplMaterialSnapshot {
    final int[] counts = new int[IplPieceMap.MAX_PIECE + 1];
    private final LongArrayList[] voxels = new LongArrayList[counts.length];
    private final List<Mounted>[] mounted = newMounted(counts.length);
    private final List<IplContraptionShape> contraptions;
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
        this.contraptions = contraptions;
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
                    int x = i & 15, y = (i >> 4) & 15, z = (i >> 8) & 15;
                    if (section.getBlockState(x, y, z).isAir()) continue;
                    int gx = ox + x, gy = oy + y, gz = oz + z;
                    add(map.label(gx, gy, gz), gx, gy, gz);
                    minX = Math.min(minX, gx); maxX = Math.max(maxX, gx);
                    minY = Math.min(minY, gy); maxY = Math.max(maxY, gy);
                    minZ = Math.min(minZ, gz); maxZ = Math.max(maxZ, gz);
                }
            }
        }
        Bounds all = total == 0 ? null : new Bounds(minX, minY, minZ, maxX + 1.0, maxY + 1.0, maxZ + 1.0);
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
        voxels[label].add(BlockPos.asLong(x, y, z));
        counts[label]++;
        total++;
    }

    int total() { return total; }

    Bounds allBounds() { return bounds; }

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
        counts[to] += counts[from];
        counts[from] = 0;
        voxels[from] = null;
        mounted[from] = null;
        labelBounds[from] = labelBounds[to] = null;
        return true;
    }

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

    boolean occupies(IntPredicate labels, IplPieceMap.Aperture a, double depth, double margin) {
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

    /**
     * True when material sits inside the aperture slab OR a contraption (including its hull holder)
     * bridges across the opening with active blocks on both the parent and child sides. Covers
     * diagonal blades, piston poles, and gapped assemblies where no single block centre sits inside
     * the thin slab on a given tick.
     */
    boolean spansAperture(IntPredicate parentSide, IntPredicate childSide, IplPieceMap.Aperture a,
                          double depth, double margin) {
        if (occupies(l -> parentSide.test(l) || childSide.test(l), a, depth, margin)) return true;
        double lateral = margin + IplContraptionShape.BLOCK_RADIUS;
        for (IplContraptionShape shape : contraptions) {
            Long2ByteMap labels = map.contraptionLabels(shape.entity.getUUID());
            boolean hasParentEntry = false;
            boolean hasChildExit = false;
            double pX = 0, pY = 0, pZ = 0, pS = 0;
            double cX = 0, cY = 0, cZ = 0, cS = 0;

            int holderLabel = map.label((int) Math.floor(shape.tx), (int) Math.floor(shape.ty), (int) Math.floor(shape.tz));
            double hs = a.side(shape.tx, shape.ty, shape.tz);
            if (parentSide.test(holderLabel) && hs >= -depth) {
                hasParentEntry = true;
                pX = shape.tx; pY = shape.ty; pZ = shape.tz; pS = hs;
            } else if (childSide.test(holderLabel) && hs <= depth) {
                hasChildExit = true;
                cX = shape.tx; cY = shape.ty; cZ = shape.tz; cS = hs;
            }

            for (int i = 0; i < shape.blocks.length; i++) {
                int label = shape.label(labels, i);
                double x = shape.x(i), y = shape.y(i), z = shape.z(i);
                double s = a.side(x, y, z);
                if (!hasParentEntry && parentSide.test(label) && s >= -depth) {
                    hasParentEntry = true;
                    pX = x; pY = y; pZ = z; pS = s;
                } else if (!hasChildExit && childSide.test(label) && s <= depth) {
                    hasChildExit = true;
                    cX = x; cY = y; cZ = z; cS = s;
                }
                if (hasParentEntry && hasChildExit) break;
            }

            if (hasParentEntry && hasChildExit) {
                double denom = pS - cS;
                double t = Math.abs(denom) < 1.0e-9 ? 0.5 : Math.max(0.0, Math.min(1.0, pS / denom));
                double ix = pX + (cX - pX) * t;
                double iy = pY + (cY - pY) * t;
                double iz = pZ + (cZ - pZ) * t;
                if (a.laterallyInside(ix, iy, iz, lateral)) return true;
            }
        }
        return false;
    }

    /**
     * Whether {@code parentLabel} still owns material physically sitting on the entry side in front
     * of {@code a} (waiting to enter the portal), preventing premature forward relabelling.
     */
    boolean hasEntrySideMaterialOver(int parentLabel, IplPieceMap.Aperture a, double margin) {
        if (counts[parentLabel] == 0) return false;
        double lateral = margin + IplContraptionShape.BLOCK_RADIUS;
        LongArrayList blocks = voxels[parentLabel];
        for (int i = 0; blocks != null && i < blocks.size(); i++) {
            long block = blocks.getLong(i);
            double cx = BlockPos.getX(block) + 0.5, cy = BlockPos.getY(block) + 0.5, cz = BlockPos.getZ(block) + 0.5;
            if (a.side(cx, cy, cz) >= 0.0 && a.laterallyInside(cx, cy, cz, lateral)) return true;
        }
        List<Mounted> parts = mounted[parentLabel];
        if (parts != null) {
            for (Mounted m : parts) {
                double cx = m.shape.x(m.block), cy = m.shape.y(m.block), cz = m.shape.z(m.block);
                if (a.side(cx, cy, cz) >= 0.0) {
                    if (a.laterallyInside(cx, cy, cz, lateral)) return true;
                    // A rotating contraption whose block is still on the entry side within its sweep sphere
                    // of the opening must cross through its own sweep, never be pulled ahead early.
                    double[] b = m.shape.bounds();
                    if (IplTransitSettlement.over(new Bounds(b[0], b[1], b[2], b[3], b[4], b[5]), a, margin)) {
                        return true;
                    }
                }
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

    private static Bounds blockBounds(IplContraptionShape shape, int i) {
        double[] e = shape.blockExtent();
        double x = shape.x(i), y = shape.y(i), z = shape.z(i);
        return new Bounds(x - e[0], y - e[1], z - e[2], x + e[0], y + e[1], z + e[2]);
    }

    @Nullable
    private static Bounds union(@Nullable Bounds a, Bounds b) {
        return a == null ? b : IplTransitSettlement.union(a, b);
    }

    Bounds boundsIn(Pose3dc pose, Pose3dc reference) {
        return transform(allBounds(), pose, reference);
    }

    Bounds boundsIn(int label, Pose3dc pose, Pose3dc reference) {
        if (counts[label] == 0) return null;
        Bounds b = labelBounds[label];
        if (b == null) {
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
            if (blocks != null && !blocks.isEmpty()) b = new Bounds(minX, minY, minZ, maxX + 1.0, maxY + 1.0, maxZ + 1.0);
            List<Mounted> parts = mounted[label];
            if (parts != null) for (Mounted m : parts) b = union(b, blockBounds(m.shape, m.block));
            labelBounds[label] = b;
        }
        return transform(b, pose, reference);
    }

    private static Bounds transform(Bounds b, Pose3dc pose, Pose3dc reference) {
        if (b == null) return null;
        if (pose == reference) return b;
        double minX = Double.POSITIVE_INFINITY, minY = minX, minZ = minX;
        double maxX = Double.NEGATIVE_INFINITY, maxY = maxX, maxZ = maxX;
        Vector3d p = new Vector3d();
        for (int i = 0; i < 8; i++) {
            pose.transformPosition(p.set((i & 1) == 0 ? b.minX() : b.maxX(),
                (i & 2) == 0 ? b.minY() : b.maxY(), (i & 4) == 0 ? b.minZ() : b.maxZ()));
            reference.transformPositionInverse(p);
            minX = Math.min(minX, p.x); maxX = Math.max(maxX, p.x);
            minY = Math.min(minY, p.y); maxY = Math.max(maxY, p.y);
            minZ = Math.min(minZ, p.z); maxZ = Math.max(maxZ, p.z);
        }
        return new Bounds(minX, minY, minZ, maxX, maxY, maxZ);
    }
}
