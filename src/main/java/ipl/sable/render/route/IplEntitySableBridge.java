package ipl.sable.render.route;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import ipl.sable.SableBridge;
import ipl.sable.client.IplParentDimSync;
import ipl.sable.client.IplProjectionLevelScope;
import ipl.sable.client.IplStraddleRenderState;
import ipl.sable.client.IplStraddleSessionStore;
import ipl.sable.render.IplPieceRender;
import ipl.sable.transit.IplContraptions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.joml.Vector3d;
import qouteall.imm_ptl.core.compat.iris_compatibility.IrisInterface;
import qouteall.imm_ptl.core.ducks.IEWorldRenderer;
import qouteall.imm_ptl.core.portal.Portal;

import java.util.List;

/**
 * Client-only bridge isolating optional Sable sub-level lookups for {@link IplEntityPortalModels}
 * so entity model routing runs identically whether Sable is installed or absent.
 */
@OnlyIn(Dist.CLIENT)
final class IplEntitySableBridge {

	private IplEntitySableBridge() {}

	static boolean shouldSkipEntity(Entity entity) {
		return SableBridge.PRESENT && Impl.shouldSkipEntity(entity);
	}

	static Vec3 nativeWorldPoint(Entity entity, Vec3 point, float partialTick) {
		return SableBridge.PRESENT ? Impl.nativeWorldPoint(entity, point, partialTick) : point;
	}

	static AABB nativeWorldBox(Entity entity, AABB box, float partialTick) {
		return SableBridge.PRESENT ? Impl.nativeWorldBox(entity, box, partialTick) : box;
	}

	static IplRouteFrame anchorFrame(Entity entity, ClientLevel level) {
		IplRouteFrame root = IplOpenings.root(level);
		return SableBridge.PRESENT ? Impl.anchorFrame(entity, root) : root;
	}

	static void runInNativeContext(ClientLevel level, Runnable task) {
		if (SableBridge.PRESENT) {
			Impl.runInNativeContext(level, task);
			return;
		}
		Minecraft mc = Minecraft.getInstance();
		ClientLevel previous = mc.level;
		mc.level = level;
		try {
			task.run();
		} finally {
			mc.level = previous;
		}
	}

	static boolean inPassFrustum(AABB box) {
		if (IrisInterface.invoker.isRenderingShadowMap()) return true;
		Frustum frustum = ((IEWorldRenderer) Minecraft.getInstance().levelRenderer).portal_getFrustum();
		return frustum == null || frustum.isVisible(box);
	}

	private static final class Impl {

		static boolean shouldSkipEntity(Entity entity) {
			if (IplContraptions.isContraption(entity)) return true;
			if (Sable.HELPER.getContaining(entity) instanceof ClientSubLevel sub) {
				return IplParentDimSync.isSuppressedSuccessor(sub) && IplParentDimSync.ghostKeeps(entity.getUUID());
			}
			return false;
		}

		static Vec3 nativeWorldPoint(Entity entity, Vec3 point, float partialTick) {
			IplStraddleRenderState.suspendPose();
			try {
				ClientSubLevel sub = Sable.HELPER.getContainingClient(entity);
				if (sub != null) {
					return sub.renderPose(partialTick).transformPosition(point);
				}
				SubLevel tracking = Sable.HELPER.getTrackingSubLevel(entity);
				if (tracking instanceof ClientSubLevel clientSub && !entity.isPassenger()) {
					Vector3d oldLocal = clientSub.lastPose().transformPositionInverse(
						new Vector3d(entity.xOld, entity.yOld, entity.zOld));
					Vector3d newLocal = clientSub.logicalPose().transformPositionInverse(
						JOMLConversion.toJOML(entity.position()));
					Vector3d offset = new Vector3d(
						point.x - Mth.lerp(partialTick, entity.xOld, entity.getX()),
						point.y - Mth.lerp(partialTick, entity.yOld, entity.getY()),
						point.z - Mth.lerp(partialTick, entity.zOld, entity.getZ())
					);
					Vector3d interp = new Vector3d(
						Mth.lerp(partialTick, oldLocal.x, newLocal.x),
						Mth.lerp(partialTick, oldLocal.y, newLocal.y),
						Mth.lerp(partialTick, oldLocal.z, newLocal.z)
					);
					clientSub.renderPose(partialTick).transformPosition(interp);
					return new Vec3(interp.x + offset.x, interp.y + offset.y, interp.z + offset.z);
				}
				return point;
			} finally {
				IplStraddleRenderState.resumePose();
			}
		}

		static AABB nativeWorldBox(Entity entity, AABB box, float partialTick) {
			IplStraddleRenderState.suspendPose();
			try {
				ClientSubLevel sub = Sable.HELPER.getContainingClient(entity);
				if (sub == null) {
					Vec3 rawPos = entity.getPosition(partialTick);
					Vec3 drawnPos = nativeWorldPoint(entity, rawPos, partialTick);
					if (drawnPos == rawPos) return box;
					return box.move(drawnPos.x - rawPos.x, drawnPos.y - rawPos.y, drawnPos.z - rawPos.z);
				}
				Pose3dc pose = sub.renderPose(partialTick);
				double minX = Double.POSITIVE_INFINITY, minY = minX, minZ = minX;
				double maxX = Double.NEGATIVE_INFINITY, maxY = maxX, maxZ = maxX;
				Vector3d c = new Vector3d();
				for (int i = 0; i < 8; i++) {
					pose.transformPosition(c.set(
						(i & 1) == 0 ? box.minX : box.maxX,
						(i & 2) == 0 ? box.minY : box.maxY,
						(i & 4) == 0 ? box.minZ : box.maxZ
					));
					minX = Math.min(minX, c.x); minY = Math.min(minY, c.y); minZ = Math.min(minZ, c.z);
					maxX = Math.max(maxX, c.x); maxY = Math.max(maxY, c.y); maxZ = Math.max(maxZ, c.z);
				}
				return new AABB(minX, minY, minZ, maxX, maxY, maxZ);
			} finally {
				IplStraddleRenderState.resumePose();
			}
		}

		static IplRouteFrame anchorFrame(Entity entity, IplRouteFrame root) {
			ClientSubLevel sub = Sable.HELPER.getContainingClient(entity);
			if (sub == null) return root;
			IplPieceRender.Frame pieces = IplPieceRender.frameFor(sub);
			if (pieces == null) return root;
			int piece = IplPieceRender.plotBlockPiece(pieces, BlockPos.containing(entity.position()));
			if (piece == pieces.view.nativeNode()) return root;
			for (IplStraddleSessionStore.ResolvedSession session : pieces.view.sessions()) {
				if (session.node() == piece) return follow(root, session.path());
			}
			return root;
		}

		private static IplRouteFrame follow(IplRouteFrame root, List<Portal> path) {
			IplRouteFrame frame = root;
			for (Portal portal : path) {
				IplOpening opening = IplOpenings.byId(frame.level, portal.getUUID());
				if (opening == null) opening = IplOpening.of(portal);
				IplRouteFrame next = opening == null ? null : frame.through(opening);
				if (next == null) return frame;
				frame = next;
			}
			return frame;
		}

		static void runInNativeContext(ClientLevel level, Runnable task) {
			IplStraddleRenderState.suspendPose();
			try {
				IplProjectionLevelScope.runInLevel(level, task);
			} finally {
				IplStraddleRenderState.resumePose();
			}
		}
	}
}
