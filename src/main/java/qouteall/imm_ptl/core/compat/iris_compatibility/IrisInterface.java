package qouteall.imm_ptl.core.compat.iris_compatibility;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.irisshaders.batchedentityrendering.impl.Groupable;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.layer.BlockEntityRenderStateShard;
import net.irisshaders.iris.layer.BufferSourceWrapper;
import net.irisshaders.iris.layer.OuterWrappedRenderType;
import net.irisshaders.iris.pathways.HandRenderer;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
import net.irisshaders.iris.shaderpack.materialmap.WorldRenderingSettings;
import net.irisshaders.iris.shadows.ShadowRenderer;
import net.irisshaders.iris.uniforms.CapturedRenderingState;
import net.irisshaders.iris.vertices.ImmediateState;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import qouteall.q_misc_util.Helper;

import java.lang.reflect.Field;
import java.util.function.Consumer;

public class IrisInterface {

    public static class Invoker {
        public boolean isIrisPresent() {
            return false;
        }

        public boolean isShaders() {
            return false;
        }

        public boolean isRenderingShadowMap() {
            return false;
        }

        public Object getPipeline(LevelRenderer worldRenderer) {
            return null;
        }

        public void setPipeline(LevelRenderer worldRenderer, Object pipeline) {

        }

        public void reloadPipelines() {}

        /** Z scale of the projection while the shader pipeline draws the first-person hand, else 1. */
        public float getHandDepthScale() {
            return 1;
        }

        @Nullable
        public String getShaderpackName() {
            return null;
        }

        /** Packed Iris per-vertex material IDs (entity, blockEntity, renderedItem), or 0 when inactive. */
        public long captureMaterialState() {
            return 0L;
        }

        public void applyMaterialState(long packed) {}

        public void startEntityGroup(MultiBufferSource buffers) {}

        public void endEntityGroup(MultiBufferSource buffers) {}

        public void runWithBlockEntityContext(
            BlockEntity be, MultiBufferSource out, Consumer<MultiBufferSource> render
        ) {
            render.accept(out);
        }
    }

    public static class OnIrisPresent extends Invoker {

        private final Field worldRendererPipelineField = Helper.noError(() -> {
            Field field = LevelRenderer.class.getDeclaredField("pipeline");
            field.setAccessible(true);
            return field;
        });

        @Override
        public boolean isIrisPresent() {
            return true;
        }

        @Override
        public boolean isShaders() {
            return Iris.getCurrentPack().isPresent();
        }

        @Override
        public boolean isRenderingShadowMap() {
            return ShadowRenderer.ACTIVE;
        }

        @Override
        public Object getPipeline(LevelRenderer worldRenderer) {
            return Helper.noError(() ->
                ((WorldRenderingPipeline) worldRendererPipelineField.get(worldRenderer))
            );
        }

        // the pipeline switching is unnecessary when using shaders
        // but still necessary with shaders disabled
        @Override
        public void setPipeline(LevelRenderer worldRenderer, Object pipeline) {
            Helper.noError(() -> {
                worldRendererPipelineField.set(worldRenderer, pipeline);
                return null;
            });
        }

        @Override
        public void reloadPipelines() {
            Iris.getPipelineManager().destroyPipeline();
        }

        @Override
        public float getHandDepthScale() {
            return HandRenderer.INSTANCE.isActive() ? HandRenderer.DEPTH : 1;
        }

        @Nullable
        @Override
        public String getShaderpackName() {
            return Iris.getCurrentPackName();
        }

        @Override
        public long captureMaterialState() {
            if (!isShaders()) return 0L;
            CapturedRenderingState s = CapturedRenderingState.INSTANCE;
            long e = s.getCurrentRenderedEntity() & 0xFFFFFL;
            long b = s.getCurrentRenderedBlockEntity() & 0xFFFFFL;
            long i = s.getCurrentRenderedItem() & 0xFFFFFL;
            return e | (b << 20) | (i << 40) | (1L << 60);
        }

        @Override
        public void applyMaterialState(long packed) {
            if ((packed & (1L << 60)) == 0L || !isShaders()) return;
            CapturedRenderingState s = CapturedRenderingState.INSTANCE;
            s.setCurrentEntity(signExtend20(packed));
            s.setCurrentBlockEntity(signExtend20(packed >>> 20));
            s.setCurrentRenderedItem(signExtend20(packed >>> 40));
        }

        private static int signExtend20(long value) {
            return (int) (((value & 0xFFFFFL) << 44) >> 44);
        }

        @Override
        public void startEntityGroup(MultiBufferSource buffers) {
            if (buffers instanceof Groupable groupable) {
                groupable.startGroup();
            }
        }

        @Override
        public void endEntityGroup(MultiBufferSource buffers) {
            if (buffers instanceof Groupable groupable) {
                groupable.endGroup();
            }
        }

        @Override
        public void runWithBlockEntityContext(
            BlockEntity be, MultiBufferSource out, Consumer<MultiBufferSource> render
        ) {
            Object2IntMap<BlockState> ids = WorldRenderingSettings.INSTANCE.getBlockStateIds();
            if (!isShaders() || ids == null || !ImmediateState.isRenderingLevel) {
                render.accept(out);
                return;
            }
            int previous = CapturedRenderingState.INSTANCE.getCurrentRenderedBlockEntity();
            CapturedRenderingState.INSTANCE.setCurrentBlockEntity(ids.getOrDefault(be.getBlockState(), -1));
            MultiBufferSource wrapped = new BufferSourceWrapper(
                out,
                rt -> OuterWrappedRenderType.wrapExactlyOnce("iris:block_entity", rt, BlockEntityRenderStateShard.INSTANCE)
            );
            try {
                render.accept(wrapped);
            } finally {
                CapturedRenderingState.INSTANCE.setCurrentBlockEntity(previous);
            }
        }
    }

    public static Invoker invoker = new Invoker();
}
