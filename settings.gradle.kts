plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
rootProject.name = "aoc2026"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
    versionCatalogs {
        create("openrndr") {
            from("org.openrndr:openrndr-module-catalog:0.5.0")
        }
    }
}
