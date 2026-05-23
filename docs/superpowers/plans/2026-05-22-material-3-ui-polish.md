# Material 3 UI Polish Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Polish the migrated Android app into a coherent Material 3 experience across the main flows and verify it on the connected physical device.

**Architecture:** Keep the current single-activity programmatic shell, because this repo was just migrated from Eclipse and the immediate goal is visual modernization. Centralize reusable styling helpers in `MainActivity.java` so later extraction to XML/Compose is easier.

**Tech Stack:** Java, AndroidX AppCompat, Material Components for Android, Gradle Android plugin, adb device QA.

---

### Task 1: Foundation Polish

**Files:**
- Modify: `app/src/main/java/com/example/calendario_mascota/MainActivity.java`
- Create/modify: vector drawables under `app/src/main/res/drawable`

- [ ] Fix system bar spacing for top app bars, full-screen onboarding/login screens, and bottom navigation.
- [ ] Replace old platform toolbar/menu icons with simple vector icons tinted through the Material shell.
- [ ] Add reusable helpers for screen surfaces, cards, chips, form fields, and list rows.
- [ ] Run `powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1`.

### Task 2: Screen Refresh

**Files:**
- Modify: `app/src/main/java/com/example/calendario_mascota/MainActivity.java`

- [ ] Refresh login, register, password reset, tutorial, pet form, and saved-pet screens with better spacing and Material 3 rounded controls.
- [ ] Refresh pet grid, search, choose-pet, activities, history, expenses, account, settings, and about screens.
- [ ] Keep copy and flow aligned to the provided legacy screenshots while modernizing layout density.
- [ ] Run a build after the UI edits.

### Task 3: Device QA

**Files:**
- Write screenshots to `docs/qa/`

- [ ] Install `app/build/outputs/apk/debug/app-debug.apk` on `AUVC7TT8E66T9DBY`.
- [ ] Launch `com.example.calendario_mascota/.MainActivity`.
- [ ] Navigate through login, tutorial, pet creation, saved pet, main pets screen, activities/history/expenses.
- [ ] Capture representative screenshots and confirm the app process remains alive.
