# Migration of activity_main.xml to Jetpack Compose

This plan outlines the steps to migrate the current XML-based layout to Jetpack Compose. This includes setting up Kotlin and Compose in the project, converting the main activity to Kotlin, and implementing the UI using Compose components.

## User Review Required

> [!IMPORTANT]
> This migration will convert `MainActivity.java` to `MainActivity.kt`. If you have other Java code that depends on `MainActivity` in a way that is sensitive to this change, please let me know.
> We will also be adding the Kotlin and Compose Compiler plugins to your build configuration.

## Proposed Changes

### Build Configuration

#### [MODIFY] [libs.versions.toml](file:///D:/Assignments/As/Assignment1/gradle/libs.versions.toml)
- Add versions for Kotlin, Compose, and Compose Compiler plugin.
- Add library definitions for Compose UI, Material 3, and Activity Compose.
- Add plugin definitions for Kotlin Android and Compose Compiler.

#### [MODIFY] [build.gradle (root)](file:///D:/Assignments/As/Assignment1/build.gradle)
- Add the Kotlin and Compose Compiler plugins to the `plugins` block.

#### [MODIFY] [app/build.gradle](file:///D:/Assignments/As/Assignment1/app/build.gradle)
- Apply the Kotlin Android and Compose Compiler plugins.
- Enable Compose in the `buildFeatures` block.
- Add Compose dependencies.

### Source Code

#### [NEW] [MainActivity.kt](file:///D:/Assignments/As/Assignment1/app/src/main/java/com/example/assignment1/MainActivity.kt)
- Create a new Kotlin activity that uses `setContent` to host the Compose UI.
- Implement a Composable function that replicates the "Hello Android" UI from `activity_main.xml`.

#### [DELETE] [MainActivity.java](file:///D:/Assignments/As/Assignment1/app/src/main/java/com/example/assignment1/MainActivity.java)
- Remove the old Java activity.

#### [DELETE] [activity_main.xml](file:///D:/Assignments/As/Assignment1/app/src/main/res/layout/activity_main.xml)
- Remove the old XML layout.

## Verification Plan

### Automated Tests
- Run `./gradlew assembleDebug` to ensure the project builds successfully with the new configuration.

### Manual Verification
- Deploy the app to a device/emulator and verify that "Hello Android" is displayed correctly with proper edge-to-edge support.
