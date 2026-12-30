// Fabric-only build for Minecraft 26.4.1. Sources stay in the common/ and fabric/ folders.
plugins {
    java
    id("net.fabricmc.fabric-loom") version "1.20.2"
}

base {
    archivesName.set("chipped-fabric-${property("minecraft_version")}")
}

repositories {
    maven("https://maven.teamresourceful.com/repository/maven-public/")
    maven("https://maven.blamejared.com/")
    exclusiveContent {
        forRepository { maven("https://api.modrinth.com/maven") }
        filter { includeGroup("maven.modrinth") }
    }
}

sourceSets.main {
    java.setSrcDirs(listOf("common/src/main/java", "fabric/src/main/java"))
    resources.setSrcDirs(listOf("common/src/main/resources", "common/src/main/generated/resources"))
}

dependencies {
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    implementation("net.fabricmc:fabric-loader:${property("loader_version")}")
    implementation("net.fabricmc.fabric-api:fabric-api:${property("fabric_api_version")}")

    implementation("maven.modrinth:resourceful-lib:${property("resourceful_lib_version")}")
    implementation("maven.modrinth:athena-ctm:${property("athena_version")}")

    compileOnly("mezz.jei:jei-${property("minecraft_version")}-fabric-api:${property("jei_version")}")
    runtimeOnly("mezz.jei:jei-${property("minecraft_version")}-fabric:${property("jei_version")}")

    compileOnly("com.teamresourceful:resourceful-service-plugin:${property("service_plugin_version")}")
    annotationProcessor("com.teamresourceful:resourceful-service-plugin:${property("service_plugin_version")}")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(25)
    options.encoding = "UTF-8"
    options.compilerArgs.add("-Xplugin:ServicePlugin --service-plugin-platform=fabric")
}

tasks.processResources {
    val modVersion = project.version.toString()
    inputs.property("version", modVersion)
    exclude(".cache", "META-INF/neoforge.mods.toml")
    filesMatching("fabric.mod.json") { expand("version" to modVersion) }
}

tasks.jar {
    from("LICENSE")
}
