import net.neoforged.moddevgradle.dsl.NeoForgeExtension
import org.polyfrost.gradle.features.loader.GenerateModsToml

plugins {
    id("org.polyfrost.mod")
    kotlin("jvm")
}

val neoforge = sc.current.project.endsWith("-neoforge")

polyfrost {
    fabricApi = false
    modJson {
        property("flk_version", propOrNull("deps.fabric_language_kotlin").orEmpty())
    }
}

repositories {
    exclusiveContent {
        forRepository { maven("https://repo.lucko.me/") { name = "Lucko" } }
        filter { includeGroup("me.lucko") }
    }
}

evaluationDependsOn(":api")
val apiJar = project(":api").tasks.named<Jar>("jar")

dependencies {
    if (!neoforge) "modImplementation"("net.fabricmc:fabric-language-kotlin:${polyfrost.prop("deps.fabric_language_kotlin")}")
    implementation(project(":api"))
    compileOnly("me.lucko:spark-api:0.1-SNAPSHOT")
}

val legacy = sc.current.parsed < "1.21"
val worldVariant = when {
    legacy -> "legacy"
    sc.current.parsed >= "26.2" -> "26.2"
    sc.current.parsed >= "26.1" -> "26.1"
    else -> "1.21"
}

tasks.processResources {
    inputs.property("worldVariant", worldVariant)
    val worlds = "assets/minebench/worlds/"
    val keep = setOf("$worldVariant.zip", if (legacy) "legacy.json" else "modern.json")
    exclude {
        val path = it.relativePath.pathString
        path.startsWith(worlds) && path.removePrefix(worlds) !in keep
    }
}

tasks.jar {
    from(apiJar.map { zipTree(it.archiveFile) }) {
        exclude("META-INF/MANIFEST.MF")
    }
}

// The dev client loads the mod from its classes, so the API has to be part of the mod there too.
if (neoforge) {
    val apiMain = project(":api").extensions.getByType<SourceSetContainer>()["main"]
    configure<NeoForgeExtension> { mods.named(polyfrost.prop("mod.id")) { sourceSet(apiMain) } }
}

// NeoForge 26.3 warns about the logoFile polyfrost-gradle writes.
if (neoforge && sc.current.parsed >= "26.3") {
    tasks.named<GenerateModsToml>("generateModsToml") {
        val dir = outputDir
        doLast {
            val toml = dir.file("META-INF/neoforge.mods.toml").get().asFile
            toml.writeText(toml.readText().replace("logoFile = ", "iconFile = "))
        }
    }
}
