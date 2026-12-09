import com.iamkaf.multiloader.support.MultiloaderProjectContext

plugins {
    id("com.iamkaf.multiloader.common")
}

val multiloader = MultiloaderProjectContext.of(project)

// Minecraft 1.21.11 through 26.1.2 still ship Liteminer 3, which stores its config with Forge Config API Port instead
// of Konfig. Those lines list it as a required dependency, and liteminer3/ replaces the shared files that differ.
val liteminer3 = "forge-config-api-port" in multiloader.optionalProperty("dependencies.modrinth.required").orEmpty().split(',')
if (liteminer3) {
    dependencies {
        compileOnly(multiloader.catalogFor().findLibrary("forgeconfigapiport-common-neoforgeapi").get())
    }
    tasks.named<Sync>("stageMergedJavaSources") { from(rootProject.file("liteminer3/common/src/main/java")) }
}

dependencies {
    // Open Parties and Claims API, for keeping vein mining out of claims.
    compileOnly(multiloader.catalogFor().findLibrary("opac-common").get()) {
        isTransitive = false
    }
    // Iris has no catalog entry on lines it doesn't support.
    if (multiloader.versionOrNull(multiloader.catalogFor(), "iris") != null) {
        compileOnly(multiloader.catalogFor().findLibrary("iris").get()) {
            isTransitive = false
        }
    }
}

sourceSets.named("test") {
    java.srcDir(rootProject.file("test/unit"))
    compileClasspath += sourceSets.main.get().compileClasspath
    runtimeClasspath += sourceSets.main.get().compileClasspath
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}
