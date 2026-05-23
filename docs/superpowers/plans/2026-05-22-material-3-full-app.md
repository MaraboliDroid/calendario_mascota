# Material 3 Full App Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a full navigable Material 3 redesign of Calendario Mascota based on the supplied reference screenshots.

**Architecture:** Keep Java/XML and introduce AndroidX plus Material Components. Replace the launcher experience with a single Material shell in `MainActivity` that can navigate through the complete product surface with representative local data, while preserving the legacy activities as fallback code during this milestone.

**Tech Stack:** Java, AndroidX AppCompat, Material Components for Android, Gradle, XML resources, adb verification.

---

### Task 1: Enable Material 3 Dependencies

**Files:**
- Modify: `app/build.gradle`
- Modify: `gradle.properties`

- [ ] Add AndroidX and Material dependencies:

```groovy
implementation('androidx.appcompat:appcompat:1.7.0')
implementation('androidx.constraintlayout:constraintlayout:2.2.1')
implementation('androidx.recyclerview:recyclerview:1.4.0')
implementation('androidx.drawerlayout:drawerlayout:1.2.0')
implementation('com.google.android.material:material:1.13.0')
```

- [ ] Set `minSdk = 23` and `targetSdk = 36` in `app/build.gradle`.
- [ ] Set `android.useAndroidX=true` and `android.enableJetifier=true` in `gradle.properties`.
- [ ] Run `powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1`.

### Task 2: Add Material 3 Theme Tokens

**Files:**
- Modify: `app/src/main/res/values/styles.xml`
- Add: `app/src/main/res/values/colors.xml`
- Add: `app/src/main/res/drawable/ic_pet_calendar.xml`

- [ ] Add mint, magenta, purple, and neutral colors.
- [ ] Change `AppTheme` to inherit from `Theme.Material3.DayNight.NoActionBar`.
- [ ] Add a vector calendar-pet launcher/logo icon that matches the reference style.
- [ ] Run the build check.

### Task 3: Replace Launcher With Material App Shell

**Files:**
- Modify: `app/src/main/java/com/example/calendario_mascota/MainActivity.java`
- Modify: `app/src/main/AndroidManifest.xml`

- [ ] Make `MainActivity` extend `AppCompatActivity`.
- [ ] Build UI programmatically with reusable helpers for:
  - root containers;
  - top app bars;
  - Material buttons;
  - rounded input fields;
  - list rows;
  - bottom navigation;
  - drawer navigation.
- [ ] Add app routes for every screen in the approved spec.
- [ ] Keep existing package name and launcher activity.
- [ ] Run the build check.

### Task 4: Implement Full Reference Screen Set

**Files:**
- Modify: `app/src/main/java/com/example/calendario_mascota/MainActivity.java`

- [ ] Implement splash, login, register, forgot password, new password, and tutorial screens.
- [ ] Implement pet grid, choose pet, pet form, and pet saved screens.
- [ ] Implement activities list, empty state, new/edit activity, and activity detail screens.
- [ ] Implement veterinary history list, empty state, new/edit history, and history detail screens.
- [ ] Implement expenses overview, filters, monthly detail, and bar chart screens.
- [ ] Implement account, edit account, change password, settings, about, and drawer.
- [ ] Use representative in-memory sample data from the supplied screenshots: Berlin, Fiona, Bosco, Peluqueria, Vacunas, Analisis de sangre, and February expenses.
- [ ] Run the build check.

### Task 5: Device Install And Smoke Test

**Files:**
- No source files expected.

- [ ] Install with:

```powershell
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" -s AUVC7TT8E66T9DBY install -r app\build\outputs\apk\debug\app-debug.apk
```

- [ ] Launch with:

```powershell
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" -s AUVC7TT8E66T9DBY shell am start -n com.example.calendario_mascota/.MainActivity
```

- [ ] Confirm the app opens without a crash by checking `pidof com.example.calendario_mascota`.
- [ ] Capture a screenshot to `docs/qa/material3-main.png`.

### Task 6: Final Review

**Files:**
- Review all modified files.

- [ ] Run `git status --short`.
- [ ] Run `powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1`.
- [ ] Report changed files, build result, install result, and any remaining follow-up.
