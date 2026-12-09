import com.iamkaf.multiloader.support.MultiloaderProjectContext

plugins {
    id("com.iamkaf.multiloader.fabric")
}

val multiloader = MultiloaderProjectContext.of(project)

// Minecraft 1.21.11 through 26.1.2 still ship Liteminer 3, which stores its config with Forge Config API Port instead
// of Konfig. Those lines list it as a required dependency, and liteminer3/ replaces the shared files that differ.
val liteminer3 = "forge-config-api-port" in multiloader.optionalProperty("dependencies.modrinth.required").orEmpty().split(',')
if (liteminer3) {
    dependencies {
        val configuration = if (multiloader.useUnobfuscatedMinecraft()) "implementation" else "modImplementation"
        add(configuration, multiloader.catalogFor().findLibrary("forgeconfigapiport-fabric").get())
    }
    tasks.named<Sync>("stageMergedJavaSources") { from(rootProject.file("liteminer3/fabric/src/main/java")) }
    tasks.named<Sync>("stageMergedResources") { from(rootProject.file("liteminer3/fabric/src/main/resources")) }
}

// Forge Config API Port for OPAC at dev runtime on the obfuscated lines. Loom strips the night-config jars it
// bundles, and C2ME's older bundled copy then wins, so the jar goes into the mods folder whole, like C2ME's.
val opacFcapRuntime = configurations.create("opacFcapRuntime") { isTransitive = false }
val stageOpacFcap = tasks.register<Copy>("stageOpacFcapClientRuntimeMod") {
    from(opacFcapRuntime)
    into(layout.projectDirectory.dir("runs/client/mods"))
}
tasks.matching { it.name == "runClient" }.configureEach { dependsOn(stageOpacFcap) }

dependencies {
    // Open Parties and Claims API, for keeping vein mining out of claims.
    compileOnly(multiloader.catalogFor().findLibrary("opac-common").get()) {
        isTransitive = false
    }
    // Open Parties and Claims at dev runtime wherever the catalog lists it, for the claim test. Non-transitive,
    // because OPAC's metadata can name a Forge Config API Port for another version; the catalog pins the right one.
    val opacRuntime = if (multiloader.useUnobfuscatedMinecraft()) "runtimeOnly" else "modRuntimeOnly"
    multiloader.catalogFor().findLibrary("opac-fabric").ifPresent { opac ->
        addProvider<MinimalExternalModuleDependency, ExternalModuleDependency>(opacRuntime, opac) { isTransitive = false }
        // Liteminer 3 already brings its own Forge Config API Port.
        multiloader.catalogFor().findLibrary("opac-fcap-fabric").filter { !liteminer3 }.ifPresent { fcap ->
            if (multiloader.useUnobfuscatedMinecraft()) {
                addProvider<MinimalExternalModuleDependency, ExternalModuleDependency>("runtimeOnly", fcap) { isTransitive = false }
            } else {
                addProvider<MinimalExternalModuleDependency, ExternalModuleDependency>(opacFcapRuntime.name, fcap) { isTransitive = false }
            }
        }
    }
    // Iris has no catalog entry on lines it doesn't support.
    if (multiloader.versionOrNull(multiloader.catalogFor(), "iris") != null) {
        val irisConfiguration = if (multiloader.useUnobfuscatedMinecraft()) "compileOnly" else "modCompileOnly"
        addProvider<MinimalExternalModuleDependency, ExternalModuleDependency>(
            irisConfiguration, multiloader.catalogFor().findLibrary("iris").get()
        ) {
            isTransitive = false
        }
    }
}
