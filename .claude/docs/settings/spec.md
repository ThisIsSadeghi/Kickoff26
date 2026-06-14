# Settings Specification

## Metadata
| Field | Value |
|-------|-------|
| Version | 1.0.0 |
| Status | Active |
| Created | 2026-06-14 |
| Updated | 2026-06-14 |

## Purpose
Settings is a pushed screen reached from the gear icon in Today's top bar (`TodayTopBar`'s `onSettingsClick`). It lets the user switch the app language (English/فارسی), switch the app color scheme (System/Light/Dark), view the device's current time zone, and see app/about info plus legal links.

## Goals
- Make Settings reachable from Today's existing gear icon (wire the previously-dead `onSettingsClick` callback)
- Let the user pick English/فارسی, persisted via the existing `LanguageController` (already used by Today's language pill)
- Let the user pick System/Light/Dark theme, persisted and applied app-wide immediately via the new `ThemeController`
- Show the device's current time zone and app version/about info, per the approved Stitch blueprint

## Non-Goals
- No backend/API calls — fully local feature (no `:core:data` dependency)
- No new languages beyond English/فارسی — reuses the existing `LanguageController` (2-option scope, no SYSTEM/null option exposed in this UI)
- Time Zone row tap → picker screen: out of scope (blueprint marks destination as TBD) — wired as no-op
- Privacy Policy / Terms of Service / Licenses → destination screens: out of scope (blueprint marks as TBD) — wired as no-op
- No BuildKonfig / dynamic version sourcing — `appVersion` is a hardcoded `"1.0.0"` constant matching `libs.versions.toml`'s `android-versionName`
- Status-bar icon color adaptation for light/dark switches — left to platform defaults

## Background & Rationale
Today's top bar already shipped a gear `IconButton` (`TodayTopBar.kt`) with an `onSettingsClick` callback that `TodayScreenRoot` previously passed as `{}`. The Stitch design for Settings was approved and blueprint-ready (`blueprintConsumed: false`). This feature wires the screen up and, per user decision, builds real theme-switching infrastructure rather than a non-functional THEME segmented control — mirroring the precedent already shipped for language (`LanguageController` + `LanguagePreferenceStore` in `:core:common`, consumed by `ProvideAppLocale` at the app root).

## Platform Profile & Capabilities
| Field | Value |
|-------|-------|
| Platform Profile | platform-capability |
| Capabilities | Theme-mode persistence (per-platform preference store: SharedPreferences / NSUserDefaults / `java.util.prefs`) |
| Native view | No |
| Sourcing option | 2 (expect/actual) — mirrors the existing `LanguagePreferenceStore`/`LanguageController` pair in `:core:common` |
| iOS-Swift bridge | No |

## Design Decisions

| Decision | Choice | Alternatives Considered | Rationale |
|----------|--------|--------------------------|-----------|
| Theme switching scope | Full app-wide: new `ThemeController` + per-platform `ThemePreferenceStore` actuals in `:core:common` (mirrors `LanguageController`); `XTheme(themeMode)` in `:core:designsystem` picks `XLightColors`/`XDarkColors`/system; `App.kt` collects + passes it | Persist-only (selection stored but XTheme stays dark-only) | User explicitly chose full wiring — avoids shipping a non-functional control; matches the language-toggle precedent |
| `:core:designsystem` → `:core:common` dependency | Add it (new edge) | Duplicate `AppThemeMode` enum in designsystem | `AppThemeMode` is a simple shared enum like the language tag; designsystem depending on common for shared primitives is the natural direction (no cycle — common has zero module deps) |
| Language persistence | Reuse existing `LanguageController`/`LanguagePreferenceStore` — no new code | New settings-local store | Avoids duplicating shipped infra; repository maps `AppLanguage.ENGLISH ↔ "en"`/`null`, `AppLanguage.PERSIAN ↔ "fa"` (same mapping `TodayViewModel.onLanguageToggle` already uses) |
| Time zone display | Read-only, derived from `kotlinx-datetime` `TimeZone.currentSystemDefault()` → `"GMT±H (City)"` | New per-platform API | `kotlinx-datetime` is already a feature dependency and is multiplatform-safe (no expect/actual needed) |
| Time Zone row tap / legal links | No-op callbacks | Placeholder destination screens | Blueprint explicitly defers these destinations |
| `appVersion` | Hardcoded `"1.0.0"` constant in the local data source | BuildKonfig plugin / per-platform expect-actual | No build-info plumbing exists yet; constant matches the current single source of truth (`libs.versions.toml` `android-versionName = "1.0.0"`) |
| Repository return type | `SettingsRepository.getSettings(): Either<SettingsDto>` (always `Either.Success` — local reads can't fail) | Plain `SettingsDto` return | Satisfies Rules 2/4/11 and matches the blueprint's `UiState<SettingsDto>` / `AppErrorState` contract (Failed branch present, even if practically unreachable) |

## Last Updated
- 2026-06-14 - Generated from completed implementation (Group 3: Integration)

## Requirements

### Requirement: Settings screen loads local preferences
The system SHALL read the user's current language, theme mode, device time zone, and app version on screen entry and present them across 4 sections (LANGUAGE / THEME / TIME ZONE / ABOUT) plus a footer.

#### Scenario: Settings loads successfully
- GIVEN the user navigates to the Settings screen
- WHEN `SettingsRepository.getSettings()` returns
- THEN the 4 sections (LANGUAGE/THEME/TIME ZONE/ABOUT) and footer MUST be displayed
- AND `dataState` MUST transition `Loading` → `Success`

### Requirement: Language selection (LanguageController)
The system SHALL let the user switch between English and فارسی, applying the change app-wide immediately via the existing `LanguageController` and persisting it across restarts.

#### Scenario: Switch language
- GIVEN the Settings screen is showing English selected
- WHEN the user taps the "فارسی" row
- THEN the radio selection MUST update
- AND the app-wide locale MUST switch to Persian (RTL)
- AND the choice MUST persist across app restart

### Requirement: Theme selection (ThemeController, new)
The system SHALL let the user switch between System/Light/Dark color schemes, applying the change app-wide immediately via the new `ThemeController` and persisting it across restarts.

#### Scenario: Theme selection applies app-wide
- GIVEN the user is on the Settings screen with THEME = System
- WHEN the user taps "Dark"
- THEN `ThemeController.setThemeMode(AppThemeMode.DARK)` MUST be called
- AND `App.kt`'s `XTheme` MUST re-render with `XDarkColors` without restarting the app
- AND the choice MUST persist across app restarts

#### Scenario: Theme = System
- GIVEN the user has not chosen Light/Dark
- WHEN the app launches
- THEN `XTheme` MUST resolve the color scheme via `isSystemInDarkTheme()`

### Requirement: Time zone & about (read-only)
The system SHALL display the device's current time zone (derived, not persisted) and static app/about info (app name, subtitle, version, legal links).

#### Scenario: Time Zone tap is a no-op
- GIVEN the user is on the Settings screen
- WHEN the user taps the Time Zone row
- THEN no navigation MUST occur (out of scope per blueprint)

#### Scenario: Legal link tap is a no-op
- GIVEN the user is on the Settings screen
- WHEN the user taps Privacy Policy / Terms of Service / Licenses
- THEN no navigation MUST occur (out of scope per blueprint)

### Requirement: Navigation from Today's gear icon
The system SHALL navigate to `SettingsRoute` when the user taps Today's gear icon, and pop back to Today on back-arrow tap.

#### Scenario: Gear icon navigates to Settings
- GIVEN the user is on the Today screen
- WHEN the user taps the gear icon in `TodayTopBar`
- THEN the app MUST navigate to `SettingsRoute`

#### Scenario: Back from Settings returns to Today
- GIVEN the user is on the Settings screen (pushed from Today)
- WHEN the user taps the back arrow
- THEN the app MUST pop back to the Today screen

## Architecture

### Package Structure
```
feature/settings/src/commonMain/kotlin/thisissadeghi/kickoff/settings/
├── data/
│   ├── model/
│   │   └── SettingsDto.kt        # AppLanguage enum, SettingsDto
│   ├── datasource/
│   │   ├── SettingsLocalDataSource.kt
│   │   └── SettingsLocalDataSourceImpl.kt
│   └── repository/
│       ├── SettingsRepository.kt
│       └── SettingsRepositoryImpl.kt
├── presentation/
│   ├── SettingsViewModel.kt
│   ├── SettingsUiModel.kt
│   ├── SettingsScreen.kt          # SettingsScreen, SettingsScreenRoot + 3 @Preview
│   ├── ui/
│   │   └── components/
│   │       ├── SettingsTopBar.kt
│   │       ├── SectionHeader.kt
│   │       ├── LanguageSection.kt
│   │       ├── ThemeSection.kt
│   │       ├── TimeZoneSection.kt
│   │       ├── AboutSection.kt
│   │       ├── SettingsFooter.kt
│   │       └── SettingsContent.kt
│   └── navigation/
│       └── SettingsNavigation.kt  # SettingsRoute, NavGraphBuilder.settings(onBackClick)
└── di/
    └── SettingsModules.kt         # settingsModule
```

### Data Flow
```
LanguageController (core:common, existing) ──┐
ThemeController (core:common, NEW)           ├─→ SettingsLocalDataSource → SettingsRepository → ViewModel → UiModel
TimeZone.currentSystemDefault() (kotlinx-dt) ─┤        Either<SettingsDto>     UiState<SettingsDto>
"1.0.0" constant ─────────────────────────────┘
```

- `SettingsLocalDataSourceImpl.getSettings()` reads `LanguageController.language` (mapping `"fa"` → `AppLanguage.PERSIAN`, everything else → `AppLanguage.ENGLISH`) and `ThemeController.themeMode.value`, derives the time-zone label from `TimeZone.currentSystemDefault()`, and returns the hardcoded `"1.0.0"` app version — all synchronously, no suspend needed.
- `SettingsRepositoryImpl.getSettings()` wraps the result in `Either.Success(...)` unconditionally (local reads can't fail).
- `setLanguage(AppLanguage)` / `setThemeMode(AppThemeMode)` delegate straight through `SettingsLocalDataSource` to `LanguageController.setLanguage(tag)` / `ThemeController.setThemeMode(mode)` — no return value. `SettingsViewModel.onLanguageSelected`/`onThemeSelected` call the repository, then optimistically rebuild `UiState.Success(data.copy(...))` on `SettingsUiModel.dataState`.

### Key Classes
| Class | Purpose | Location |
|-------|---------|----------|
| SettingsLocalDataSource / Impl | Reads `LanguageController`/`ThemeController`, formats time zone, returns version constant | data/datasource/ |
| SettingsRepository / Impl | Coordinates the data source, returns `Either<SettingsDto>` (Rule 11) | data/repository/ |
| SettingsViewModel | `loadSettings`/`retry`, `onLanguageSelected`, `onThemeSelected`, `onTimeZoneClick`/legal-link no-ops | presentation/ |
| SettingsScreen / SettingsScreenRoot | UI composition (`XScreen` + `SettingsTopBar`, state routing) | presentation/ |

### Data Models
```kotlin
// feature/settings/.../data/model/SettingsDto.kt
enum class AppLanguage { ENGLISH, PERSIAN }

data class SettingsDto(
    val language: AppLanguage,
    val themeMode: AppThemeMode,    // thisissadeghi.kickoff.common.theme.AppThemeMode
    val timeZoneLabel: String,       // e.g. "GMT-5 (New York)" — derived, not a string resource
    val appVersion: String,          // e.g. "1.0.0" — local constant
)
```

```kotlin
// core/common/.../theme/AppThemeMode.kt — shared with :core:designsystem (NEW for this feature)
enum class AppThemeMode { SYSTEM, LIGHT, DARK }
```

`AppThemeMode` lives in `:core:common` (not `feature/settings`) because `:core:designsystem`'s `XTheme` references it too, and designsystem cannot depend on a feature module.

### `:core:common` Theme Infrastructure (cross-module prerequisite, new for this feature)
| File | Description |
|------|-------------|
| `theme/AppThemeMode.kt` | `enum class AppThemeMode { SYSTEM, LIGHT, DARK }` |
| `theme/ThemePreferenceStore.kt` | interface, mirrors `LanguagePreferenceStore` |
| `androidMain/.../theme/AndroidThemePreferenceStore.kt` | SharedPreferences-backed |
| `iosMain/.../theme/IosThemePreferenceStore.kt` | `NSUserDefaults`-backed |
| `desktopMain/.../theme/DesktopThemePreferenceStore.kt` | `java.util.prefs`-backed |
| `theme/ThemeController.kt` | `StateFlow<AppThemeMode>` + `setThemeMode()`, mirrors `LanguageController` |
| `di/CommonModules.kt` (+ per-platform) | binds `ThemePreferenceStore` per platform + `ThemeController` in `commonModule` |

`:core:designsystem` gained `implementation(project(":core:common"))`; `XTheme(themeMode: AppThemeMode = AppThemeMode.SYSTEM, content)` picks `XLightColors`/`XDarkColors`, `SYSTEM` → `isSystemInDarkTheme()`. `composeApp/App.kt` injects `ThemeController` via `koinInject<ThemeController>()`, collects `themeMode` with `collectAsStateWithLifecycle()`, and passes it to `XTheme(themeMode = themeMode)`.

## State Management

### UiModel Structure
```kotlin
data class SettingsUiModel(
    val dataState: UiState<SettingsDto> = UiState.Uninitialized,
)
```

### State Transitions
- `Uninitialized`/`Loading` → `AppLoadingState()`
- `Failed` → `AppErrorState(error_title, error_message, onRetry = ::retry)` (practically unreachable — local reads always succeed, but present per Rules 2/4/11)
- `Success` → `SettingsContent(data, onLanguageSelected, onThemeSelected, onTimeZoneClick, onPrivacyPolicyClick, onTermsOfServiceClick, onLicensesClick)`
- `onLanguageSelected(language)` → `repository.setLanguage(language)`, then `setState { copy(dataState = UiState.Success(state.value.copy(language = language))) }` (optimistic, no refetch)
- `onThemeSelected(mode)` → `repository.setThemeMode(mode)`, then `setState { copy(dataState = UiState.Success(state.value.copy(themeMode = mode))) }` (optimistic, no refetch)
- `onTimeZoneClick` / `onPrivacyPolicyClick` / `onTermsOfServiceClick` / `onLicensesClick` → no-ops (out of scope per blueprint)

## Strings (composeResources/values/strings.xml — 20 keys)

| Key | Default (English) |
|-----|--------------------|
| `settings_title` | SETTINGS |
| `cd_back` | Back |
| `section_language` | LANGUAGE |
| `section_theme` | THEME |
| `section_time_zone` | TIME ZONE |
| `section_about` | ABOUT |
| `language_english` | English |
| `language_persian` | فارسی |
| `theme_system` | System |
| `theme_light` | Light |
| `theme_dark` | Dark |
| `time_zone_title` | Time Zone |
| `time_zone_helper` | Affects match dates & times |
| `about_app_name` | Kickoff 26 |
| `about_subtitle` | World Cup 2026 |
| `about_version_label` | Version |
| `legal_privacy_policy` | Privacy Policy |
| `legal_terms_of_service` | Terms of Service |
| `legal_licenses` | Licenses |
| `error_title` | Couldn't load settings |
| `error_message` | Check your connection and try again |

## Integration Points

| Point | File | Status |
|-------|------|--------|
| Module include | settings.gradle.kts | ✅ `include(":feature:settings")` |
| Dependency | composeApp/build.gradle.kts | ✅ `implementation(project(":feature:settings"))` |
| DI init | initKoin.kt | ✅ `settingsModule` added to `modules(...)` |
| Navigation | BaseAppNavHost.kt | ✅ `settings(onBackClick = { navController.popBackStack() })` added; `today(onSettingsClick = { navController.navigate(SettingsRoute) })` |
| Bottom-bar tab (optional) | App.kt + TopLevelDestination.kt | N/A — pushed screen, not a top-level tab |

### Today Gear-Icon Wiring (no new module dependency)
- `feature/today/.../presentation/navigation/TodayNavigation.kt`: `NavGraphBuilder.today(onSettingsClick: () -> Unit)` threads the callback into `TodayScreen`.
- `feature/today/.../presentation/TodayScreen.kt`: `TodayScreen(viewModel, onSettingsClick)` forwards to `TodayScreenRoot(uiModel, onLanguageToggle, onRetry, onSettingsClick)`, which passes `onSettingsClick` to `TodayTopBar` (previously `{}`). All 3 `@Preview`s updated to pass `onSettingsClick = {}`.
- `feature/today` gains **no new module dependency** — the wiring is navigation-only. Only `composeApp`'s nav graph (`BaseAppNavHost.kt`) depends on both `feature/today` and `feature/settings`, and it ties the two routes together: `today(onSettingsClick = { navController.navigate(SettingsRoute) })` and `settings(onBackClick = { navController.popBackStack() })`.

## Navigation

- **Route:** `thisissadeghi.kickoff.settings.presentation.navigation.SettingsRoute` (`@Serializable object`)
- **Entry:** `navController.navigate(SettingsRoute)` — from Today's gear icon (`TodayTopBar.onSettingsClick`)
- **Exit:** `onBackClick` → `navController.popBackStack()` — back arrow in `SettingsTopBar`
- **Internal:** none (single screen); Time Zone row and legal links are no-ops

## Design Source
- Blueprint: `.claude/docs/settings/designs/settings_blueprint.md`
- Icons: `arrow_back`, `sports_soccer_fill`, `success_background` (`feature/settings/.../composeResources/drawable/`)
- `stitch-project.json.features.settings.blueprintConsumed`: `false` → `true` (this pass)
