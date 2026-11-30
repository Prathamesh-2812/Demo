pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

val localPropsFile = File(settingsDir, "local.properties")
val localProps = java.util.Properties()
if (localPropsFile.exists()) {
    localPropsFile.inputStream().use { localProps.load(it) }
}
val currentSdk = localProps.getProperty("sdk.dir")
if (currentSdk.isNullOrBlank() || !File(currentSdk).isDirectory) {
    val userHome = System.getProperty("user.home")
    val localAppData = System.getenv("LOCALAPPDATA")
    val candidates = listOfNotNull(
        System.getenv("ANDROID_HOME"),
        System.getenv("ANDROID_SDK_ROOT"),
        localAppData?.let { "$it\\Android\\Sdk" },
        "$userHome\\AppData\\Local\\Android\\Sdk",
        "$userHome/Library/Android/sdk",
        "$userHome/Android/Sdk"
    )
    val detectedSdk = candidates.firstOrNull { File(it).isDirectory }
    if (detectedSdk != null) {
        localProps.setProperty("sdk.dir", detectedSdk)
        localPropsFile.outputStream().use {
            localProps.store(it, "Auto-configured Android SDK path")
        }
    }
}

rootProject.name = "Assignment4"
include(":app")
 