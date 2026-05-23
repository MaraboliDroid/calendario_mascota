# Gradle Migration Design

## Goal

Migrate the existing Eclipse/Ant Android project to a conservative Android Gradle project that opens and builds in Android Studio, while preserving the current Java source, XML layouts, SQLite code, resources, package name, and user-facing behavior.

## Current State

The repository is an old Android project with root-level `AndroidManifest.xml`, `src`, `res`, `libs`, Eclipse metadata, and `project.properties` targeting `android-19`. The GitHub Actions workflow already expects a Gradle wrapper and runs `./gradlew build`, but the repository does not contain Gradle build files or wrapper scripts.

## Recommended Approach

Use a single Gradle module named `app`.

Move Android sources into the standard Gradle layout:

- `AndroidManifest.xml` to `app/src/main/AndroidManifest.xml`
- `src` to `app/src/main/java`
- `res` to `app/src/main/res`
- local jar dependencies from `libs` to `app/libs`

Add root Gradle files:

- `settings.gradle`
- root `build.gradle`
- `gradle.properties`
- Gradle wrapper scripts and wrapper metadata
- `app/build.gradle`

Keep implementation conservative:

- Keep Java as the app language.
- Keep the package `com.example.calendario_mascota`.
- Keep existing `Activity` classes instead of introducing AndroidX or AppCompat.
- Keep existing XML layouts and drawable resources.
- Do not redesign screens or rewrite app logic in this migration.

## Compatibility Choices

Use a recent Android Gradle Plugin and Gradle wrapper compatible with JDK 17, because current Android tooling expects that baseline. Set `compileSdk` to a modern installed/available SDK where possible, keep `minSdk` at `15`, and raise `targetSdk` only as far as needed to build without forcing broad runtime behavior changes.

If old resource or manifest declarations fail under the modern build tools, fix the minimum required issues in place. Avoid broad modernization unless the build requires it.

## AI Work Harness

Add a small repository-local AI harness so future work can start with clear context and repeatable checks:

- `AGENTS.md` with project-specific instructions for AI coding agents.
- `docs/ai/project-overview.md` summarizing app purpose, structure, package names, and current modernization boundary.
- `docs/ai/workflow.md` with the standard loop for making changes: inspect, edit narrowly, build, report.
- `docs/ai/task-template.md` for future task prompts.
- `scripts/ai/check.ps1` as the canonical local verification entrypoint, initially wrapping the Gradle debug build.

The harness should document the repo and automate verification, not add runtime app features or external AI services.

## CI Design

Update `.github/workflows/android.yml` so it:

- sets up a Java version compatible with the chosen Android Gradle Plugin;
- runs the Gradle wrapper that exists in the repo;
- builds the debug app with `./gradlew assembleDebug`.

## Verification

The migration is complete when:

- `./gradlew assembleDebug` succeeds locally, or the remaining blocker is an environment dependency clearly identified;
- the repository has a standard Android Studio Gradle structure;
- the GitHub Actions workflow references existing files and a valid Gradle task;
- the AI harness files exist and point agents to the same verification command;
- no app feature rewrites are included beyond build-required compatibility fixes.

## Out Of Scope

- Kotlin migration
- Jetpack Compose
- AndroidX/AppCompat migration
- Room database migration
- UI redesign
- Authentication or SQLite behavior changes
- New features
- Runtime AI integrations, API keys, chatbots, or cloud agent services
