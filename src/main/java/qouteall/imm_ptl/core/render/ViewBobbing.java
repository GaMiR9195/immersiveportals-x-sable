package qouteall.imm_ptl.core.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import qouteall.imm_ptl.core.ducks.IECamera;
import qouteall.imm_ptl.core.ducks.IEGameRenderer;
import qouteall.imm_ptl.core.render.context_management.RenderStates;

/**
 * View bobbing as a move of the eye, carried through portals like the camera itself.
 *
 * <p>The bobbing stage ({@code bobHurt} and {@code bobView}, vanilla's and whatever mods add
 * there) sways and tilts the view and moves its eye off the camera. Left in the projection, that
 * move is invisible to portals: which side of an opening the view is rendered on follows the
 * camera, so the view jumped whenever the bobbing eye and the camera were on different sides.
 *
 * <p>The stage is evaluated once per frame, before the camera is placed. Its move of the eye is
 * added to the camera of the player's view (and to the probe deciding the cross-portal view), so
 * it passes portals, collides and is transformed into portal passes like any camera point; the
 * projection keeps the sway and tilt only. The image away from portals is unchanged.
 *
 * <p>With shader packs Iris moves the whole stage from the projection into the model-view and
 * evaluates it again in every view; there the model-view keeps the frame's tilt instead
 * ({@link #toShaderModelView}) and the projection stays clean.
 */
public final class ViewBobbing {
    private static long frame = Long.MIN_VALUE;
    private static final Matrix4f tilt = new Matrix4f();
    /** Inverse of the whole stage, eye move included. */
    private static final Matrix4f inverseStage = new Matrix4f();
    /** Eye of the stage in view space: the point it maps onto the view origin. */
    private static final Vector3f eye = new Vector3f();
    
    private ViewBobbing() {}
    
    /** The stage without its move of the eye, for the views of the frame to apply instead of evaluating it. */
    public static void applyTilt(PoseStack poseStack) {
        evaluate();
        poseStack.mulPose(tilt);
    }
    
    /** Moves {@code camera} (set up for the player's view) to the bobbing eye. */
    public static void moveEye(Camera camera) {
        evaluate();
        if (eye.lengthSquared() == 0.0f) return;
        Vector3f offset = camera.rotation().transform(new Vector3f(eye));
        ((IECamera) camera).portal_setPos(camera.getPosition().add(new Vec3(offset)));
    }
    
    /**
     * Iris' model-view of a view, stage · rest, turned into tilt · rest: the eye move is already
     * in the camera, and the stage Iris evaluated for this view is replaced by the frame's.
     */
    public static void toShaderModelView(Matrix4f modelView) {
        evaluate();
        modelView.set(new Matrix4f(tilt).mul(inverseStage).mul(modelView));
    }
    
    private static void evaluate() {
        if (frame == RenderStates.frameIndex) return;
        frame = RenderStates.frameIndex;
        Minecraft client = Minecraft.getInstance();
        IEGameRenderer gameRenderer = (IEGameRenderer) client.gameRenderer;
        float partialTick = RenderStates.getPartialTick();
        PoseStack stage = new PoseStack();
        gameRenderer.ip_bobHurt(stage, partialTick);
        if (client.options.bobView().get()) {
            gameRenderer.ip_bobView(stage, partialTick);
        }
        Matrix4f pose = stage.last().pose();
        pose.invertAffine(inverseStage).getTranslation(eye);
        tilt.set(pose).setTranslation(0.0f, 0.0f, 0.0f);
    }
}
