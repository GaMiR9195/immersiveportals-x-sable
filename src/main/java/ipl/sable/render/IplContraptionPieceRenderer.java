package ipl.sable.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.simibubi.create.api.behaviour.movement.MovementBehaviour;
import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.contraptions.render.ClientContraption;
import com.simibubi.create.content.contraptions.render.ClientContraption.RenderedBlocks;
import com.simibubi.create.content.contraptions.render.ContraptionEntityRenderer;
import com.simibubi.create.content.contraptions.render.ContraptionMatrices;
import com.simibubi.create.foundation.render.BlockEntityRenderHelper;
import com.simibubi.create.foundation.virtualWorld.VirtualRenderWorld;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import ipl.sable.transit.IplContraptionShape;
import ipl.sable.transit.IplPieceMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.render.ShadedBlockSbbBuilder;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.neoforged.neoforge.client.model.data.ModelData;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.Nullable;
import qouteall.imm_ptl.core.render.FrontClipping;
import qouteall.q_misc_util.my_util.Plane;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * Per-piece block, block-entity, and actor renderer for Create contraptions crossing portals.
 *
 * <p>Mirrors {@link IplPieceRender}'s sub-level section strategy:
 * <ul>
 *   <li>Blocks wholly owned by piece {@code node} are drawn without clip planes, so parts that pass
 *       around a freestanding portal frame are never sliced by an infinite plane.</li>
 *   <li>Blocks inside the split zone of an aperture edge touching {@code node} are drawn clipped to
 *       that edge's half-space via {@link IplPieceClip}, while preserving the
 *       {@link FrontClipping#isPassOpening} / {@link FrontClipping#withoutPassClip} shader hole fix.</li>
 *   <li>{@link SuperByteBuffer}s are cached per contraption and block-membership bitset so spinning
 *       contraptions reuse their tessellated buffers whenever piece membership is unchanged.</li>
 * </ul>
 */
public final class IplContraptionPieceRenderer {

    private static final double MODEL_EXTRA_REACH = 0.5;
    private static final List<RenderType> CHUNK_LAYERS = RenderType.chunkBufferLayers();

    private record ArmedPiece(
        Entity entity,
        IplContraptionShape shape,
        IplContraptionShape.Split blockSplit,
        IplContraptionShape.Split modelSplit,
        IplPieceMap.Edge[] edges,
        int node,
        Pose3dc drawPose,
        MultiBufferSource.BufferSource source
    ) {}

    private record BucketBuffers(BitSet mask, Map<RenderType, SuperByteBuffer> layers) {}

    private static final class PieceMeshCache {
        int structureVersion = Integer.MIN_VALUE;
        int blockCount = -1;
        final Object2IntOpenHashMap<BlockPos> blockIndex = new Object2IntOpenHashMap<>();
        final Int2ObjectOpenHashMap<BucketBuffers> wholeByNode = new Int2ObjectOpenHashMap<>();
        final Int2ObjectOpenHashMap<BucketBuffers> splitByEdge = new Int2ObjectOpenHashMap<>();

        PieceMeshCache() {
            blockIndex.defaultReturnValue(-1);
        }

        void ensureIndex(IplContraptionShape shape, int currentVersion) {
            if (structureVersion == currentVersion && blockCount == shape.blocks.length) return;
            structureVersion = currentVersion;
            blockCount = shape.blocks.length;
            blockIndex.clear();
            wholeByNode.clear();
            splitByEdge.clear();
            for (int i = 0; i < shape.blocks.length; i++) {
                blockIndex.put(shape.blocks[i], i);
            }
        }
    }

    @SuppressWarnings("removal")
    private static final class BuildScratch {
        final PoseStack poseStack = new PoseStack();
        final RandomSource random = RandomSource.createNewThreadLocalInstance();
        final ShadedBlockSbbBuilder sbbBuilder = ShadedBlockSbbBuilder.create();
    }

    private static final ThreadLocal<ArmedPiece> ARMED = new ThreadLocal<>();
    private static final ThreadLocal<BuildScratch> SCRATCH = ThreadLocal.withInitial(BuildScratch::new);
    private static final Map<Contraption, PieceMeshCache> CACHES = Collections.synchronizedMap(new WeakHashMap<>());

    private IplContraptionPieceRenderer() {}

    /** Pre-builds the client virtual world and lighting of a contraption copy before ghost hand-over. */
    public static void warmClientContraption(Entity entity) {
        if (!(entity instanceof AbstractContraptionEntity c)) return;
        Contraption contraption = c.getContraption();
        if (contraption != null) {
            contraption.getOrCreateClientContraptionLazy();
        }
    }

    public static void runArmed(Entity entity, IplContraptionShape shape, IplContraptionShape.Split blockSplit,
                                @Nullable Long2ByteMapView labels, IplPieceMap.Edge[] edges,
                                int node, Pose3dc drawPose, MultiBufferSource.BufferSource source, Runnable draw) {
        IplContraptionShape.Split modelSplit = labels == null
            ? blockSplit
            : shape.split(edges, labels.labels(), labels.labelFrame(), MODEL_EXTRA_REACH);
        ArmedPiece previous = ARMED.get();
        ARMED.set(new ArmedPiece(entity, shape, blockSplit, modelSplit, edges, node, drawPose, source));
        try {
            draw.run();
        } finally {
            if (previous == null) ARMED.remove();
            else ARMED.set(previous);
        }
    }

    public record Long2ByteMapView(
        @Nullable it.unimi.dsi.fastutil.longs.Long2ByteMap labels,
        @Nullable double[] labelFrame
    ) {}

    /** Invoked from {@code ContraptionEntityRendererMixin}; returns true when piece rendering handled the draw. */
    public static boolean tryRenderArmed(AbstractContraptionEntity entity, float partialTicks,
                                         PoseStack poseStack, MultiBufferSource buffers) {
        ArmedPiece armed = ARMED.get();
        if (armed == null || armed.entity() != entity) return false;

        Contraption contraption = entity.getContraption();
        if (contraption == null) return true;

        Level level = entity.level();
        ClientContraption clientContraption = contraption.getOrCreateClientContraptionLazy();
        VirtualRenderWorld renderWorld = clientContraption.getRenderLevel();
        ContraptionMatrices matrices = clientContraption.getMatrices();
        float animPT = AnimationTickHolder.getPartialTicks();

        setupMatrices(matrices, poseStack, entity);
        try {
            PieceMeshCache cache = CACHES.computeIfAbsent(contraption, ignored -> new PieceMeshCache());
            IplContraptionShape shape = armed.shape();
            cache.ensureIndex(shape, clientContraption.structureVersion());

            int node = armed.node();
            IplContraptionShape.Split blockSplit = armed.blockSplit();
            IplContraptionShape.Split modelSplit = armed.modelSplit();
            BitSet baseBeMask = clientContraption.getAndAdjustShouldRenderBlockEntities();

            // 1. Whole blocks, block entities, and actors belonging exclusively to `node` (unclipped).
            BitSet wholeBlocks = new BitSet(shape.blocks.length);
            for (int i = 0; i < shape.blocks.length; i++) {
                if (blockSplit.pieces()[i] == node && blockSplit.acrossEdge()[i] < 0) {
                    wholeBlocks.set(i);
                }
            }
            BitSet wholeBEs = filterBlockEntities(clientContraption.renderedBlockEntityView, baseBeMask,
                cache.blockIndex, modelSplit, node, -1);
            List<Pair<StructureTemplate.StructureBlockInfo, MovementContext>> wholeActors =
                filterActors(contraption.getActors(), cache.blockIndex, modelSplit, node, -1);

            if (!wholeBlocks.isEmpty()) {
                if (wholeBlocks.cardinality() == shape.blocks.length) {
                    for (RenderType layer : CHUNK_LAYERS) {
                        SuperByteBuffer sbb = ContraptionEntityRenderer.getBuffer(contraption, renderWorld, layer);
                        drawBuffer(sbb, level, poseStack, matrices, armed.source(), layer);
                    }
                } else {
                    BucketBuffers bucket = getOrBuildBucket(cache.wholeByNode, node, wholeBlocks, shape,
                        clientContraption, renderWorld);
                    drawBucket(bucket, level, poseStack, matrices, armed.source());
                }
            }
            if (!wholeBEs.isEmpty()) {
                drawBlockEntities(level, renderWorld, clientContraption, matrices, armed.source(), wholeBEs, animPT);
            }
            if (!wholeActors.isEmpty()) {
                drawActors(level, renderWorld, contraption, matrices, armed.source(), wholeActors);
            }

            // 2. Blocks, block entities, and actors split across each aperture edge touching `node`.
            IplPieceMap.Edge[] edges = armed.edges();
            for (int k = 0; k < edges.length; k++) {
                IplPieceMap.Edge edge = edges[k];
                if (edge.parent != node && edge.child != node) continue;

                BitSet splitBlocks = new BitSet(shape.blocks.length);
                for (int i = 0; i < shape.blocks.length; i++) {
                    if (blockSplit.acrossEdge()[i] == k) {
                        splitBlocks.set(i);
                    }
                }
                BitSet splitBEs = filterBlockEntities(clientContraption.renderedBlockEntityView, baseBeMask,
                    cache.blockIndex, modelSplit, node, k);
                List<Pair<StructureTemplate.StructureBlockInfo, MovementContext>> splitActors =
                    filterActors(contraption.getActors(), cache.blockIndex, modelSplit, node, k);

                if (splitBlocks.isEmpty() && splitBEs.isEmpty() && splitActors.isEmpty()) continue;

                BucketBuffers splitBucket = splitBlocks.isEmpty()
                    ? null
                    : getOrBuildBucket(cache.splitByEdge, k, splitBlocks, shape, clientContraption, renderWorld);

                Plane keepPlane = IplPieceRender.keepPlane(edge, node, armed.drawPose());
                // Preserve shader hole fix: when rendering out of this pass's portal opening, draw
                // split geometry whole without pass clipping so TAA/Iris stencil pullback leaves no slit.
                boolean suppressPassClip = FrontClipping.isPassOpening(keepPlane);

                MultiBufferSource.BufferSource source = armed.source();
                source.endBatch();
                Runnable renderSplit = () -> {
                    if (splitBucket != null) {
                        drawBucket(splitBucket, level, poseStack, matrices, source);
                    }
                    if (!splitBEs.isEmpty()) {
                        drawBlockEntities(level, renderWorld, clientContraption, matrices, source, splitBEs, animPT);
                    }
                    if (!splitActors.isEmpty()) {
                        drawActors(level, renderWorld, contraption, matrices, source, splitActors);
                    }
                    source.endBatch();
                };
                if (!suppressPassClip) IplPieceClip.set(new Plane[]{keepPlane});
                try {
                    if (suppressPassClip) FrontClipping.withoutPassClip(renderSplit);
                    else renderSplit.run();
                } finally {
                    if (!suppressPassClip) IplPieceClip.clear();
                }
            }
        } finally {
            clearMatrices(matrices);
        }
        return true;
    }

    private static void setupMatrices(ContraptionMatrices matrices, PoseStack viewProjection,
                                      AbstractContraptionEntity entity) {
        float partialTicks = AnimationTickHolder.getPartialTicks();
        matrices.getViewProjection().pushPose();
        ContraptionMatrices.transform(matrices.getViewProjection(), viewProjection);
        matrices.getModel().pushPose();
        entity.applyLocalTransforms(matrices.getModel(), partialTicks);
        matrices.getModelViewProjection().pushPose();
        ContraptionMatrices.transform(matrices.getModelViewProjection(), viewProjection);
        ContraptionMatrices.transform(matrices.getModelViewProjection(), matrices.getModel());
        ContraptionMatrices.translateToEntity(matrices.getWorld(), entity, partialTicks);
        matrices.getLight().set(matrices.getWorld()).mul(matrices.getModel().last().pose());
    }

    private static void clearMatrices(ContraptionMatrices matrices) {
        ContraptionMatrices.clearStack(matrices.getModelViewProjection());
        ContraptionMatrices.clearStack(matrices.getViewProjection());
        ContraptionMatrices.clearStack(matrices.getModel());
        matrices.getWorld().identity();
        matrices.getLight().identity();
    }

    private static BucketBuffers getOrBuildBucket(Int2ObjectOpenHashMap<BucketBuffers> map, int key, BitSet mask,
                                                  IplContraptionShape shape, ClientContraption clientContraption,
                                                  VirtualRenderWorld renderWorld) {
        BucketBuffers existing = map.get(key);
        if (existing != null && existing.mask().equals(mask)) {
            return existing;
        }
        Map<RenderType, SuperByteBuffer> layers = new IdentityHashMap<>(CHUNK_LAYERS.size());
        RenderedBlocks rendered = clientContraption.getRenderedBlocks();
        for (RenderType layer : CHUNK_LAYERS) {
            SuperByteBuffer sbb = buildSubsetBuffer(shape, mask, rendered, renderWorld, layer);
            if (!sbb.isEmpty()) {
                layers.put(layer, sbb);
            }
        }
        BucketBuffers built = new BucketBuffers((BitSet) mask.clone(), layers);
        map.put(key, built);
        return built;
    }

    @SuppressWarnings("removal")
    private static SuperByteBuffer buildSubsetBuffer(IplContraptionShape shape, BitSet mask, RenderedBlocks blocks,
                                                     VirtualRenderWorld renderWorld, RenderType layer) {
        BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();
        ModelBlockRenderer renderer = dispatcher.getModelRenderer();
        BuildScratch scratch = SCRATCH.get();
        PoseStack poseStack = scratch.poseStack;
        RandomSource random = scratch.random;
        ShadedBlockSbbBuilder builder = scratch.sbbBuilder;
        builder.begin();
        ModelBlockRenderer.enableCaching();
        try {
            for (int i = mask.nextSetBit(0); i >= 0; i = mask.nextSetBit(i + 1)) {
                BlockPos pos = shape.blocks[i];
                BlockState state = blocks.lookup().apply(pos);
                if (state.getRenderShape() != RenderShape.MODEL) continue;
                BakedModel model = dispatcher.getBlockModel(state);
                ModelData modelData = model.getModelData(renderWorld, pos, state, renderWorld.getModelData(pos));
                long seed = state.getSeed(pos);
                random.setSeed(seed);
                if (model.getRenderTypes(state, random, modelData).contains(layer)) {
                    poseStack.pushPose();
                    poseStack.translate(pos.getX(), pos.getY(), pos.getZ());
                    renderer.tesselateBlock(renderWorld, model, state, pos, poseStack, builder, true,
                        random, seed, OverlayTexture.NO_OVERLAY, modelData, layer);
                    poseStack.popPose();
                }
            }
        } finally {
            ModelBlockRenderer.clearCache();
        }
        return builder.end();
    }

    private static void drawBucket(BucketBuffers bucket, Level level, PoseStack poseStack,
                                   ContraptionMatrices matrices, MultiBufferSource buffers) {
        for (RenderType layer : CHUNK_LAYERS) {
            SuperByteBuffer sbb = bucket.layers().get(layer);
            if (sbb != null) {
                drawBuffer(sbb, level, poseStack, matrices, buffers, layer);
            }
        }
    }

    private static void drawBuffer(SuperByteBuffer sbb, Level level, PoseStack poseStack,
                                   ContraptionMatrices matrices, MultiBufferSource buffers, RenderType layer) {
        if (sbb.isEmpty()) return;
        VertexConsumer vc = buffers.getBuffer(layer);
        sbb.transform(matrices.getModel())
            .useLevelLight(level, matrices.getWorld())
            .renderInto(poseStack, vc);
    }

    private static BitSet filterBlockEntities(List<BlockEntity> list, BitSet baseMask,
                                              Object2IntOpenHashMap<BlockPos> blockIndex,
                                              IplContraptionShape.Split split, int node, int edgeFilter) {
        BitSet out = new BitSet(list.size());
        for (int j = baseMask.nextSetBit(0); j >= 0 && j < list.size(); j = baseMask.nextSetBit(j + 1)) {
            int idx = blockIndex.getInt(list.get(j).getBlockPos());
            if (idx < 0) {
                if (edgeFilter < 0 && node == IplPieceMap.NATIVE) out.set(j);
                continue;
            }
            if (edgeFilter < 0) {
                if (split.pieces()[idx] == node && split.acrossEdge()[idx] < 0) out.set(j);
            } else if (split.acrossEdge()[idx] == edgeFilter) {
                out.set(j);
            }
        }
        return out;
    }

    private static List<Pair<StructureTemplate.StructureBlockInfo, MovementContext>> filterActors(
        List<? extends Pair<StructureTemplate.StructureBlockInfo, MovementContext>> actors,
        Object2IntOpenHashMap<BlockPos> blockIndex,
        IplContraptionShape.Split split, int node, int edgeFilter
    ) {
        if (actors.isEmpty()) return List.of();
        List<Pair<StructureTemplate.StructureBlockInfo, MovementContext>> out = null;
        for (Pair<StructureTemplate.StructureBlockInfo, MovementContext> actor : actors) {
            BlockPos pos = actor.getLeft().pos();
            int idx = blockIndex.getInt(pos);
            boolean match;
            if (idx < 0) {
                match = edgeFilter < 0 && node == IplPieceMap.NATIVE;
            } else if (edgeFilter < 0) {
                match = split.pieces()[idx] == node && split.acrossEdge()[idx] < 0;
            } else {
                match = split.acrossEdge()[idx] == edgeFilter;
            }
            if (match) {
                if (out == null) out = new ArrayList<>(4);
                out.add(actor);
            }
        }
        return out == null ? List.of() : out;
    }

    private static void drawBlockEntities(Level level, VirtualRenderWorld renderWorld,
                                          ClientContraption clientContraption, ContraptionMatrices matrices,
                                          MultiBufferSource buffers, BitSet mask, float partialTicks) {
        clientContraption.scratchErroredBlockEntities.clear();
        BlockEntityRenderHelper.renderBlockEntities(
            clientContraption.renderedBlockEntityView,
            mask,
            clientContraption.scratchErroredBlockEntities,
            renderWorld,
            level,
            matrices.getModelViewProjection(),
            matrices.getLight(),
            buffers,
            partialTicks
        );
        clientContraption.shouldRenderBlockEntities.andNot(clientContraption.scratchErroredBlockEntities);
    }

    private static void drawActors(Level level, VirtualRenderWorld renderWorld, Contraption contraption,
                                   ContraptionMatrices matrices, MultiBufferSource buffers,
                                   List<Pair<StructureTemplate.StructureBlockInfo, MovementContext>> actors) {
        PoseStack model = matrices.getModel();
        for (Pair<StructureTemplate.StructureBlockInfo, MovementContext> actor : actors) {
            MovementContext context = actor.getRight();
            if (context == null) continue;
            if (context.world == null) context.world = level;
            StructureTemplate.StructureBlockInfo blockInfo = actor.getLeft();
            MovementBehaviour behaviour = MovementBehaviour.REGISTRY.get(blockInfo.state());
            if (behaviour == null || contraption.isHiddenInPortal(blockInfo.pos())) continue;
            model.pushPose();
            TransformStack.of(model).translate(blockInfo.pos());
            behaviour.renderInContraption(context, renderWorld, matrices, buffers);
            model.popPose();
        }
    }
}
