package dev.deftu.minebench

import dev.deftu.minebench.api.BenchmarkControl
import dev.deftu.minebench.control.ApiControl
//? if neoforge {
/*import net.neoforged.api.distmarker.Dist
import net.neoforged.fml.common.Mod
*///?} else {
import dev.deftu.minebench.platform.Loader
import dev.deftu.minebench.run.OptionsBackup
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint
//?}

//? if neoforge {
/*// MainMixin restores the options, because 1.21.1 loads mods after it has read them.
@Mod(MineBench.ID, dist = [Dist.CLIENT])
object MineBenchPreLaunch {
    init {
        BenchmarkControl.install(ApiControl)
    }
}
*///?} else {
object MineBenchPreLaunch : PreLaunchEntrypoint {
    override fun onPreLaunch() {
        OptionsBackup.restoreAfterCrash(Loader.gameDirectory)
        BenchmarkControl.install(ApiControl)
    }
}
//?}
