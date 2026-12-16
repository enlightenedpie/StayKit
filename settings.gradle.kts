pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "StayKit"
include(":staykit-core")
project(":staykit-core").projectDir = file("android/staykit-core")
