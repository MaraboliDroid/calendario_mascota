# Material 3 Full App Redesign

## Goal

Update Calendario Mascota from the current legacy Android UI to a complete Material 3 experience based on the supplied initial design screenshots. The redesign covers the existing app screens and the new product areas shown in the reference: onboarding/tutorial, pet management, activities, veterinary history, expenses, account, settings, drawer navigation, and about.

## Design Direction

Keep the identity of the supplied design while modernizing the implementation:

- mint green primary surfaces and top app bars;
- magenta action accents for primary destructive or standout actions;
- dark purple navigation surfaces;
- soft light-gray screen backgrounds;
- rounded form fields and large touch targets;
- simple icon-forward navigation;
- pet-first content with photo tiles and compact timeline/list rows.

Material 3 should be implemented with Android Views using Material Components for Android, not Jetpack Compose. The app remains Java/XML for this phase.

## Tooling And Dependencies

Migrate from platform-only widgets to AndroidX plus Material Components:

- enable AndroidX and Jetifier;
- add `androidx.appcompat`, `androidx.constraintlayout`, `androidx.recyclerview`, and `com.google.android.material:material`;
- use a stable Material Components release unless a specific beta is required;
- raise `minSdk` to at least `21`, because modern Material Components no longer supports the current `minSdk 15` baseline;
- raise `targetSdk` to a modern Android version so physical devices do not require low-target install bypasses.

## Navigation Model

Use one main authenticated shell for the feature areas:

- top app bar with title, back/menu/add/search actions as needed;
- navigation drawer for `Mis mascotas`, `Mi cuenta`, `Configuracion`, and `Acerca de`;
- bottom navigation for `Actividades`, `Historia veterinaria`, and `Gastos` once a pet is selected.

Authentication and onboarding stay outside the main shell.

## Screens

### Authentication And Onboarding

Implement:

- splash screen with calendar pet logo;
- login screen;
- registration screen;
- forgot password email screen;
- new password screen;
- tutorial carousel based on the supplied tutorial images and copy.

### Pets

Implement:

- `Mis mascotas` grid with pet photo tiles and add-pet tile;
- pet search screen;
- choose-pet grid;
- add/edit pet form;
- pet saved confirmation screen.

### Activities

Implement:

- activities list with selected pet row, bottom navigation, and add action;
- empty state;
- new activity form;
- edit activity form;
- activity detail screen.

### Veterinary History

Implement:

- history list with year grouping;
- empty state;
- new history form;
- edit history form;
- history detail screen.

### Expenses

Implement:

- expense history entry screen with filter menu;
- yearly/monthly bar chart views;
- monthly expense detail lists for pesos and euros style formatting;
- empty state;
- species/pet filter list.

### Account, Settings, About

Implement:

- account detail screen;
- edit account screen;
- change password screen;
- settings screen for weight unit and currency;
- about screen with app name/version/credits.

## Data Model

Keep SQLite for this phase, but expand the schema to support the new screens:

- users;
- pets;
- activities;
- veterinary history entries;
- expenses;
- user settings.

Use repository/helper methods around the existing SQLite helper instead of scattering SQL across activities.

## Implementation Boundaries

This is a UI and product-surface modernization, not a backend rewrite:

- no remote server;
- no cloud sync;
- no AI runtime integration;
- no Kotlin or Compose rewrite;
- no paid API keys;
- no account deletion beyond local SQLite data unless explicitly requested later.

## Testing And Verification

Every phase must:

- build with `powershell -ExecutionPolicy Bypass -File scripts/ai/check.ps1`;
- install on the connected device with `adb install -r`;
- launch the main flow;
- capture at least one screenshot or UI dump for the changed area.

The first implementation milestone should produce a usable Material 3 shell with login, pets, activities/history/gastos navigation, and at least one working sample list in each bottom-navigation section.

