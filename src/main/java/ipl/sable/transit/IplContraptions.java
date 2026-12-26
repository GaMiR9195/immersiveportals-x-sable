package ipl.sable.transit;

import ipl.sable.compat.IplCreateContraptions;
import net.minecraft.world.entity.Entity;
import net.neoforged.fml.ModList;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;

/**
 * Registry and facade for kinematic structures mounted on sub-levels.
 */
public final class IplContraptions {

    public static final boolean CREATE = ModList.get() != null && ModList.get().isLoaded("create");

    private static volatile IplContraptionKind[] kinds = new IplContraptionKind[0];

    static {
        if (CREATE) register(IplCreateContraptions.KIND);
    }

    private IplContraptions() {}

    public static synchronized void register(IplContraptionKind kind) {
        IplContraptionKind[] grown = Arrays.copyOf(kinds, kinds.length + 1);
        grown[kinds.length] = kind;
        kinds = grown;
    }

    public static boolean any() {
        return kinds.length > 0;
    }

    @Nullable
    private static IplContraptionKind kindOf(Entity entity) {
        for (IplContraptionKind kind : kinds) if (kind.owns(entity)) return kind;
        return null;
    }

    public static boolean isContraption(Entity entity) {
        return kindOf(entity) != null;
    }

    public static boolean isHollow(Entity entity) {
        IplContraptionKind kind = kindOf(entity);
        return kind != null && kind.isHollow(entity);
    }

    public static boolean isRenderReady(Entity entity) {
        IplContraptionKind kind = kindOf(entity);
        return kind != null && kind.isRenderReady(entity);
    }

    @Nullable
    public static IplContraptionShape shape(Entity entity, float partialTick) {
        IplContraptionKind kind = kindOf(entity);
        return kind == null ? null : kind.shape(entity, partialTick);
    }

    public static void recordPoseSample(Entity entity, float partialTick) {
        IplContraptionKind kind = kindOf(entity);
        if (kind != null) kind.recordPoseSample(entity, partialTick);
    }

    @Nullable
    public static double[] reach(Entity entity) {
        IplContraptionKind kind = kindOf(entity);
        return kind == null ? null : kind.reach(entity);
    }

    public static void collideEntities(Entity entity) {
        IplContraptionKind kind = kindOf(entity);
        if (kind != null) kind.collideEntities(entity);
    }

    public static void prepareCrossDimRemoval(Entity entity) {
        IplContraptionKind kind = kindOf(entity);
        if (kind != null) kind.prepareCrossDimRemoval(entity);
    }

    @Nullable
    public static Object captureTransferState(Entity entity) {
        IplContraptionKind kind = kindOf(entity);
        return kind == null ? null : kind.captureTransferState(entity);
    }

    public static boolean applyTransferState(Entity moved, @Nullable Object state, int dx, int dz) {
        IplContraptionKind kind = kindOf(moved);
        return kind != null && kind.applyTransferState(moved, state, dx, dz);
    }

    public static boolean shiftController(Entity entity, int dx, int dz) {
        IplContraptionKind kind = kindOf(entity);
        return kind != null && kind.shiftController(entity, dx, dz);
    }

    public static boolean attachController(Entity entity) {
        IplContraptionKind kind = kindOf(entity);
        return kind != null && kind.attachController(entity);
    }

    public static void syncClientSuccessor(Entity ghostEntity, Entity successorEntity, double shiftX, double shiftZ) {
        IplContraptionKind kind = kindOf(successorEntity);
        if (kind != null && kind.owns(ghostEntity)) {
            kind.syncClientSuccessor(ghostEntity, successorEntity, shiftX, shiftZ);
        }
    }
}
