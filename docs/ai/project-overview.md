# Project Overview

Calendario Mascota is an Android app written in Java with XML layouts. It includes screens for splash/login, menu, profile, registration, pet creation, event creation, and event details.

## Main Paths

- `app/src/main/AndroidManifest.xml`: app manifest and activity declarations.
- `app/src/main/java/com/example/calendario_mascota`: activities, adapters, models, and SQLite helpers.
- `app/src/main/res/layout`: XML layouts.
- `app/src/main/res/drawable-*`: launcher and pet/event image assets.
- `.github/workflows/android.yml`: CI debug build.
- `scripts/ai/check.ps1`: local verification entrypoint.

## Modernization Boundary

The repo has been migrated from Eclipse/Ant layout to Gradle layout. The app remains Java-first and XML-first.
