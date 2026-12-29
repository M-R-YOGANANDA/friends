# FocusCircle

FocusCircle is a Kotlin + Jetpack Compose, offline-first productivity circle for students and friends. It keeps a local identity and local state, provides explicit sharing controls, focus sessions and isolated circles, and is designed to add UsageStats and authenticated peer synchronization without a hosted backend.

## Build

The project targets Android 10 (API 29) and compile SDK 35. Java 17 is required; Android Studio's bundled JBR is supported. Run `run.bat` from Windows after generating the Gradle wrapper (`gradle wrapper --gradle-version 8.7`) or opening the project in Android Studio. The script runs unit tests, builds the debug APK, and copies it to `dist\FocusCircle.apk`.

## Current implemented foundation

- Local onboarding identity and display name.
- Compose Material 3 responsive UI with light/dark system theme support.
- Home dashboard, focus session state, circles, insights and privacy profile screens.
- No fabricated usage, ranking or network data; empty states say when more local data is required.
- Explicit current-activity sharing toggle.
- Circle creation with isolated local IDs.
- Deep-link entry point for `focuscircle://invite`.
- Android permissions and backup policy are conservative by default.

## Limitations

The requirements document describes a very large production system. This repository contains the buildable product foundation and UI shell; UsageStats aggregation, Room event log, NSD/TLS transport, QR scanning, and full decentralized sync still require implementation and physical-device validation before those features can honestly be marked complete. No hosted backend, external AI, ads, or fake connectivity is included.

## Installation

Enable USB debugging on exactly one authorized Android device and run `install.bat`. For two-device testing, use the same Wi-Fi/hotspot and implement/validate the peer transport before relying on synchronized data.
