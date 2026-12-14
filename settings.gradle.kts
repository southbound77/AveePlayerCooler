pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io") // QuadFlask colour picker, same one Avee 1.2 uses
    }
}
rootProject.name = "AveePlayerCooler"
include(":app")
include(":vizengine")
