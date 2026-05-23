# Agent Instructions

## Project

Calendario Mascota is a legacy Java Android app for managing pets and calendar events. The current modernization boundary is conservative: keep Java activities, XML layouts, SQLite behavior, resources, and package names unless a task explicitly asks for a broader rewrite.

## Build And Verification

Use this command before reporting success:

```powershell
powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1
```

The check script runs the Gradle debug build. On Windows, it auto-detects the default Android Studio SDK path under `%LOCALAPPDATA%\Android\Sdk` when `ANDROID_HOME` is not already set. If Android SDK packages are missing locally, report the missing environment dependency with the exact command output.

## Editing Rules

- Keep app code under `app/src/main/java`.
- Keep resources under `app/src/main/res`.
- Keep package `com.example.calendario_mascota` unless the user asks to rename it.
- Prefer small, focused changes.
- Do not introduce AndroidX, Kotlin, Compose, Room, remote AI APIs, or UI redesigns unless requested.
- Do not commit generated build outputs.
