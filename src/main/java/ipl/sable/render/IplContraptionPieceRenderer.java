package ipl.sable.render;

import com.mojang.blaze3d.vertex.MeshData;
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
import ipl.sable.transit.IplContraptions;
import ipl.sable.transit.IplPieceMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.render.MutableTemplateMesh;
import net.createmod.catnip.render.ShadeSeparatingSuperByteBuffer;
import net.createmod.catnip.render.ShadedBlockSbbBuilder;
import net.createmod.catnip.render.SuperByteBuffer;
import net.createmod.catnip.render.TemplateMesh;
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
import net.neoforged.neoforge.client.ChunkRenderTypeSet;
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
 * <p>Pre-tessellates each contraption block once per {@code structureVersion} into reusable
 * {@link TemplateMesh} slices, so rotating contraptions whose piece membership changes from frame
 * to frame assemble subset {@link SuperByteBuffer}s via fast array copies without re-running block
 * model tessellation or ambient occlusion on the render thread.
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

    private record BlockSlice(TemplateMesh mesh, int[] shadeSwaps) {}

    private record BucketBuffers(BitSet mask, Map<RenderType, SuperByteBuffer> layers) {}

    private static final class PieceMeshCache {
        int structureVersion = Integer.MIN_VALUE;
        int blockCount = -1;
        boolean slicesBaked;
        BlockSlice[] @Nullable [] slicesByLayer;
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
            slicesBaked = false;
            slicesByLayer = null;
            blockIndex.clear();
            wholeByNode.clear();
            splitByEdge.clear();
            for (int i = 0; i < shape.blocks.length; i++) {
                blockIndex.put(shape.blocks[i], i);
            }
        }

        BlockSlice[][] ensureSlices(IplContraptionShape shape, ClientContraption clientContraption,
                                    VirtualRenderWorld renderWorld) {
            if (slicesBaked && slicesByLayer != null) {
                return slicesByLayer;
            }
            BlockSlice[][] baked = bakeAllBlockSlices(shape, clientContraption.getRenderedBlocks(), renderWorld);
            slicesByLayer = baked;
            slicesBaked = true;
            return baked;
        }
    }

    @SuppressWarnings("removal")
    private static final class SliceBuilder extends ShadedBlockSbbBuilder {
        @Nullable
        BlockSlice buildSlice() {
            MeshData meshData = this.bufferBuilder.build();
            if (meshData == null) return null;
            TemplateMesh mesh;
            try (meshData) {
                mesh = new MutableTemplateMesh(meshData).toImmutable();
            }
            if (mesh.isEmpty()) return null;
            return new BlockSlice(mesh, this.shadeSwapVertices.toIntArray());
        }
    }

    private static final class BuildScratch {
        final PoseStack poseStack = new PoseStack();
        final RandomSource random = RandomSource.createNewThreadLocalInstance();
        final SliceBuilder sliceBuilder = new SliceBuilder();
        final IntArrayList swapScratch = new IntArrayList();
    }

    private static final ThreadLocal<ArmedPiece> ARMED = new ThreadLocal<>();
    private static final ThreadLocal<BuildScratch> SCRATCH = ThreadLocal.withInitial(BuildScratch::new);
    private static final Map<Contraption, PieceMeshCache> CACHES = Collections.synchronizedMap(new WeakHashMap<>());

    private IplContraptionPieceRenderer() {}

    /** Pre-builds the client virtual world, lighting, and per-block mesh slices before ghost hand-over. */
    public static void warmClientContraption(Entity entity) {
        if (!(entity instanceof AbstractContraptionEntity c)) return;
        Contraption contraption = c.getContraption();
        if (contraption == null) return;
        ClientContraption clientContraption = contraption.getOrCreateClientContraptionLazy();
        IplContraptionShape shape = IplContraptions.shape(entity, 1.0f);
        if (shape != null) {
            PieceMeshCache cache = CACHES.computeIfAbsent(contraption, ignored -> new PieceMeshCache());
            cache.ensureIndex(shape, clientContraption.structureVersion());
            cache.ensureSlices(shape, clientContraption, clientContraption.getRenderLevel());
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
                    BucketBuffers bucket = getOrBuildBucket(cache, cache.wholeByNode, node, wholeBlocks, shape,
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
                    : getOrBuildBucket(cache, cache.splitByEdge, k, splitBlocks, shape, clientContraption, renderWorld);

                Plane keepPlane = IplPieceRender.keepPlane(edge, node, armed.drawPose());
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

    private static BucketBuffers getOrBuildBucket(PieceMeshCache cache, Int2ObjectOpenHashMap<BucketBuffers> map,
                                                  int key, BitSet mask, IplContraptionShape shape,
                                                  ClientContraption clientContraption, VirtualRenderWorld renderWorld) {
        BucketBuffers existing = map.get(key);
        if (existing != null && existing.mask().equals(mask)) {
            return existing;
        }
        BlockSlice[][] slicesByLayer = cache.ensureSlices(shape, clientContraption, renderWorld);
        Map<RenderType, SuperByteBuffer> layers = new IdentityHashMap<>(CHUNK_LAYERS.size());
        BuildScratch scratch = SCRATCH.get();
        for (int layerIdx = 0; layerIdx < CHUNK_LAYERS.size(); layerIdx++) {
            SuperByteBuffer sbb = assembleSubsetFromSlices(slicesByLayer[layerIdx], mask, scratch.swapScratch);
            if (sbb != null && !sbb.isEmpty()) {
                layers.put(CHUNK_LAYERS.get(layerIdx), sbb);
            }
        }
        BucketBuffers built = new BucketBuffers((BitSet) mask.clone(), layers);
        map.put(key, built);
        return built;
    }

    private static BlockSlice[][] bakeAllBlockSlices(IplContraptionShape shape, RenderedBlocks blocks,
                                                     VirtualRenderWorld renderWorld) {
        int layerCount = CHUNK_LAYERS.size();
        int blockCount = shape.blocks.length;
        BlockSlice[][] out = new BlockSlice[layerCount][blockCount];
        if (blockCount == 0) return out;

        BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();
        ModelBlockRenderer renderer = dispatcher.getModelRenderer();
        BuildScratch scratch = SCRATCH.get();
        PoseStack poseStack = scratch.poseStack;
        RandomSource random = scratch.random;
        SliceBuilder builder = scratch.sliceBuilder;

        ModelBlockRenderer.enableCaching();
        try {
            for (int i = 0; i < blockCount; i++) {
                BlockPos pos = shape.blocks[i];
                BlockState state = blocks.lookup().apply(pos);
                if (state.getRenderShape() != RenderShape.MODEL) continue;
                BakedModel model = dispatcher.getBlockModel(state);
                ModelData modelData = model.getModelData(renderWorld, pos, state, renderWorld.getModelData(pos));
                long seed = state.getSeed(pos);
                random.setSeed(seed);
                ChunkRenderTypeSet blockLayers = model.getRenderTypes(state, random, modelData);
                if (blockLayers.isEmpty()) continue;

                poseStack.pushPose();
                poseStack.translate(pos.getX(), pos.getY(), pos.getZ());
                try {
                    for (int layerIdx = 0; layerIdx < layerCount; layerIdx++) {
                        RenderType layer = CHUNK_LAYERS.get(layerIdx);
                        if (!blockLayers.contains(layer)) continue;
                        builder.begin();
                        random.setSeed(seed);
                        renderer.tesselateBlock(renderWorld, model, state, pos, poseStack, builder, true,
                            random, seed, OverlayTexture.NO_OVERLAY, modelData, layer);
                        out[layerIdx][i] = builder.buildSlice();
                    }
                } finally {
                    poseStack.popPose();
                }
            }
        } finally {
            ModelBlockRenderer.clearCache();
        }
        return out;
    }

    @Nullable
    private static SuperByteBuffer assembleSubsetFromSlices(BlockSlice[] layerSlices, BitSet mask,
                                                            IntArrayList swapScratch) {
        int totalVertices = 0;
        for (int i = mask.nextSetBit(0); i >= 0 && i < layerSlices.length; i = mask.nextSetBit(i + 1)) {
            BlockSlice slice = layerSlices[i];
            if (slice != null) {
                totalVertices += slice.mesh().vertexCount();
            }
        }
        if (totalVertices == 0) return null;

        MutableTemplateMesh combined = new MutableTemplateMesh(totalVertices);
        swapScratch.clear();
        boolean runningShade = true;
        int vertexBase = 0;

        for (int i = mask.nextSetBit(0); i >= 0 && i < layerSlices.length; i = mask.nextSetBit(i + 1)) {
            BlockSlice slice = layerSlices[i];
            if (slice == null) continue;

            combined.copyFrom(vertexBase, slice.mesh());
            int[] swaps = slice.shadeSwaps();
            int startIdx = 0;
            if (!runningShade) {
                if (swaps.length > 0 && swaps[0] == 0) {
                    // Running shade is already false and this slice begins by flipping from true to false: cancel both.
                    startIdx = 1;
                } else {
                    // Restore running shade to true before this slice's shaded first vertex.
                    swapScratch.add(vertexBase);
                }
            }
            for (int s = startIdx; s < swaps.length; s++) {
                swapScratch.add(vertexBase + swaps[s]);
            }
            runningShade = (swaps.length & 1) == 0;
            vertexBase += slice.mesh().vertexCount();
        }

        return new ShadeSeparatingSuperByteBuffer(combined.toImmutable(), swapScratch.toIntArray());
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
