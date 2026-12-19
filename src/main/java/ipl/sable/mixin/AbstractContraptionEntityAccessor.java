package ipl.sable.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Access to Create contraption lifecycle flags needed for seamless cross-dimension relocation. */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.contraptions.AbstractContraptionEntity", remap = false)
public interface AbstractContraptionEntityAccessor {

    @Accessor("skipActorStop")
    void ipl$setSkipActorStop(boolean skip);

    @Accessor("prevPosInvalid")
    boolean ipl$prevPosInvalid();

    @Accessor("prevPosInvalid")
    void ipl$setPrevPosInvalid(boolean invalid);

    @Accessor("initialized")
    boolean ipl$initialized();

    @Invoker("contraptionInitialize")
    void ipl$contraptionInitialize();
}
