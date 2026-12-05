# DataLens Mobile

Standalone Kotlin Multiplatform companion application for DataLens Web.

## Architecture

- **Repository:** `Phoxtra1/datalens-mob`
- **Backend:** Existing Supabase project `feszkcqrozbktfztaalq`
- **Android:** Native Android application
- **iOS:** Kotlin Multiplatform iOS framework, with a SwiftUI host application to be completed on macOS/Xcode
- **Shared code:** Authentication contracts, configuration, networking foundation, application state and Compose UI

DataLens Mobile is a companion client. It does not duplicate the enterprise administration and infrastructure-management workspace in DataLens Web.

## Backend configuration

The Supabase project URL is:

`https://feszkcqrozbktfztaalq.supabase.co`

Provide the Supabase **publishable/anon key** locally as `SUPABASE_PUBLISHABLE_KEY`. Never put a service-role key in this application.

For local Android Studio builds, add this to the project's untracked `local.properties` file:

```properties
supabase.publishableKey=YOUR_SUPABASE_PUBLISHABLE_KEY
```

The application reads the key through the Gradle build configuration. Do not commit real credentials or private secrets. The publishable key is intended for client use, but database access must still be protected by Supabase Auth and Row Level Security.

## Project modules

- `composeApp`: shared Kotlin Multiplatform application module, Android app target, iOS framework targets and shared Compose UI.
- `iosApp`: SwiftUI host-app source entry point. Generate/open the Xcode project on macOS with Xcode when preparing an installable iOS app.

## Build

Open this repository's root folder in Android Studio (not an individual subfolder). Allow Gradle to sync. The Android app can be run from the `composeApp` run configuration after SDK setup.

A Gradle wrapper JAR is not checked in by this initial bootstrap. Generate the wrapper using a compatible local Gradle installation after the first successful Gradle sync, then commit the wrapper files.

Actual iOS compilation, signing and IPA generation require macOS and Xcode.

## Current implementation status

This commit establishes the multiplatform project foundation and initial application shell. It does not claim that live monitoring, PDP collection, push notifications, or device-security actions are implemented. Those capabilities will be integrated only against supported APIs and verified platform permissions.
