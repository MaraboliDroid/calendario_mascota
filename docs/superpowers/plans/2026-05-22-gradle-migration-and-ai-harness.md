# Gradle Migration And AI Harness Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Convert the old Eclipse/Ant Android app into a conservative Android Gradle project and add a lightweight AI work harness for future repository tasks.

**Architecture:** Use one `app` Android application module with Java sources and XML resources moved into Gradle's standard directory layout. Keep the app runtime behavior unchanged and add repository-only AI guidance plus a single verification script that wraps the Gradle debug build.

**Tech Stack:** Android Gradle Plugin 9.2.0, Gradle 9.4.1 wrapper, JDK 17, Java Android activities, XML resources, PowerShell verification script.

---

## File Structure

- Create `settings.gradle`: names the root project and includes `:app`.
- Create `build.gradle`: configures the Android application plugin version.
- Create `gradle.properties`: sets Gradle and Android build defaults.
- Create `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.properties`, and `gradle/wrapper/gradle-wrapper.jar`: lets the repo build without a globally installed Gradle.
- Create `app/build.gradle`: configures namespace, SDK versions, Java compatibility, and local jar dependency lookup.
- Move `AndroidManifest.xml` to `app/src/main/AndroidManifest.xml`.
- Move `src` to `app/src/main/java`.
- Move `res` to `app/src/main/res`.
- Move `libs` to `app/libs` if it contains files.
- Modify `.github/workflows/android.yml`: use JDK 17 and run `./gradlew assembleDebug`.
- Create `AGENTS.md`: top-level AI agent instructions.
- Create `docs/ai/project-overview.md`: concise app and repo map.
- Create `docs/ai/workflow.md`: standard working loop and verification command.
- Create `docs/ai/task-template.md`: future AI task template.
- Create `scripts/ai/check.ps1`: canonical local verification command.

---

### Task 1: Add Gradle Root Configuration

**Files:**
- Create: `settings.gradle`
- Create: `build.gradle`
- Create: `gradle.properties`

- [ ] **Step 1: Create `settings.gradle`**

```groovy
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
    }
}

rootProject.name = 'CalendarioMascota'
include ':app'
```

- [ ] **Step 2: Create root `build.gradle`**

```groovy
plugins {
    id 'com.android.application' version '9.2.0' apply false
}
```

- [ ] **Step 3: Create `gradle.properties`**

```properties
org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8
android.useAndroidX=false
android.nonTransitiveRClass=true
```

- [ ] **Step 4: Verify root files are present**

Run: `Get-ChildItem settings.gradle,build.gradle,gradle.properties`

Expected: all three files are listed.

---

### Task 2: Convert To A Single App Module

**Files:**
- Create: `app/build.gradle`
- Move: `AndroidManifest.xml` to `app/src/main/AndroidManifest.xml`
- Move: `src` to `app/src/main/java`
- Move: `res` to `app/src/main/res`
- Move: `libs` to `app/libs`

- [ ] **Step 1: Create module directories**

Run:

```powershell
New-Item -ItemType Directory -Force -Path app/src/main/java,app/src/main/res,app/libs
```

Expected: directories are created or already exist.

- [ ] **Step 2: Move Android project files into Gradle layout**

Run:

```powershell
Move-Item -LiteralPath AndroidManifest.xml -Destination app/src/main/AndroidManifest.xml
Move-Item -LiteralPath src\* -Destination app/src/main/java
Move-Item -LiteralPath res\* -Destination app/src/main/res
if (Test-Path libs) {
    Move-Item -LiteralPath libs\* -Destination app/libs -ErrorAction SilentlyContinue
}
```

Expected: manifest, Java packages, resources, and jars are under `app/src/main` or `app/libs`.

- [ ] **Step 3: Create `app/build.gradle`**

```groovy
plugins {
    id 'com.android.application'
}

android {
    namespace 'com.example.calendario_mascota'
    compileSdk 36

    defaultConfig {
        applicationId 'com.example.calendario_mascota'
        minSdk 15
        targetSdk 19
        versionCode 1
        versionName '1.0'
    }

    compileOptions {
        sourceCompatibility JavaVersion.VERSION_17
        targetCompatibility JavaVersion.VERSION_17
    }
}

dependencies {
    implementation fileTree(dir: 'libs', include: ['*.jar'])
}
```

- [ ] **Step 4: Verify Gradle layout**

Run:

```powershell
Test-Path app/src/main/AndroidManifest.xml
Test-Path app/src/main/java/com/example/calendario_mascota/MainActivity.java
Test-Path app/src/main/res/layout/activity_main.xml
```

Expected: each command prints `True`.

---

### Task 3: Add Gradle Wrapper

**Files:**
- Create: `gradlew`
- Create: `gradlew.bat`
- Create: `gradle/wrapper/gradle-wrapper.properties`
- Create or download: `gradle/wrapper/gradle-wrapper.jar`

- [ ] **Step 1: Download the Gradle 9.4.1 wrapper distribution metadata**

Create `gradle/wrapper/gradle-wrapper.properties` with:

```properties
distributionBase=GRADLE_USER_HOME
distributionPath=wrapper/dists
distributionUrl=https\://services.gradle.org/distributions/gradle-9.4.1-bin.zip
networkTimeout=10000
validateDistributionUrl=true
zipStoreBase=GRADLE_USER_HOME
zipStorePath=wrapper/dists
```

- [ ] **Step 2: Add standard wrapper scripts**

Add Unix `gradlew` and Windows `gradlew.bat` scripts compatible with the Gradle wrapper. Keep them unmodified except for normal line endings.

- [ ] **Step 3: Add `gradle-wrapper.jar`**

Download `gradle-wrapper.jar` from the Gradle 9.4.1 distribution or generate it with a temporary Gradle install, then place it at `gradle/wrapper/gradle-wrapper.jar`.

- [ ] **Step 4: Verify wrapper files**

Run:

```powershell
Test-Path gradlew
Test-Path gradlew.bat
Test-Path gradle/wrapper/gradle-wrapper.properties
Test-Path gradle/wrapper/gradle-wrapper.jar
```

Expected: each command prints `True`.

---

### Task 4: Update GitHub Actions

**Files:**
- Modify: `.github/workflows/android.yml`

- [ ] **Step 1: Replace workflow with a debug build**

```yaml
name: Android CI

on:
  push:
    branches: [ "master" ]
  pull_request:
    branches: [ "master" ]

jobs:
  build:
    runs-on: ubuntu-latest

    steps:
      - uses: actions/checkout@v4

      - name: Set up JDK 17
        uses: actions/setup-java@v4
        with:
          java-version: '17'
          distribution: 'temurin'
          cache: gradle

      - name: Grant execute permission for Gradle wrapper
        run: chmod +x gradlew

      - name: Build debug APK
        run: ./gradlew assembleDebug
```

- [ ] **Step 2: Verify workflow references existing commands**

Run:

```powershell
Select-String -Path .github/workflows/android.yml -Pattern 'java-version: ''17''','./gradlew assembleDebug' -SimpleMatch
```

Expected: both patterns are found.

---

### Task 5: Add AI Work Harness

**Files:**
- Create: `AGENTS.md`
- Create: `docs/ai/project-overview.md`
- Create: `docs/ai/workflow.md`
- Create: `docs/ai/task-template.md`
- Create: `scripts/ai/check.ps1`

- [ ] **Step 1: Create `AGENTS.md`**

```markdown
# Agent Instructions

## Project

Calendario Mascota is a legacy Java Android app for managing pets and calendar events. The current modernization boundary is conservative: keep Java activities, XML layouts, SQLite behavior, resources, and package names unless a task explicitly asks for a broader rewrite.

## Build And Verification

Use this command before reporting success:

```powershell
powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1
```

The check script runs the Gradle debug build. If Android SDK packages are missing locally, report the missing environment dependency with the exact command output.

## Editing Rules

- Keep app code under `app/src/main/java`.
- Keep resources under `app/src/main/res`.
- Keep package `com.example.calendario_mascota` unless the user asks to rename it.
- Prefer small, focused changes.
- Do not introduce AndroidX, Kotlin, Compose, Room, remote AI APIs, or UI redesigns unless requested.
- Do not commit generated build outputs.
```

- [ ] **Step 2: Create `docs/ai/project-overview.md`**

```markdown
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
```

- [ ] **Step 3: Create `docs/ai/workflow.md`**

```markdown
# AI Workflow

1. Read `AGENTS.md` and this workflow.
2. Inspect the relevant Java, XML, manifest, or Gradle files before editing.
3. Make the narrowest change that satisfies the task.
4. Run:

```powershell
powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1
```

5. Report changed files, verification result, and any remaining blocker.
```

- [ ] **Step 4: Create `docs/ai/task-template.md`**

```markdown
# Task Template

## Objective

Describe the requested change in one or two sentences.

## Scope

- In scope:
- Out of scope:

## Files To Inspect First

- `app/src/main/AndroidManifest.xml`
- `app/src/main/java/com/example/calendario_mascota`
- `app/src/main/res/layout`

## Verification

Run:

```powershell
powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1
```

Report the result exactly.
```

- [ ] **Step 5: Create `scripts/ai/check.ps1`**

```powershell
$ErrorActionPreference = 'Stop'

$repoRoot = Resolve-Path (Join-Path $PSScriptRoot '..\..')
Set-Location $repoRoot

if (Test-Path '.\gradlew.bat') {
    & .\gradlew.bat assembleDebug
} elseif (Test-Path '.\gradlew') {
    & .\gradlew assembleDebug
} else {
    throw 'Gradle wrapper not found. Expected gradlew.bat or gradlew at repository root.'
}
```

- [ ] **Step 6: Verify harness paths**

Run:

```powershell
Test-Path AGENTS.md
Test-Path docs/ai/project-overview.md
Test-Path docs/ai/workflow.md
Test-Path docs/ai/task-template.md
Test-Path scripts/ai/check.ps1
```

Expected: each command prints `True`.

---

### Task 6: Build Verification And Compatibility Fixes

**Files:**
- Modify only files required by the build error, usually under `app/src/main`.

- [ ] **Step 1: Run the canonical check**

Run:

```powershell
powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1
```

Expected: either `BUILD SUCCESSFUL` or an actionable Android SDK/build compatibility error.

- [ ] **Step 2: If the build fails because Android SDK is missing**

Report the exact missing SDK or environment variable. Do not rewrite project code to hide the missing SDK.

- [ ] **Step 3: If the build fails because of manifest/resource compatibility**

Apply the smallest fix needed. Common examples:

```xml
<activity
    android:name=".MainActivity"
    android:label="@string/app_name"
    android:exported="true">
```

Use `android:exported` only if the build requires it for the selected target SDK or manifest merger.

- [ ] **Step 4: Rerun the canonical check**

Run:

```powershell
powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1
```

Expected: `BUILD SUCCESSFUL`, or a clearly documented environment blocker.

---

### Task 7: Final Repository Review

**Files:**
- Review all modified files.

- [ ] **Step 1: Check git status**

Run: `git status --short`

Expected: changed files are limited to Gradle migration, CI, docs, harness, and any required compatibility fixes.

- [ ] **Step 2: Check for obsolete generated directories**

Run:

```powershell
Get-ChildItem -Force bin,gen -ErrorAction SilentlyContinue
```

Expected: if present, these are unchanged legacy generated directories or can be removed only if they contain generated artifacts not needed by Gradle.

- [ ] **Step 3: Summarize verification**

Record whether `scripts/ai/check.ps1` passed. If it did not pass because local Android SDK is unavailable, include the exact blocker.
