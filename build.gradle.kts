plugins {
    kotlin("jvm") version "2.4.21"
}

group = "org.example"
version = "1.0-SNAPSHOT"

val z3Version = "5.4.1"

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter-params")
    implementation(openrndr.bundles.basic)
    implementation(openrndr.bundles.video)
    runtimeOnly(openrndr.bundles.runtime.sdl)
    runtimeOnly(openrndr.gl3)
    implementation(openrndr.dialogs)
    implementation(openrndr.orextensions)
    implementation("org.slf4j:slf4j-api:2.0.17")
    runtimeOnly("org.slf4j:slf4j-simple:2.0.17")
    implementation("org.sosy-lab:javasmt-solver-z3:$z3Version")
}

kotlin {
    jvmToolchain(25)
}

tasks.test { jvmArgs("-Xss1024m") }

configurations.matching { it.name.endsWith("runtimeClasspath", ignoreCase = true) }.configureEach {
    val osName = System.getProperty("os.name").lowercase()
    val os = when {
        "mac" in osName -> OperatingSystemFamily.MACOS
        "win" in osName -> OperatingSystemFamily.WINDOWS
        else -> OperatingSystemFamily.LINUX
    }
    val arch = when (System.getProperty("os.arch")) {
        "arm64", "aarch64" -> MachineArchitecture.ARM64
        else -> MachineArchitecture.X86_64
    }
    attributes {
        attribute(OperatingSystemFamily.OPERATING_SYSTEM_ATTRIBUTE, objects.named(os))
        attribute(MachineArchitecture.ARCHITECTURE_ATTRIBUTE, objects.named(arch))
    }
}

// javasmt-solver-z3 ships native libs as separate classifier artifacts; Z3's loader expects them
// on the classpath under /com/microsoft/z3/native/<platform>/.
val hostOs = System.getProperty("os.name").lowercase().let {
    when {
        "mac" in it -> "osx"
        "win" in it -> "windows"
        else -> "linux"
    }
}
val hostArch = if (System.getProperty("os.arch") in setOf("arm64", "aarch64")) "arm64" else "x64"
val nativeExt = when (hostOs) {
    "osx" -> "dylib"
    "windows" -> "dll"
    else -> "so"
}

val z3Natives by configurations.creating
dependencies {
    z3Natives("org.sosy-lab:javasmt-solver-z3:$z3Version:libz3-$hostArch@$nativeExt")
    z3Natives("org.sosy-lab:javasmt-solver-z3:$z3Version:libz3java-$hostArch@$nativeExt")
}

val prepareZ3Natives by tasks.registering(Sync::class) {
    from(z3Natives)
    into(layout.buildDirectory.dir("generated/z3-natives/com/microsoft/z3/native/$hostOs-$hostArch"))
    rename { name ->
        val lib = if ("libz3java" in name) "z3java" else "z3"
        "lib$lib.$nativeExt"
    }
}

sourceSets.main {
    resources.srcDir(files(layout.buildDirectory.dir("generated/z3-natives")).builtBy(prepareZ3Natives))
}

tasks.test {
    useJUnitPlatform()
}