package qouteall.imm_ptl.core.render;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import qouteall.imm_ptl.core.IPCGlobal;
import qouteall.imm_ptl.core.IPGlobal;
import qouteall.imm_ptl.core.ducks.IECamera;
import qouteall.imm_ptl.core.render.context_management.RenderStates;
import qouteall.imm_ptl.core.render.context_management.WorldRenderInfo;


/**
 * The main view rendered from beyond portals the player has not gone through: the detached
 * third-person camera behind portals the player stands in front of, or a first-person eye carried
 * through a portal before the player (isometric view, smoothed eye height).
 *
 * <p>In third person the camera is where the camera itself (vanilla's or a camera mod's) puts it
 * this frame, with its block collision passing portals ({@link PortalCameraClip}): a camera
 * that ends up behind portals is rendered beyond all of them ({@link PortalCameraPath}), so its
 * distance, offsets and zoom animations carry through the openings unchanged.
 */
public class CrossPortalViewRendering {
    private static final Minecraft client = Minecraft.getInstance();
    
    /** Portals this far from a camera can be close enough to its view to matter. */
    private static final double CLEARANCE_RANGE = 4;
    private static final double NO_PORTAL = 100;
    
    /** Frame the view camera was set up for. */
    private static long probeFrame = Long.MIN_VALUE;
    
    private static long viewFrame = Long.MIN_VALUE;
    @Nullable private static Entity viewEntity;
    @Nullable private static CrossPortalCamera view;
    /** The portals the view being rendered lies beyond, empty outside a cross-portal view. */
    private static PortalCameraPath renderingPath = PortalCameraPath.NONE;
    
    private CrossPortalViewRendering() {}
    
    /** The portals between the player and the view being rendered, when it is a cross-portal view. */
    public static PortalCameraPath renderingPath() {
        return renderingPath;
    }
    
    /** The portals between the eyes and the camera, and the camera beyond them. */
    private record CrossPortalCamera(PortalCameraPath path, Vec3 position) {}
    
    /** Renders the cross-portal view when the camera is through a portal; true if rendered. */
    public static boolean renderCrossPortalView() {
        if (!IPGlobal.enableCrossPortalView || client.level == null || client.cameraEntity == null) {
            return false;
        }
        CrossPortalCamera crossPortal = crossPortalCamera(client.cameraEntity, RenderStates.getPartialTick());
        if (crossPortal == null) {
            return false;
        }
        
        ((IECamera) RenderStates.originalCamera).portal_setPos(crossPortal.position());
        
        PortalCameraPath path = crossPortal.path();
        WorldRenderInfo worldRenderInfo = new WorldRenderInfo.Builder()
            .setWorld(path.endWorld())
            .setCameraPos(crossPortal.position())
            .setCameraTransformation(path.cameraTransformation())
            .setOverwriteCameraTransformation(false)
            .setDescription(null)
            .setRenderDistance(client.options.getEffectiveRenderDistance())
            // It is the player's own view: the hand stays (vanilla draws it in first person only),
            // also while only the bobbing eye is past an opening.
            .setDoRenderHand(true)
            // the bobbing eye offset is in the camera position, its sway and tilt as in the normal view
            .setEnableViewBobbing(true)
            .build();
        
        renderingPath = path;
        try {
            IPCGlobal.renderer.invokeWorldRendering(worldRenderInfo);
        }
        finally {
            renderingPath = PortalCameraPath.NONE;
        }
        
        return true;
    }
    
    @Nullable
    private static CrossPortalCamera crossPortalCamera(Entity cameraEntity, float partialTick) {
        if (viewFrame != RenderStates.renderStartNanoTime || viewEntity != cameraEntity) {
            viewFrame = RenderStates.renderStartNanoTime;
            viewEntity = cameraEntity;
            view = resolveCrossPortalCamera(cameraEntity, partialTick);
        }
        return view;
    }
    
    /**
     * First person: the eye carried through the portals before its isometric position. Third
     * person: the camera through the portals between the eyes and where the camera was placed; a
     * camera moved sideways off the eyes' line (shoulder cameras) is taken through the portal its
     * own rays passed.
     */
    @Nullable
    private static CrossPortalCamera resolveCrossPortalCamera(Entity cameraEntity, float partialTick) {
        Camera camera = setupLocalCamera(cameraEntity, partialTick);
        Vec3 cameraPos = camera.getPosition();
        Vec3 eyePos = cameraEntity.getEyePosition(partialTick);
        var passable = PortalCameraClip.passableFor(cameraEntity);
        boolean thirdPerson = isThirdPerson();
        Vec3 lineEnd = thirdPerson ? cameraPos : TransformationManager.getIsometricAdjustedCameraPos(camera);
        PortalCameraPath path = PortalCameraPath.trace(client.level, eyePos, lineEnd, passable);
        if (path.isEmpty() && thirdPerson) {
            path = PortalCameraClip.pathBehind(cameraPos, passable);
        }
        return path.isEmpty() ? null : new CrossPortalCamera(path, path.transform(cameraPos));
    }
    
    /** The player's view camera, set up once for the frame ({@link FrameCameraInputs#setUpView}). */
    private static Camera setupLocalCamera(Entity cameraEntity, float partialTick) {
        Camera camera = client.gameRenderer.getMainCamera();
        if (probeFrame == RenderStates.renderStartNanoTime && camera.getEntity() == cameraEntity) {
            return camera;
        }
        probeFrame = RenderStates.renderStartNanoTime;
        FrameCameraInputs.setUpView(camera, () ->
            camera.setup(client.level, cameraEntity, isThirdPerson(), isFrontView(), partialTick));
        return camera;
    }
    
    private static boolean isFrontView() {
        return client.options.getCameraType().isMirrored();
    }
    
    private static boolean isThirdPerson() {
        return !client.options.getCameraType().isFirstPerson();
    }
}
