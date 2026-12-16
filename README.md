# TaskList

Create, complete and delete offline tasks with persistent Android storage.

## Run locally

Open this directory in Android Studio with JDK 17, Gradle 8.11.1 and Android SDK 35. Sync the project and run the app module on API 26 or later.

Changes are written to private app preferences.

## Project structure

The Android activity owns the screen and events. TaskList lives in the domain package and isolates business behavior.

## Verification

Compile the app module with SDK 35 and exercise the screen on a device or emulator.
