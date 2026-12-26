package dev.deftu.minebench.mixin;

//? if neoforge {
/*import dev.deftu.minebench.run.Headless;
import java.util.List;
import net.neoforged.neoforge.client.gui.LoadingErrorScreen;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LoadingErrorScreen.class)
public class LoadingErrorScreenMixin {
    @Shadow
    @Final
    private List<?> modLoadErrors;

    @Shadow
    @Final
    private Runnable nextScreenTask;

    // Mod warnings show before the title screen, so a command-line run would wait here for a click.
    @Inject(method = "init", at = @At("TAIL"))
    private void minebench$skipWarnings(CallbackInfo ci) {
        if (Headless.getRequested() && modLoadErrors.isEmpty()) nextScreenTask.run();
    }
}
*///?}
