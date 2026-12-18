package ipl.sable.mixin.client;

import net.minecraft.client.CameraType;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Options.class)
public interface OptionsCameraTypeAccessor {
    /** The camera type the player chose; views drawing the player from outside report third person. */
    @Accessor("cameraType")
    CameraType ipl$getCameraType();
}
