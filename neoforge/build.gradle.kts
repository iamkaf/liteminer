import com.iamkaf.multiloader.support.MultiloaderProjectContext

plugins {
    id("com.iamkaf.multiloader.neoforge")
}

val multiloader = MultiloaderProjectContext.of(project)

// Minecraft 1.21.11 through 26.1.2 still ship Liteminer 3, which stores its config with Forge Config API Port instead
// of Konfig. Those lines list it as a required dependency, and liteminer3/ replaces the shared files that differ.
val liteminer3 = "forge-config-api-port" in multiloader.optionalProperty("dependencies.modrinth.required").orEmpty().split(',')
if (liteminer3) {
    tasks.named<Sync>("stageMergedJavaSources") { from(rootProject.file("liteminer3/neoforge/src/main/java")) }
    tasks.named<Sync>("stageMergedResources") { from(rootProject.file("liteminer3/neoforge/src/main/resources")) }
}

dependencies {
    // Open Parties and Claims API, for keeping vein mining out of claims.
    compileOnly(multiloader.catalogFor().findLibrary("opac-common").get()) {
        isTransitive = false
    }
    // Open Parties and Claims at dev runtime wherever the catalog lists it, for the claim test. Non-transitive,
    // because OPAC's metadata can name a Forge Config API Port for another version; the catalog pins the right one.
    multiloader.catalogFor().findLibrary("opac-neoforge").ifPresent { addProvider<MinimalExternalModuleDependency, ExternalModuleDependency>("runtimeOnly", it) { isTransitive = false } }
    // Iris has no catalog entry on lines it doesn't support.
    if (multiloader.versionOrNull(multiloader.catalogFor(), "iris") != null) {
        compileOnly(multiloader.catalogFor().findLibrary("iris").get()) {
            isTransitive = false
        }
    }
}
