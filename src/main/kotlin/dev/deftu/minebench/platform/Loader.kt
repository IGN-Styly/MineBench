package dev.deftu.minebench.platform

import dev.deftu.minebench.api.MineBenchEntrypoint
import java.io.File
//? if neoforge {
/*import net.neoforged.fml.ModList
import net.neoforged.fml.loading.FMLLoader
import net.neoforged.fml.loading.FMLPaths
*///?} else {
import net.fabricmc.loader.api.FabricLoader
//?}

/** Everything MineBench asks the mod loader for. */
object Loader {
    class Entrypoint(val modId: String, val create: () -> MineBenchEntrypoint)

    //? if neoforge {
    /*val gameDirectory: File
        get() = FMLPaths.GAMEDIR.get().toFile()

    val isDevelopment: Boolean
        //? if >=1.21.10 {
        get() = !FMLLoader.getCurrent().isProduction
        //?} else {
        /^get() = !FMLLoader.isProduction()
        ^///?}

    fun isModLoaded(id: String): Boolean = ModList.get().isLoaded(id)

    fun modVersion(id: String): String? = ModList.get().getModContainerById(id).map { it.modInfo.version.toString() }.orElse(null)

    fun mods(): Map<String, String> = ModList.get().mods.associate { it.modId to it.version.toString() }

    // NeoForge has no entrypoints, so mods name their classes under [modproperties.<modid>] in neoforge.mods.toml.
    fun entrypoints(): List<Entrypoint> = ModList.get().mods.flatMap { mod ->
        val classes = when (val value = mod.modProperties["minebench"]) {
            is String -> listOf(value)
            is List<*> -> value.filterIsInstance<String>()
            else -> emptyList()
        }
        classes.map { name -> Entrypoint(mod.modId) { instance(Class.forName(name)) } }
    }

    private fun instance(type: Class<*>): MineBenchEntrypoint {
        val kotlinObject = type.fields.firstOrNull { it.name == "INSTANCE" }
        return (kotlinObject?.get(null) ?: type.getDeclaredConstructor().newInstance()) as MineBenchEntrypoint
    }
    *///?} else {
    val gameDirectory: File
        get() = FabricLoader.getInstance().gameDir.toFile()

    val isDevelopment: Boolean
        get() = FabricLoader.getInstance().isDevelopmentEnvironment

    fun isModLoaded(id: String): Boolean = FabricLoader.getInstance().isModLoaded(id)

    fun modVersion(id: String): String? = FabricLoader.getInstance().getModContainer(id).map { it.metadata.version.friendlyString }.orElse(null)

    fun mods(): Map<String, String> = FabricLoader.getInstance().allMods.associate { it.metadata.id to it.metadata.version.friendlyString }

    fun entrypoints(): List<Entrypoint> = FabricLoader.getInstance()
        .getEntrypointContainers("minebench", MineBenchEntrypoint::class.java)
        .map { Entrypoint(it.provider.metadata.id) { it.entrypoint } }
    //?}
}
