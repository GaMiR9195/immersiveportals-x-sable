package qouteall.imm_ptl.core.compat.iris_compatibility;

import net.irisshaders.iris.Iris;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

/**
 * The depth of the view being composited before its translucent geometry (Iris' {@code depthtex1}),
 * as a depth-only framebuffer: portal visibility is tested there, so water or stained glass in
 * front of a portal does not hide its world. Render thread only.
 */
final class IrisPreTranslucentDepth {
    private static int framebuffer;

    private IrisPreTranslucentDepth() {}

    /** Binds the framebuffer for drawing; false (nothing bound) when the pipeline has no such depth. */
    static boolean bind() {
        if (!(Iris.getPipelineManager().getPipelineNullable() instanceof IrisRenderingPipeline pipeline)) return false;
        int texture = ((IEIrisNewWorldRenderingPipeline) pipeline).ip_getRenderTargets()
            .getDepthTextureNoTranslucents().getTextureId();
        if (framebuffer == 0) framebuffer = GL30.glGenFramebuffers();
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, framebuffer);
        // Attached every time: Iris recreates the texture on resize and pack reload.
        GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_DEPTH_ATTACHMENT, GL11.GL_TEXTURE_2D, texture, 0);
        GL11.glDrawBuffer(GL11.GL_NONE);
        GL11.glReadBuffer(GL11.GL_NONE);
        return GL30.glCheckFramebufferStatus(GL30.GL_FRAMEBUFFER) == GL30.GL_FRAMEBUFFER_COMPLETE;
    }
}
