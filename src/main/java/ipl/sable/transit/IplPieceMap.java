package ipl.sable.transit;

import dev.ryanhcode.sable.companion.math.Pose3dc;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteMaps;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.core.SectionPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import qouteall.imm_ptl.core.portal.Portal;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.IntUnaryOperator;

/**
 * Which piece every bit of a sub-level's material belongs to (README, section 2).
 *
 * <p>A piece is a node of the body's session tree: {@link #NATIVE} is the body in its own
 * level, every straddle session owns one id ({@code 1..255}) for the part of the body that
 * went through its portal. Membership is a property of the material, not of the current
 * geometry: a plot voxel keeps the id it was given when its centre crossed an aperture
 * (front to back inside the rectangle: into the child piece, back to front: back to the
 * parent), and material that passes a portal plane BESIDE the frame keeps its piece.
 *
 * <p>The authoritative label sample also records each finite aperture in plot coordinates.
 * Between that sample and a displayed/solver pose, centre crossings are transported through
 * the observed rectangles in time order. Only voxels actually touching an aperture are cut
 * by its current plane. No predicted motion slab can reassign material outside the doorway.
 *
 * <p>The same map and the same {@link #classify rule} drive the natives' contact clipping,
 * raycasts, entity frames and rendering, on the server and on the client.
 *
 * <p>Blocks of the contraptions mounted on the body carry labels too, by contraption UUID and
 * contraption-local block position ({@link #contraptionLabels}). Like voxel labels they are
 * history: a block changes piece only when its centre passes an aperture rectangle. Each
 * contraption keeps the frame it stood in when its labels were made ({@link #contraptionFrame}),
 * the start of the crossings its blocks make until the next labels.
 */
public final class IplPieceMap {

    public static final int NATIVE = 0;
    public static final int MAX_PIECE = 255;
    public static final int SECTION_VOLUME = 4096;
    private static final Edge[] NO_EDGES = new Edge[0];

    private final Long2ObjectOpenHashMap<byte[]> sections = new Long2ObjectOpenHashMap<>();
    private final LongOpenHashSet dirty = new LongOpenHashSet();
    /** Labelled voxels per piece; {@link #NATIVE} counts only voxels inside labelled sections. */
    private final int[] counts = new int[MAX_PIECE + 1];
    private long revision;
    private volatile Edge[] edges = NO_EDGES;
    private static final long[] ONLY_NATIVE = {1L, 0L, 0L, 0L};
    private final Long2ObjectOpenHashMap<long[]> presentCache = new Long2ObjectOpenHashMap<>();
    private long presentRevision = -1;
    /** Non-native labels of contraption blocks; a present (even empty) entry is a known contraption. */
    private final Map<UUID, Long2ByteOpenHashMap> contraptions = new HashMap<>();
    private final Set<UUID> dirtyContraptions = new HashSet<>();
    private long contraptionRevision;
    /** Label-time local-to-plot frame of each contraption: origin, then the images of the unit axes. */
    private final Map<UUID, double[]> contraptionFrames = new HashMap<>();
    private boolean framesMoved;

    /** Index of a plot voxel inside its section: {@code x | y << 4 | z << 8} (vanilla compile order). */
    public static int index(int x, int y, int z) {
        return (x & 15) | (y & 15) << 4 | (z & 15) << 8;
    }

    public static long sectionKey(int x, int y, int z) {
        return SectionPos.asLong(x >> 4, y >> 4, z >> 4);
    }

    public int label(int x, int y, int z) {
        byte[] s = sections.get(sectionKey(x, y, z));
        return s == null ? NATIVE : s[index(x, y, z)] & 0xFF;
    }

    /** Labels of the section with {@link SectionPos#asLong} key {@code key}; null = all native. */
    @Nullable
    public byte[] section(long key) {
        return sections.get(key);
    }

    public LongSet sectionKeys() {
        return sections.keySet();
    }

    /** Whether everything is native: no labelled section and no contraption block out of the native piece. */
    public boolean isEmpty() {
        if (!sections.isEmpty()) return false;
        for (Long2ByteOpenHashMap labels : contraptions.values()) if (!labels.isEmpty()) return false;
        return true;
    }

    /** Whether any stored voxel centre carries {@code piece}; geometrically split material is separate. */
    public boolean has(int piece) {
        return piece >= 0 && piece <= MAX_PIECE && counts[piece] > 0;
    }

    public void setLabel(int x, int y, int z, int piece) {
        long key = sectionKey(x, y, z);
        byte[] s = sections.get(key);
        if (s == null) {
            if (piece == NATIVE) return;
            s = new byte[SECTION_VOLUME];
            sections.put(key, s);
            counts[NATIVE] += SECTION_VOLUME;
        }
        int i = index(x, y, z);
        int old = s[i] & 0xFF;
        if (old == piece) return;
        s[i] = (byte) piece;
        counts[old]--;
        counts[piece]++;
        dirty.add(key);
        revision++;
    }

    /**
     * Applies {@code f} to every stored label (re-rooting after a flip, ending pieces).
     * {@code f(NATIVE)} must be {@link #NATIVE}: sections without labels are not visited.
     */
    public void relabel(IntUnaryOperator f) {
        var it = sections.long2ObjectEntrySet().fastIterator();
        while (it.hasNext()) {
            Long2ObjectMap.Entry<byte[]> e = it.next();
            byte[] s = e.getValue();
            boolean changed = false;
            boolean any = false;
            for (int i = 0; i < SECTION_VOLUME; i++) {
                int old = s[i] & 0xFF;
                int now = f.applyAsInt(old);
                if (now != old) {
                    s[i] = (byte) now;
                    counts[old]--;
                    counts[now]++;
                    changed = true;
                }
                any |= now != NATIVE;
            }
            if (changed) {
                dirty.add(e.getLongKey());
                revision++;
            }
            if (!any) {
                it.remove();
                counts[NATIVE] -= SECTION_VOLUME;
            }
        }
        relabelContraptions(f);
    }

    /** Moves every label by whole sections (the plot of a body moved to another slot). */
    public void translate(int dsx, int dsz) {
        if (dsx == 0 && dsz == 0) return;
        Long2ObjectOpenHashMap<byte[]> moved = new Long2ObjectOpenHashMap<>(sections.size());
        var it = sections.long2ObjectEntrySet().fastIterator();
        while (it.hasNext()) {
            Long2ObjectMap.Entry<byte[]> e = it.next();
            long key = e.getLongKey();
            moved.put(SectionPos.asLong(SectionPos.x(key) + dsx, SectionPos.y(key), SectionPos.z(key) + dsz), e.getValue());
        }
        dirty.addAll(sections.keySet());
        sections.clear();
        sections.putAll(moved);
        dirty.addAll(sections.keySet());
        Edge[] shifted = new Edge[edges.length];
        for (int i = 0; i < shifted.length; i++) {
            Edge e = edges[i];
            shifted[i] = new Edge(e.parent, e.child, e.aperture.shift(dsx * 16.0, dsz * 16.0),
                e.reference.shift(dsx * 16.0, dsz * 16.0));
        }
        setEdges(shifted);
        contraptionFrames.replaceAll((id, frame) -> shiftFrame(frame, dsx * 16.0, dsz * 16.0));
        framesMoved = true;
        revision++;
    }

    /** Translates a contraption frame (origin and optional rotation pivot) in plot X/Z. */
    @Nullable
    public static double[] shiftFrame(@Nullable double[] frame, double dx, double dz) {
        if (frame == null || (dx == 0.0 && dz == 0.0)) return frame;
        double[] out = frame.clone();
        out[0] += dx;
        out[2] += dz;
        if (out.length >= 15) {
            out[12] += dx;
            out[14] += dz;
        }
        return out;
    }

    /** Drops every label; contraption frames stay, the start of the next sweep. */
    public void clear() {
        dirty.addAll(sections.keySet());
        sections.clear();
        for (Map.Entry<UUID, Long2ByteOpenHashMap> entry : contraptions.entrySet()) {
            if (!entry.getValue().isEmpty()) contraptionChanged(entry.getKey());
        }
        contraptions.clear();
        Arrays.fill(counts, 0);
        setEdges(NO_EDGES);
        revision++;
    }

    private void tally(@Nullable byte[] s, int sign) {
        if (s == null) return;
        for (int i = 0; i < SECTION_VOLUME; i++) counts[s[i] & 0xFF] += sign;
    }

    /** Bumped by every label change (render plans and caches key on it). */
    public long revision() {
        return revision;
    }

    /** Labels present in one section as a 256-bit set (render planning); cached per revision. */
    public long[] present(long key) {
        if (presentRevision != revision) {
            presentCache.clear();
            presentRevision = revision;
        }
        long[] bits = presentCache.get(key);
        if (bits == null) {
            byte[] section = sections.get(key);
            if (section == null) return ONLY_NATIVE;
            bits = new long[4];
            for (byte b : section) {
                int l = b & 0xFF;
                bits[l >>> 6] |= 1L << (l & 63);
            }
            presentCache.put(key, bits);
        }
        return bits;
    }

    public static boolean contains(long[] present, int label) {
        return label >= 0 && label <= MAX_PIECE && (present[label >>> 6] & 1L << (label & 63)) != 0;
    }

    /** Whether {@code present} holds exactly one label. */
    public static int single(long[] present) {
        int found = -1;
        for (int w = 0; w < 4; w++) {
            long bits = present[w];
            if (bits == 0) continue;
            if (found >= 0 || Long.bitCount(bits) > 1) return -1;
            found = w * 64 + Long.numberOfTrailingZeros(bits);
        }
        return found;
    }

    /** Sections changed since the last call (natives and network deltas), then forgets them. */
    public long[] drainDirty() {
        long[] out = dirty.toLongArray();
        dirty.clear();
        return out;
    }

    // ------------------------------------------------------------------ contraption blocks

    public boolean knowsContraption(UUID id) {
        return contraptions.containsKey(id);
    }

    /** Forgets the labels and frames of every contraption not in {@code present}. */
    public void retainContraptions(Set<UUID> present) {
        var it = contraptions.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, Long2ByteOpenHashMap> entry = it.next();
            if (present.contains(entry.getKey())) continue;
            it.remove();
            contraptionChanged(entry.getKey());
        }
        if (contraptionFrames.keySet().retainAll(present)) framesMoved = true;
    }

    /** Starts labelling the blocks of contraption {@code id}, every block in piece {@code piece}. */
    public void addContraption(UUID id, long[] blocks, int piece) {
        Long2ByteOpenHashMap labels = new Long2ByteOpenHashMap();
        contraptions.put(id, labels);
        if (piece == NATIVE) return;
        for (long block : blocks) labels.put(block, (byte) piece);
        contraptionChanged(id);
    }

    /** Non-native labels of contraption {@code id} by local block position (read-only); null when all native. */
    @Nullable
    public Long2ByteMap contraptionLabels(UUID id) {
        Long2ByteOpenHashMap labels = contraptions.get(id);
        return labels == null || labels.isEmpty() ? null : Long2ByteMaps.unmodifiable(labels);
    }

    public int contraptionLabel(UUID id, long block) {
        Long2ByteOpenHashMap labels = contraptions.get(id);
        return labels == null ? NATIVE : labels.get(block) & 0xFF;
    }

    public void setContraptionLabel(UUID id, long block, int piece) {
        Long2ByteOpenHashMap labels = contraptions.get(id);
        if (labels == null || (labels.get(block) & 0xFF) == piece) return;
        if (piece == NATIVE) labels.remove(block);
        else labels.put(block, (byte) piece);
        contraptionChanged(id);
    }

    /** Frame of contraption {@code id} when its labels were made, or null before its first sample. */
    @Nullable
    public double[] contraptionFrame(UUID id) {
        return contraptionFrames.get(id);
    }

    public void setContraptionFrame(UUID id, double[] frame) {
        if (!Arrays.equals(contraptionFrames.put(id, frame), frame)) framesMoved = true;
    }

    /** Whether a contraption frame changed since the last call. */
    public boolean drainMovedFrames() {
        boolean moved = framesMoved;
        framesMoved = false;
        return moved;
    }

    /** Bumped by every contraption label change. */
    public long contraptionRevision() {
        return contraptionRevision;
    }

    /** Contraptions whose labels changed since the last call (network deltas), then forgets them. */
    public Set<UUID> drainDirtyContraptions() {
        if (dirtyContraptions.isEmpty()) return Set.of();
        Set<UUID> out = new HashSet<>(dirtyContraptions);
        dirtyContraptions.clear();
        return out;
    }

    private void contraptionChanged(UUID id) {
        dirtyContraptions.add(id);
        contraptionRevision++;
    }

    private void relabelContraptions(IntUnaryOperator f) {
        for (Map.Entry<UUID, Long2ByteOpenHashMap> entry : contraptions.entrySet()) {
            boolean changed = false;
            var it = entry.getValue().long2ByteEntrySet().fastIterator();
            while (it.hasNext()) {
                Long2ByteMap.Entry e = it.next();
                int old = e.getByteValue() & 0xFF;
                int now = f.applyAsInt(old);
                if (now == old) continue;
                changed = true;
                if (now == NATIVE) it.remove();
                else e.setValue((byte) now);
            }
            if (changed) contraptionChanged(entry.getKey());
        }
    }

    public void setEdges(Edge[] edges) {
        this.edges = edges.length == 0 ? NO_EDGES : edges;
    }

    public Edge[] edges() {
        return edges;
    }

    /** Live edge, including its authoritative label-time aperture, or null. */
    @Nullable
    public Edge edge(int parent, int child) {
        for (Edge e : edges) if (e.parent == parent && e.child == child) return e;
        return null;
    }

    public Aperture reference(int parent, int child, Aperture fallback) {
        Edge edge = edge(parent, child);
        return edge == null ? fallback : edge.aperture;
    }

    // ------------------------------------------------------------------ classification

    /** The piece of a body point in plot coordinates (see the class comment). */
    public int classify(double x, double y, double z) {
        return classify(edges, x, y, z);
    }

    /** Exact observed-sweep rule shared with the native contact classifier. */
    public int classify(Edge[] edges, double x, double y, double z) {
        return classify(edges, label((int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z)), x, y, z);
    }

    /** {@link #classify(Edge[], double, double, double)} of a point whose voxel carries {@code label}. */
    public static int classify(Edge[] edges, int label, double x, double y, double z) {
        int vx = (int) Math.floor(x), vy = (int) Math.floor(y), vz = (int) Math.floor(z);
        int piece = voxelLabel(edges, vx, vy, vz, label);
        double cx = vx + 0.5, cy = vy + 0.5, cz = vz + 0.5;
        for (Edge edge : edges) {
            if (!edge.splits(label, piece, cx, cy, cz)) continue;
            if (piece == edge.parent && !edge.laterallyInside(x, y, z, 0.0)) continue;
            int target = edge.side(x, y, z) >= 0.0 ? edge.parent : edge.child;
            if (target != piece) return target;
        }
        return piece;
    }

    /** Centre ownership transported through observed finite crossings in time order. */
    public static int voxelLabel(Edge[] edges, int x, int y, int z, int label) {
        double cx = x + 0.5, cy = y + 0.5, cz = z + 0.5;
        int piece = label;
        double after = -1.0;
        for (int pass = 0; pass < edges.length; pass++) {
            double first = Double.POSITIVE_INFINITY;
            Edge next = null;
            for (Edge edge : edges) {
                double time = edge.crossing(piece, cx, cy, cz);
                if (time > after && time < first) { first = time; next = edge; }
            }
            if (next == null) break;
            piece = piece == next.parent ? next.child : next.parent;
            after = first;
        }
        return piece;
    }

    @Nullable
    public Edge zoneEdgeOfVoxel(int x, int y, int z, int label) {
        return zoneEdgeOfVoxel(edges, x, y, z, label);
    }

    @Nullable
    public static Edge zoneEdgeOfVoxel(Edge[] edges, int x, int y, int z, int label) {
        int i = zoneOfVoxel(edges, x, y, z, label);
        return i < 0 ? null : edges[i];
    }

    /** Only a genuinely split voxel needs a clipping plane; transferred blocks stay whole. */
    public static int zoneOfVoxel(Edge[] edges, int x, int y, int z, int label) {
        int piece = voxelLabel(edges, x, y, z, label);
        int nearest = -1;
        double distance = Double.POSITIVE_INFINITY;
        for (int i = 0; i < edges.length; i++) {
            Edge edge = edges[i];
            if (!edge.splits(label, piece, x + 0.5, y + 0.5, z + 0.5)) continue;
            double d = Math.abs(edge.side(x + 0.5, y + 0.5, z + 0.5));
            if (d < distance) { nearest = i; distance = d; }
        }
        return nearest;
    }

    // ------------------------------------------------------------------ edges

    /**
     * One live crossing in plot coordinates: material of {@link #parent} passing the aperture
     * becomes {@link #child}. The normal points to the parent (entry) side.
     */
    public static final class Edge {
        public final int parent;
        public final int child;
        public final Aperture aperture;
        /** Aperture at the authoritative label sample. */
        public final Aperture reference;
        /** Geometric split depth on each side of the plane. */
        public final double zone;
        /** Support radius of a voxel along the normal: {@code (|nx|+|ny|+|nz|) / 2}. */
        public final double reach;

        /** Aperture at the sample against which the voxel labels were made. */
        public Edge(int parent, int child, Aperture aperture, Aperture reference) {
            this.parent = parent;
            this.child = child;
            this.aperture = aperture;
            this.reference = reference;
            this.reach = aperture.voxelReach();
            this.zone = reach + 0.05;
        }

        public double crossing(int label, double x, double y, double z) {
            double old = reference.side(x, y, z), now = side(x, y, z);
            boolean forward = label == parent && old >= 0.0 && now < 0.0;
            boolean backward = label == child && old < 0.0 && now >= 0.0;
            return forward || backward
                ? IplApertureSweep.crossing(reference, aperture, x, y, z, backward ? 0.5 : 0.0)
                : Double.NaN;
        }

        public boolean splits(int original, int piece, double x, double y, double z) {
            return splits(original, piece, x, y, z, 0.0);
        }

        public boolean splits(int original, int piece, double x, double y, double z, double modelReach) {
            if (piece != parent && piece != child) return false;
            double now = side(x, y, z);
            if (piece == parent ? now < 0.0 : now >= 0.0) return false;
            if (original == piece) {
                double old = reference.side(x, y, z);
                if (piece == parent ? old < 0.0 : old >= 0.0) return false;
            }
            return Math.abs(now) <= reach + 0.05 + modelReach && laterallyInside(x, y, z, 0.0);
        }

        public double side(double x, double y, double z) {
            return aperture.side(x, y, z);
        }

        public boolean laterallyInside(double x, double y, double z, double margin) {
            return aperture.laterallyInside(x, y, z, margin);
        }
    }

    /**
     * A portal rectangle in some frame: centre, unit normal towards the entry side, unit
     * axes and half extents.
     */
    public record Aperture(double ox, double oy, double oz, double nx, double ny, double nz,
                           double wx, double wy, double wz, double halfW,
                           double hx, double hy, double hz, double halfH) {

        /** The portal in its own level's world frame, grown by {@link IplApertureGrace#LATERAL}. */
        public static Aperture of(Portal portal) {
            Vec3 o = portal.getOriginPos();
            Vec3 n = portal.getNormal();
            Vec3 w = portal.getAxisW();
            Vec3 h = portal.getAxisH();
            double grace = IplApertureGrace.LATERAL;
            return new Aperture(o.x, o.y, o.z, n.x, n.y, n.z, w.x, w.y, w.z, portal.getWidth() * 0.5 + grace,
                h.x, h.y, h.z, portal.getHeight() * 0.5 + grace);
        }

        /** This world-frame rectangle in the plot frame of a body at {@code pose}. */
        public Aperture toPlot(Pose3dc pose) {
            Vector3d o = pose.transformPositionInverse(new Vector3d(ox, oy, oz));
            Vector3d n = pose.transformNormalInverse(new Vector3d(nx, ny, nz));
            Vector3d w = pose.transformNormalInverse(new Vector3d(wx, wy, wz));
            Vector3d h = pose.transformNormalInverse(new Vector3d(hx, hy, hz));
            double lw = w.length(), lh = h.length();
            n.normalize();
            w.div(lw);
            h.div(lh);
            return new Aperture(o.x, o.y, o.z, n.x, n.y, n.z, w.x, w.y, w.z, halfW * lw,
                h.x, h.y, h.z, halfH * lh);
        }

        public Aperture shift(double x, double z) {
            return new Aperture(ox + x, oy, oz + z, nx, ny, nz, wx, wy, wz, halfW, hx, hy, hz, halfH);
        }

        public double side(double x, double y, double z) {
            return (x - ox) * nx + (y - oy) * ny + (z - oz) * nz;
        }

        public double u(double x, double y, double z) {
            return (x - ox) * wx + (y - oy) * wy + (z - oz) * wz;
        }

        public double v(double x, double y, double z) {
            return (x - ox) * hx + (y - oy) * hy + (z - oz) * hz;
        }

        public boolean laterallyInside(double x, double y, double z, double margin) {
            return Math.abs(u(x, y, z)) <= halfW + margin && Math.abs(v(x, y, z)) <= halfH + margin;
        }

        public double voxelReach() {
            return 0.5 * (Math.abs(nx) + Math.abs(ny) + Math.abs(nz));
        }

        /** Corner {@code i} (0..3) of the rectangle. */
        public double[] corner(int i) {
            double su = (i & 1) == 0 ? -halfW : halfW;
            double sv = (i & 2) == 0 ? -halfH : halfH;
            return new double[]{ox + wx * su + hx * sv, oy + wy * su + hy * sv, oz + wz * su + hz * sv};
        }
    }

    // ------------------------------------------------------------------ network codec

    /** Full label payload, see {@link #encode(long[], Collection)}. */
    public CompoundTag encodeFull() {
        return encode(null, Set.of());
    }

    public CompoundTag encode(@Nullable long[] keys) {
        return encode(keys, Set.of());
    }

    /**
     * Full ({@code keys == null}) or partial label payload:
     * {@code {s:[{k:long, l:byte[4096] | absent}], c:[{u:uuid, p:long[], l:byte[]}], f:[{u:uuid, f:double[12]}]}}.
     * A partial payload carries the sections {@code keys} and the whole labels of
     * {@code contraptionIds}; every payload carries all contraption frames.
     */
    public CompoundTag encode(@Nullable long[] keys, Collection<UUID> contraptionIds) {
        CompoundTag root = new CompoundTag();
        ListTag list = new ListTag();
        if (keys == null) {
            var it = sections.long2ObjectEntrySet().fastIterator();
            while (it.hasNext()) {
                var e = it.next();
                list.add(sectionTag(e.getLongKey(), e.getValue()));
            }
            root.putBoolean("full", true);
        } else {
            for (long key : keys) list.add(sectionTag(key, sections.get(key)));
        }
        root.put("s", list);
        ListTag geometry = new ListTag();
        for (Edge edge : edges) {
            CompoundTag t = new CompoundTag();
            t.putInt("p", edge.parent); t.putInt("c", edge.child);
            Aperture a = edge.aperture;
            double[] values = {a.ox(), a.oy(), a.oz(), a.nx(), a.ny(), a.nz(), a.wx(), a.wy(), a.wz(),
                a.halfW(), a.hx(), a.hy(), a.hz(), a.halfH()};
            for (int i = 0; i < values.length; i++) t.putDouble("a" + i, values[i]);
            geometry.add(t);
        }
        root.put("e", geometry);
        ListTag blocks = new ListTag();
        for (UUID id : keys == null ? contraptions.keySet() : contraptionIds) blocks.add(contraptionTag(id));
        if (!blocks.isEmpty()) root.put("c", blocks);
        if (!contraptionFrames.isEmpty()) root.put("f", framesTag());
        return root;
    }

    private ListTag framesTag() {
        ListTag out = new ListTag();
        for (Map.Entry<UUID, double[]> entry : contraptionFrames.entrySet()) {
            CompoundTag t = new CompoundTag();
            t.putUUID("u", entry.getKey());
            ListTag values = new ListTag();
            for (double v : entry.getValue()) values.add(DoubleTag.valueOf(v));
            t.put("f", values);
            out.add(t);
        }
        return out;
    }

    private CompoundTag contraptionTag(UUID id) {
        Long2ByteOpenHashMap labels = contraptions.get(id);
        int n = labels == null ? 0 : labels.size();
        long[] positions = new long[n];
        byte[] pieces = new byte[n];
        if (labels != null) {
            int i = 0;
            for (Long2ByteMap.Entry e : labels.long2ByteEntrySet()) {
                positions[i] = e.getLongKey();
                pieces[i++] = e.getByteValue();
            }
        }
        CompoundTag t = new CompoundTag();
        t.putUUID("u", id);
        t.putLongArray("p", positions);
        t.putByteArray("l", pieces);
        return t;
    }

    private static CompoundTag sectionTag(long key, @Nullable byte[] labels) {
        CompoundTag t = new CompoundTag();
        t.putLong("k", key);
        if (labels != null) t.putByteArray("l", labels.clone());
        return t;
    }

    /** Applies a payload produced by {@link #encode}. */
    public void decode(CompoundTag root) {
        if (root.contains("e", Tag.TAG_LIST)) {
            ListTag geometry = root.getList("e", Tag.TAG_COMPOUND);
            Edge[] decoded = new Edge[geometry.size()];
            for (int i = 0; i < decoded.length; i++) {
                CompoundTag t = geometry.getCompound(i);
                Aperture a = new Aperture(t.getDouble("a0"), t.getDouble("a1"), t.getDouble("a2"),
                    t.getDouble("a3"), t.getDouble("a4"), t.getDouble("a5"), t.getDouble("a6"),
                    t.getDouble("a7"), t.getDouble("a8"), t.getDouble("a9"), t.getDouble("a10"),
                    t.getDouble("a11"), t.getDouble("a12"), t.getDouble("a13"));
                decoded[i] = new Edge(t.getInt("p"), t.getInt("c"), a, a);
            }
            setEdges(decoded);
        } else if (root.getBoolean("full")) setEdges(NO_EDGES);
        if (root.getBoolean("full")) {
            sections.clear();
            Arrays.fill(counts, 0);
            contraptions.clear();
            contraptionFrames.clear();
        }
        ListTag frames = root.getList("f", Tag.TAG_COMPOUND);
        for (int i = 0; i < frames.size(); i++) {
            CompoundTag t = frames.getCompound(i);
            ListTag values = t.getList("f", Tag.TAG_DOUBLE);
            if (values.size() < 12) continue;
            double[] frame = new double[values.size()];
            for (int k = 0; k < frame.length; k++) frame[k] = values.getDouble(k);
            contraptionFrames.put(t.getUUID("u"), frame);
        }
        ListTag blocks = root.getList("c", Tag.TAG_COMPOUND);
        for (int i = 0; i < blocks.size(); i++) {
            CompoundTag t = blocks.getCompound(i);
            long[] positions = t.getLongArray("p");
            byte[] pieces = t.getByteArray("l");
            Long2ByteOpenHashMap labels = new Long2ByteOpenHashMap(positions.length);
            for (int k = 0; k < Math.min(positions.length, pieces.length); k++) {
                if (pieces[k] != NATIVE) labels.put(positions[k], pieces[k]);
            }
            contraptions.put(t.getUUID("u"), labels);
            contraptionRevision++;
        }
        ListTag list = root.getList("s", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            CompoundTag t = list.getCompound(i);
            long key = t.getLong("k");
            byte[] labels = t.contains("l", Tag.TAG_BYTE_ARRAY) ? t.getByteArray("l") : null;
            tally(labels == null || labels.length != SECTION_VOLUME
                ? sections.remove(key) : sections.put(key, labels), -1);
            if (labels != null && labels.length == SECTION_VOLUME) tally(labels, 1);
        }
        revision++;
    }
}
