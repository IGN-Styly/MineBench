package dev.deftu.minebench.mixin;

//? if neoforge {
/*import dev.deftu.minebench.platform.Loader;
import dev.deftu.minebench.run.OptionsBackup;
import net.minecraft.client.main.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Main.class)
public class MainMixin {
    @Inject(method = "main", at = @At("HEAD"))
    private static void minebench$restoreOptions(CallbackInfo ci) {
        OptionsBackup.INSTANCE.restoreAfterCrash(Loader.INSTANCE.getGameDirectory());
    }
}
*///?}
