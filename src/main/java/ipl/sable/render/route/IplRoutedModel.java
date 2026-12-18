package ipl.sable.render.route;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import qouteall.imm_ptl.core.compat.iris_compatibility.IrisInterface;
import qouteall.imm_ptl.core.render.FrontClipping;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Predicate;

/**
 * A recorded model with the frame of each of its parts: what every level pass of the frame
 * draws of it. A pass of level L writes exactly the parts whose frame is in L, placed by the
 * frame's map, so every part exists once — on its side of every opening. Parts are kept as
 * per-primitive frame indices plus a stream of cut pieces in the recording's own arrays; nothing
 * is allocated per primitive or per vertex.
 */
final class IplRoutedModel implements IplPortalModel {

	static final IplRoutedModel EMPTY = new IplRoutedModel(List.of(), List.of(), -1, null, 0.0, 0.0, 0.0);

	/** Parts this close in front of an opening fill the pixels the portal area takes over there. */
	private static final double SEAM_DEPTH = 0.25;
	private static final double SEAM_EPSILON = 1.0e-4;

	/**
	 * Parts next to the opening the current portal pass looks out of: the parts of frame
	 * {@code near} on the viewer's side, placed by {@code across}, the frame of the pass level
	 * on the other side of {@code rect}; {@code sign} turns {@code near}'s side of it positive.
	 */
	record Seam(int near, IplRouteFrame across, IplRouteRect rect, double sign) {}

	private final List<IplModelRecorder.Recording> recordings;
	private final List<IplRouteFrame> frames;
	/** Index of the one frame of the whole model, or -1 when it is split. */
	private final int uniform;
	private final double ox, oy, oz;
	/** World box of the parts in each level they are drawn in. */
	private final Map<Level, AABB> bounds = new IdentityHashMap<>(2);

	private IplRoutedModel(List<IplModelRecorder.Recording> recordings, List<IplRouteFrame> frames, int uniform,
						   @Nullable AABB box, double ox, double oy, double oz) {
		this.recordings = recordings;
		this.frames = frames;
		this.uniform = uniform;
		this.ox = ox;
		this.oy = oy;
		this.oz = oz;
		if (box == null) return;
		for (IplRouteFrame f : frames) {
			AABB placed = IplPortalModel.transform(box, f.toLevel);
			bounds.merge(f.level, placed, AABB::minmax);
		}
	}

	static IplRoutedModel route(IplModelRecorder recorder, IplModelAnchor anchor, IplRouteMemory memory) {
		return route(recorder, anchor.level(), anchor.point(), anchor.frame(), memory);
	}

	static IplRoutedModel route(IplModelRecorder recorder, Level anchorLevel, Vector3d anchorPoint,
								IplRouteFrame anchorFrame, IplRouteMemory memory) {
		AABB box = recorder.bounds();
		if (box == null) {
			// Nothing drawn: nothing is held beyond an opening (a stale flag would keep it routed forever).
			memory.holding = false;
			memory.geometry = null;
			memory.measured = true;
			memory.localRadius = 0.0;
			return EMPTY;
		}
		long start = IplPortalModelDiagnostics.start();
		IplRouteSolver.Result result = IplRouteSolver.solve(recorder, anchorLevel, anchorPoint, anchorFrame, memory, box);
		memory.geometry = box;
		memory.measured = true;
		memory.localRadius = recorder.localRadius(anchorPoint.x, anchorPoint.y, anchorPoint.z);
		if (IplPortalModelDiagnostics.ENABLED) {
			int primitives = 0;
			for (IplModelRecorder.Recording r : recorder.recordings()) primitives += r.units();
			IplPortalModelDiagnostics.solved(start, primitives, result.parts());
		}
		return new IplRoutedModel(recorder.recordings(), result.frames(), result.uniform(), box,
			recorder.ox, recorder.oy, recorder.oz);
	}

	List<IplRouteFrame> frames() {
		return frames;
	}

	/** For diagnostics: the depth of the whole model's frame, or the depths it is split over. */
	String summary() {
		if (frames.isEmpty()) return "empty";
		if (uniform >= 0) return "uncut depth=" + frames.get(uniform).depth;
		Map<Integer, Integer> byDepth = new TreeMap<>();
		for (IplRouteFrame f : frames) byDepth.merge(f.depth, 1, Integer::sum);
		return "framesByDepth=" + byDepth;
	}

	@Override
	public boolean drawsIn(Level level) {
		return bounds.containsKey(level);
	}

	@Override
	@Nullable
	public AABB boundsIn(Level level) {
		return bounds.get(level);
	}

	@Override
	public void emit(Level level, MultiBufferSource buffers, Vec3 camera) {
		emitFiltered(level, buffers, camera, null);
	}

	/** Writes the parts in {@code level} whose frames satisfy {@code filter} (or all when null). */
	void emitFiltered(Level level, MultiBufferSource buffers, Vec3 camera, @Nullable Predicate<IplRouteFrame> filter) {
		if (!drawsIn(level)) return;
		long savedMaterial = IrisInterface.invoker.captureMaterialState();
		try {
			if (uniform >= 0) {
				IplRouteFrame f = frames.get(uniform);
				if (f.level != level || (filter != null && !filter.test(f))) return;
				IplModelRecorder.Placement pl = placement(f, camera);
				for (IplModelRecorder.Recording r : recordings) {
					if (r.count > 0) {
						r.resetAppliedMaterial();
						r.writeAll(buffers.getBuffer(r.type), pl);
					}
				}
				return;
			}
			int n = frames.size();
			IplModelRecorder.Placement[] placements = new IplModelRecorder.Placement[n];
			boolean[] here = new boolean[n];
			boolean any = false;
			for (int i = 0; i < n; i++) {
				IplRouteFrame f = frames.get(i);
				if (f.level == level && (filter == null || filter.test(f))) {
					here[i] = true;
					any = true;
				}
			}
			if (!any) return;
			for (IplModelRecorder.Recording r : recordings) {
				if (r.count == 0) continue;
				r.resetAppliedMaterial();
				if (r.primitiveSize == 0) {
					int fi = r.primFrame[0];
					if (fi >= 0 && here[fi]) {
						r.writeAll(buffers.getBuffer(r.type), placement(placements, fi, camera));
					}
					continue;
				}
				VertexConsumer out = null;
				int[] primFrame = r.primFrame;
				int[] pieces = r.pieces;
				int at = 0;
				for (int p = 0, prims = r.primitives(); p < prims; ) {
					int fi = primFrame[p];
					if (fi >= 0) {
						// A run of whole primitives in one frame.
						int end = p + 1;
						while (end < prims && primFrame[end] == fi) end++;
						if (here[fi]) {
							if (out == null) out = buffers.getBuffer(r.type);
							r.writePrimitives(out, p, end, placement(placements, fi, camera));
						}
						p = end;
						continue;
					}
					while (at < r.piecesSize && pieces[at] == p) {
						int pf = pieces[at + 1], count = pieces[at + 2];
						if (here[pf]) {
							if (out == null) out = buffers.getBuffer(r.type);
							r.writePart(out, pieces, at + 3, count, placement(placements, pf, camera));
						}
						at += 3 + count;
					}
					p++;
				}
			}
		} finally {
			IrisInterface.invoker.applyMaterialState(savedMaterial);
		}
	}

	private IplModelRecorder.Placement placement(IplModelRecorder.Placement[] cache, int frame, Vec3 camera) {
		IplModelRecorder.Placement pl = cache[frame];
		if (pl == null) cache[frame] = pl = placement(frames.get(frame), camera);
		return pl;
	}

	/** Whether {@code level} holds a part of a frame {@code filter} keeps (any part when null). */
	boolean drawsIn(Level level, @Nullable Predicate<IplRouteFrame> filter) {
		if (!drawsIn(level)) return false;
		if (filter == null) return true;
		for (IplRouteFrame f : frames) if (f.level == level && filter.test(f)) return true;
		return false;
	}

	/**
	 * The seams of the opening the portal pass of {@code level} looks out of. The portal area takes
	 * over the pixels right in front of the opening (depth ties, the stencil pull of shader packs),
	 * where the view shows the part on the viewer's side; the pass draws that part there too, so
	 * the cut has no gap. {@code filter} tests the frame the part is drawn by.
	 */
	List<Seam> seams(Level level, @Nullable Predicate<IplRouteFrame> filter) {
		List<Seam> out = null;
		for (int i = 0, n = frames.size(); i < n; i++) {
			IplRouteFrame f = frames.get(i);
			if (f.entry == null || f.parent == null) continue;
			Seam seam = null;
			if (f.level == level && FrontClipping.isPassOpening(f.entry.portal.getInnerClipping())) {
				// Looking out of f's entry: the parent's parts lie in front of its exit.
				int near = frames.indexOf(f.parent);
				if (near >= 0) seam = new Seam(near, f, f.entryRect(), 1.0);
			} else if (f.parent.level == level && FrontClipping.looksOutOf(f.entry.portal)) {
				// Looking back out of f's entry from its far side: f's parts lie in front of it.
				seam = new Seam(i, f.parent, f.entryRect(), -1.0);
			}
			if (seam == null || (filter != null && !filter.test(seam.across))) continue;
			if (out == null) out = new ArrayList<>(1);
			out.add(seam);
		}
		return out == null ? List.of() : out;
	}

	/** Writes the primitives of every seam's near frame that lie on its side of the opening, close to it. */
	void emitSeams(List<Seam> seams, MultiBufferSource buffers, Vec3 camera) {
		long savedMaterial = IrisInterface.invoker.captureMaterialState();
		try {
			for (Seam seam : seams) {
				IplModelRecorder.Placement pl = placement(seam.across, camera);
				for (IplModelRecorder.Recording r : recordings) {
					if (r.count == 0 || r.primitiveSize == 0) continue;
					r.resetAppliedMaterial();
					emitSeam(r, seam, buffers, pl);
				}
			}
		} finally {
			IrisInterface.invoker.applyMaterialState(savedMaterial);
		}
	}

	private void emitSeam(IplModelRecorder.Recording r, Seam seam, MultiBufferSource buffers, IplModelRecorder.Placement pl) {
		VertexConsumer out = null;
		int size = r.primitiveSize;
		int at = 0;
		for (int p = 0, prims = r.primitives(); p < prims; p++) {
			int fi = uniform >= 0 ? uniform : r.primFrame[p];
			if (fi >= 0) {
				if (fi == seam.near && atSeam(r, null, p * size, size, seam)) {
					if (out == null) out = buffers.getBuffer(r.type);
					r.writePrimitives(out, p, p + 1, pl);
				}
				continue;
			}
			while (at < r.piecesSize && r.pieces[at] == p) {
				int pf = r.pieces[at + 1], count = r.pieces[at + 2];
				if (pf == seam.near && atSeam(r, r.pieces, at + 3, count, seam)) {
					if (out == null) out = buffers.getBuffer(r.type);
					r.writePart(out, r.pieces, at + 3, count, pl);
				}
				at += 3 + count;
			}
		}
	}

	/** Whether {@code n} vertices (at {@code at} in {@code idx}, or from {@code at} when null) keep the seam's side and one is near it. */
	private boolean atSeam(IplModelRecorder.Recording r, int @Nullable [] idx, int at, int n, Seam seam) {
		double nearest = Double.POSITIVE_INFINITY;
		float[] pos = r.pos;
		for (int k = 0; k < n; k++) {
			int i3 = (idx == null ? at + k : idx[at + k]) * 3;
			double d = seam.sign * seam.rect.side(ox + pos[i3], oy + pos[i3 + 1], oz + pos[i3 + 2]);
			if (d < -SEAM_EPSILON) return false;
			nearest = Math.min(nearest, d);
		}
		return nearest <= SEAM_DEPTH;
	}

	private IplModelRecorder.Placement placement(IplRouteFrame frame, Vec3 camera) {
		return new IplModelRecorder.Placement(frame.toLevel, camera.x, camera.y, camera.z, ox, oy, oz);
	}
}
