package ipl.sable.compat;

import com.simibubi.create.content.contraptions.bearing.MechanicalBearingBlockEntity;
import com.simibubi.create.content.contraptions.piston.LinearActuatorBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import ipl.sable.mixin.LinearActuatorBlockEntityAccessor;
import ipl.sable.mixin.MechanicalBearingBlockEntityAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.fml.ModList;

/** Create kinetic and controller block-entity continuity across plot relocations; loaded only with Create. */
public final class IplCreateKinetics {

    private static final boolean AERO = ModList.get() != null && ModList.get().isLoaded("aeronautics");

    private IplCreateKinetics() {}

    /** Shifts plot-absolute block positions stored inside Create controller NBT before loading into a new plot. */
    public static void prepareTransferredTag(CompoundTag tag, int dx, int dz) {
        if (dx == 0 && dz == 0) return;
        if (tag.contains("MirrorParent")) {
            NbtUtils.readBlockPos(tag, "MirrorParent").ifPresent(
                pos -> tag.put("MirrorParent", NbtUtils.writeBlockPos(pos.offset(dx, 0, dz)))
            );
        }
        if (tag.contains("MirrorChildren", Tag.TAG_LIST)) {
            ListTag list = tag.getList("MirrorChildren", Tag.TAG_INT_ARRAY);
            if (!list.isEmpty()) {
                ListTag shifted = new ListTag();
                for (int i = 0; i < list.size(); i++) {
                    int[] arr = list.getIntArray(i);
                    if (arr.length == 3) {
                        shifted.add(NbtUtils.writeBlockPos(new BlockPos(arr[0] + dx, arr[1], arr[2] + dz)));
                    } else {
                        shifted.add(list.get(i));
                    }
                }
                tag.put("MirrorChildren", shifted);
            }
        }
    }

    /** Copies transient runtime fields that Create and Aeronautics controllers omit from NBT serialization. */
    public static void copyTransientState(BlockEntity src, BlockEntity dst, CompoundTag savedTag) {
        if (dst instanceof KineticBlockEntity dstKinetic) {
            dstKinetic.updateSpeed = savedTag.getBoolean("NeedsSpeedUpdate");
        }
        if (src instanceof MechanicalBearingBlockEntity && dst instanceof MechanicalBearingBlockEntity) {
            MechanicalBearingBlockEntityAccessor s = (MechanicalBearingBlockEntityAccessor) src;
            MechanicalBearingBlockEntityAccessor d = (MechanicalBearingBlockEntityAccessor) dst;
            d.ipl$setPrevAngle(s.ipl$prevAngle());
            d.ipl$setAssembleNextTick(s.ipl$assembleNextTick());
        }
        if (src instanceof LinearActuatorBlockEntity srcAct && dst instanceof LinearActuatorBlockEntity dstAct) {
            LinearActuatorBlockEntityAccessor s = (LinearActuatorBlockEntityAccessor) srcAct;
            LinearActuatorBlockEntityAccessor d = (LinearActuatorBlockEntityAccessor) dstAct;
            d.ipl$setWaitingForSpeedChange(s.ipl$waitingForSpeedChange());
            d.ipl$setForceMove(s.ipl$forceMove());
            dstAct.needsContraption = srcAct.needsContraption;
        }
        if (AERO) {
            IplAeroCompat.copyControllerState(src, dst);
        }
    }

    /**
     * Preserves saved speed, source, and network ID across the post-copy neighbour notification pass,
     * shifting plot-local source and network coordinates when the plot slot changes.
     */
    public static void hold(BlockEntity be, int dx, int dz) {
        if (!(be instanceof KineticBlockEntity kinetic)) return;
        if (dx != 0 || dz != 0) {
            if (kinetic.source != null) {
                kinetic.source = kinetic.source.offset(dx, 0, dz);
            }
            if (kinetic.network != null) {
                kinetic.network = BlockPos.of(kinetic.network).offset(dx, 0, dz).asLong();
            }
        }
        kinetic.preventSpeedUpdate++;
    }

    public static void release(BlockEntity be) {
        if (be instanceof KineticBlockEntity kinetic && kinetic.preventSpeedUpdate > 0) {
            kinetic.preventSpeedUpdate--;
        }
    }
}
