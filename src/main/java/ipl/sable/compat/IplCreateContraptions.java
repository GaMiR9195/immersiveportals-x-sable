package ipl.sable.compat;

import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.contraptions.ControlledContraptionEntity;
import com.simibubi.create.content.contraptions.IControlContraption;
import com.simibubi.create.content.contraptions.OrientedContraptionEntity;
import ipl.sable.mixin.AbstractContraptionEntityAccessor;
import ipl.sable.mixin.ContraptionColliderInvoker;
import ipl.sable.mixin.ControlledContraptionEntityAccessor;
import ipl.sable.transit.IplContraptionKind;
import ipl.sable.transit.IplContraptionShape;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

/** Create contraption integration: active block shapes, continuous unwrapped rotation, and state transfer. */
public final class IplCreateContraptions implements IplContraptionKind {

    public static final IplContraptionKind KIND = new IplCreateContraptions();

    private static final int HOLDER_SEARCH = 2;
    private static final double BLOCK_CORNER = 0.8660254037844386;
    private static final Vec3 ANCHOR_CENTRE = new Vec3(0.5, 0.5, 0.5);

    private record Blocks(int size, BlockPos[] positions, double radius) {}

    private static final class AngleTracker {
        Direction.Axis axis;
        double lastWrapped;
        double cumulative;

        synchronized double observe(Direction.Axis currentAxis, double wrappedRadians) {
            if (axis != currentAxis) {
                axis = currentAxis;
                lastWrapped = wrappedRadians;
                cumulative = wrappedRadians;
                return cumulative;
            }
            double delta = wrapRadians(wrappedRadians - lastWrapped);
            lastWrapped = wrappedRadians;
            cumulative += delta;
            return cumulative;
        }

        synchronized AngleSnapshot snapshot() {
            return new AngleSnapshot(axis, lastWrapped, cumulative);
        }

        synchronized void restore(AngleSnapshot snap) {
            this.axis = snap.axis();
            this.lastWrapped = snap.lastWrapped();
            this.cumulative = snap.cumulative();
        }
    }

    private record AngleSnapshot(@Nullable Direction.Axis axis, double lastWrapped, double cumulative) {}

    private record TransferState(
        double xo, double yo, double zo,
        double xOld, double yOld, double zOld,
        int tickCount,
        Vec3 deltaMovement,
        boolean prevPosInvalid,
        @Nullable BlockPos controllerPos,
        float prevAngle, float angle,
        float prevYaw, float yaw, float targetYaw,
        float prevPitch, float pitch,
        Map<UUID, Integer> seatMapping,
        @Nullable AngleSnapshot angleSnapshot
    ) {}

    private static final Map<Contraption, Blocks> BLOCKS = Collections.synchronizedMap(new WeakHashMap<>());
    private static final Map<Entity, AngleTracker> ANGLES = Collections.synchronizedMap(new WeakHashMap<>());

    private IplCreateContraptions() {}

    @Override
    public boolean owns(Entity entity) {
        return entity instanceof AbstractContraptionEntity;
    }

    @Override
    public boolean isHollow(Entity entity) {
        return ((AbstractContraptionEntity) entity).getContraption() == null;
    }

    @Override
    public boolean isRenderReady(Entity entity) {
        AbstractContraptionEntity c = (AbstractContraptionEntity) entity;
        if (c.getContraption() == null || !c.isAliveOrStale()) return false;
        if (!c.isReadyForRender() && c.level().isClientSide()) {
            ((AbstractContraptionEntityAccessor) c).ipl$contraptionInitialize();
        }
        return c.isReadyForRender();
    }

    @Override
    public void recordPoseSample(Entity entity, float partialTick) {
        if (!(entity instanceof ControlledContraptionEntity controlled) || controlled.getContraption() == null) return;
        Direction.Axis axis = controlled.getRotationAxis();
        if (axis == null) return;
        Vec3 current = controlled.toGlobalVector(Vec3.ZERO, partialTick);
        Vec3 ex = controlled.toGlobalVector(new Vec3(1, 0, 0), partialTick).subtract(current);
        Vec3 ey = controlled.toGlobalVector(new Vec3(0, 1, 0), partialTick).subtract(current);
        Vec3 ez = controlled.toGlobalVector(new Vec3(0, 0, 1), partialTick).subtract(current);
        trackerOf(controlled).observe(axis, axialAngleRadians(axis, ex, ey, ez));
    }

    @Override
    @Nullable
    public IplContraptionShape shape(Entity entity, float partialTick) {
        AbstractContraptionEntity c = (AbstractContraptionEntity) entity;
        Contraption contraption = c.getContraption();
        if (contraption == null) return null;
        BlockPos[] blocks = blocksOf(contraption).positions();
        if (blocks.length == 0) return null;

        Vec3 current = c.toGlobalVector(Vec3.ZERO, partialTick);
        Vec3 o = c.toGlobalVector(Vec3.ZERO, partialTick, true).lerp(current, partialTick);
        Vec3 ex = c.toGlobalVector(new Vec3(1, 0, 0), partialTick).subtract(current);
        Vec3 ey = c.toGlobalVector(new Vec3(0, 1, 0), partialTick).subtract(current);
        Vec3 ez = c.toGlobalVector(new Vec3(0, 0, 1), partialTick).subtract(current);
        Vec3 pivot = o.add(ex.add(ey).add(ez).scale(0.5));

        double ax = 0.0, ay = 0.0, az = 0.0;
        double cumulative = Double.NaN;
        boolean rotating = c instanceof OrientedContraptionEntity;

        if (c instanceof ControlledContraptionEntity controlled) {
            Direction.Axis axis = controlled.getRotationAxis();
            if (axis != null) {
                rotating = true;
                ax = axis == Direction.Axis.X ? 1.0 : 0.0;
                ay = axis == Direction.Axis.Y ? 1.0 : 0.0;
                az = axis == Direction.Axis.Z ? 1.0 : 0.0;
                cumulative = trackerOf(controlled).observe(axis, axialAngleRadians(axis, ex, ey, ez));
            } else {
                cumulative = 0.0;
            }
        }

        double[] frame = {
            o.x, o.y, o.z,
            ex.x, ex.y, ex.z,
            ey.x, ey.y, ey.z,
            ez.x, ez.y, ez.z,
            pivot.x, pivot.y, pivot.z,
            ax, ay, az,
            cumulative
        };
        BlockPos holder = holderOf(c, pivot);
        return IplContraptionShape.of(entity, holder.getX() + 0.5, holder.getY() + 0.5, holder.getZ() + 0.5,
            blocks, frame, rotating);
    }

    private static AngleTracker trackerOf(Entity entity) {
        return ANGLES.computeIfAbsent(entity, ignored -> new AngleTracker());
    }

    /** Right-handed rotation angle in (-pi, pi] around the given cardinal plot axis. */
    private static double axialAngleRadians(Direction.Axis axis, Vec3 ex, Vec3 ey, Vec3 ez) {
        return switch (axis) {
            case X -> Math.atan2(ey.z, ey.y);
            case Y -> Math.atan2(ez.x, ez.z);
            case Z -> Math.atan2(ex.y, ex.x);
        };
    }

    private static double wrapRadians(double angle) {
        double twoPi = Math.PI * 2.0;
        double wrapped = (angle + Math.PI) % twoPi;
        if (wrapped < 0.0) wrapped += twoPi;
        return wrapped - Math.PI;
    }

    @Override
    public void collideEntities(Entity entity) {
        ContraptionColliderInvoker.ipl$collideEntities((AbstractContraptionEntity) entity);
    }

    @Override
    public void prepareCrossDimRemoval(Entity entity) {
        if (entity instanceof AbstractContraptionEntityAccessor access) {
            access.ipl$setSkipActorStop(true);
        }
    }

    @Override
    @Nullable
    public Object captureTransferState(Entity entity) {
        if (!(entity instanceof AbstractContraptionEntity c)) return null;
        AbstractContraptionEntityAccessor base = (AbstractContraptionEntityAccessor) c;
        BlockPos controllerPos = null;
        float prevAngle = 0.0f, angle = 0.0f;
        if (c instanceof ControlledContraptionEntityAccessor controlled) {
            controllerPos = controlled.ipl$controllerPos();
            prevAngle = controlled.ipl$prevAngle();
            angle = controlled.ipl$angle();
        }
        float prevYaw = 0.0f, yaw = 0.0f, targetYaw = 0.0f, prevPitch = 0.0f, pitch = 0.0f;
        if (c instanceof OrientedContraptionEntity oriented) {
            prevYaw = oriented.prevYaw;
            yaw = oriented.yaw;
            targetYaw = oriented.targetYaw;
            prevPitch = oriented.prevPitch;
            pitch = oriented.pitch;
        }
        Contraption contraption = c.getContraption();
        Map<UUID, Integer> seats = contraption == null ? Map.of() : new HashMap<>(contraption.getSeatMapping());
        AngleTracker tracker = ANGLES.get(c);
        return new TransferState(
            c.xo, c.yo, c.zo,
            c.xOld, c.yOld, c.zOld,
            c.tickCount,
            c.getDeltaMovement(),
            base.ipl$prevPosInvalid(),
            controllerPos,
            prevAngle, angle,
            prevYaw, yaw, targetYaw,
            prevPitch, pitch,
            seats,
            tracker == null ? null : tracker.snapshot()
        );
    }

    @Override
    public boolean applyTransferState(Entity moved, @Nullable Object rawState, int dx, int dz) {
        if (!(moved instanceof AbstractContraptionEntity c) || !(rawState instanceof TransferState state)) {
            return attachController(moved);
        }
        AbstractContraptionEntityAccessor base = (AbstractContraptionEntityAccessor) c;
        if (c instanceof ControlledContraptionEntityAccessor controlled) {
            if (state.controllerPos() != null) {
                controlled.ipl$setControllerPos(state.controllerPos().offset(dx, 0, dz));
            }
            controlled.ipl$setAngle(state.angle());
            controlled.ipl$setPrevAngle(state.prevAngle());
        }
        if (c instanceof OrientedContraptionEntity oriented) {
            oriented.yaw = state.yaw();
            oriented.prevYaw = state.prevYaw();
            oriented.targetYaw = state.targetYaw();
            oriented.pitch = state.pitch();
            oriented.prevPitch = state.prevPitch();
        }
        Contraption contraption = c.getContraption();
        if (contraption != null) {
            if (contraption.anchor != null && (dx != 0 || dz != 0)) {
                contraption.anchor = contraption.anchor.offset(dx, 0, dz);
            }
            contraption.getSeatMapping().clear();
            contraption.getSeatMapping().putAll(state.seatMapping());
            if (!base.ipl$initialized()) {
                base.ipl$contraptionInitialize();
            }
        }
        boolean attached = attachController(c);
        // Re-apply continuous anchor/rotation history after attachController in case controller.attach called setPos.
        c.xo = state.xo() + dx;
        c.yo = state.yo();
        c.zo = state.zo() + dz;
        c.xOld = state.xOld() + dx;
        c.yOld = state.yOld();
        c.zOld = state.zOld() + dz;
        c.tickCount = state.tickCount();
        c.setContraptionMotion(state.deltaMovement());
        base.ipl$setPrevPosInvalid(state.prevPosInvalid());
        if (c instanceof ControlledContraptionEntityAccessor controlled) {
            controlled.ipl$setAngle(state.angle());
            controlled.ipl$setPrevAngle(state.prevAngle());
        }
        if (state.angleSnapshot() != null) {
            trackerOf(c).restore(state.angleSnapshot());
        }
        return attached;
    }

    @Override
    public boolean shiftController(Entity entity, int dx, int dz) {
        if (!(entity instanceof ControlledContraptionEntity) || (dx == 0 && dz == 0)) return false;
        ControlledContraptionEntityAccessor access = (ControlledContraptionEntityAccessor) entity;
        BlockPos controller = access.ipl$controllerPos();
        if (controller == null) return false;
        access.ipl$setControllerPos(controller.offset(dx, 0, dz));
        return true;
    }

    @Override
    public boolean attachController(Entity entity) {
        if (!(entity instanceof ControlledContraptionEntity contraption)) return false;
        BlockPos controller = ((ControlledContraptionEntityAccessor) entity).ipl$controllerPos();
        if (controller == null
            || !(contraption.level().getBlockEntity(controller) instanceof IControlContraption control)) return false;
        if (!control.isAttachedTo(contraption)) control.attach(contraption);
        return true;
    }

    @Override
    @Nullable
    public double[] reach(Entity entity) {
        AbstractContraptionEntity c = (AbstractContraptionEntity) entity;
        if (c.getContraption() == null) return null;
        Blocks blocks = blocksOf(c.getContraption());
        if (blocks.positions().length == 0) return null;
        Vec3 o = c.toGlobalVector(ANCHOR_CENTRE, 1.0f);
        double r = blocks.radius();
        return new double[]{o.x - r, o.y - r, o.z - r, o.x + r, o.y + r, o.z + r};
    }

    private static Blocks blocksOf(Contraption contraption) {
        Map<BlockPos, StructureTemplate.StructureBlockInfo> map = contraption.getBlocks();
        Blocks cached = BLOCKS.get(contraption);
        if (cached != null && cached.size() == map.size()) return cached;
        List<BlockPos> out = new ArrayList<>(map.size());
        double radiusSqr = 0.0;
        for (Map.Entry<BlockPos, StructureTemplate.StructureBlockInfo> entry : map.entrySet()) {
            if (entry.getValue().state().isAir()) continue;
            BlockPos pos = entry.getKey().immutable();
            out.add(pos);
            radiusSqr = Math.max(radiusSqr, pos.distSqr(BlockPos.ZERO));
        }
        Blocks blocks = new Blocks(map.size(), out.toArray(new BlockPos[0]), Math.sqrt(radiusSqr) + BLOCK_CORNER);
        BLOCKS.put(contraption, blocks);
        return blocks;
    }

    private static BlockPos holderOf(AbstractContraptionEntity contraption, Vec3 anchor) {
        if (contraption instanceof ControlledContraptionEntity) {
            BlockPos controller = ((ControlledContraptionEntityAccessor) contraption).ipl$controllerPos();
            if (controller != null) return controller;
        }
        Level level = contraption.level();
        BlockPos centre = BlockPos.containing(anchor);
        BlockPos best = centre;
        double bestDistance = Double.POSITIVE_INFINITY;
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int dx = -HOLDER_SEARCH; dx <= HOLDER_SEARCH; dx++) {
            for (int dy = -HOLDER_SEARCH; dy <= HOLDER_SEARCH; dy++) {
                for (int dz = -HOLDER_SEARCH; dz <= HOLDER_SEARCH; dz++) {
                    at.set(centre.getX() + dx, centre.getY() + dy, centre.getZ() + dz);
                    double distance = anchor.distanceToSqr(at.getX() + 0.5, at.getY() + 0.5, at.getZ() + 0.5);
                    if (distance >= bestDistance || level.getBlockState(at).isAir()) continue;
                    bestDistance = distance;
                    best = at.immutable();
                }
            }
        }
        return best;
    }
}
