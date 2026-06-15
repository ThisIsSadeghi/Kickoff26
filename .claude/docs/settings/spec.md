# Settings Specification

## Metadata
| Field | Value |
|-------|-------|
| Version | 1.1.1 |
| Status | Active |
| Created | 2026-06-14 |
| Updated | 2026-06-15 |

## Purpose
Settings is a pushed screen reached from the gear icon in Today's top bar (`TodayTopBar`'s `onSettingsClick`). It lets the user switch the app language (English/فارسی), switch the app color scheme (System/Light/Dark), pick the time zone used for match dates & times, and see app/about info with links to the project's GitHub.

## Goals
- Make Settings reachable from Today's existing gear icon (wire the previously-dead `onSettingsClick` callback)
- Let the user pick English/فارسی, persisted via the existing `LanguageController` (already used by Today's language pill)
- Let the user pick System/Light/Dark theme, persisted and applied app-wide immediately via the new `ThemeController`
- Let the user pick a time zone from a curated world list, persisted via the new `TimeZoneController` and defaulting to Asia/Tehran; this selection drives match date/time display across the app
- Show app/about info (name, subtitle, version) plus a short description and links to the app's and KMPilot's GitHub repos

## Non-Goals
- No backend/API calls — fully local feature (no `:core:data` dependency)
- No new languages beyond English/فارسی — reuses the existing `LanguageController` (2-option scope, no SYSTEM/null option exposed in this UI)
- Legal section (Privacy Policy / Terms of Service / Licenses) — removed entirely; no destination screens exist for them
- No BuildKonfig / dynamic version sourcing — `appVersion` is a hardcoded `"1.0.0"` constant matching `libs.versions.toml`'s `android-versionName`
- Status-bar icon color adaptation for light/dark switches — left to platform defaults

## Background & Rationale
Today's top bar already shipped a gear `IconButton` (`TodayTopBar.kt`) with an `onSettingsClick` callback that `TodayScreenRoot` previously passed as `{}`. The Stitch design for Settings was approved and blueprint-ready (`blueprintConsumed: false`). This feature wires the screen up and, per user decision, builds real theme-switching infrastructure rather than a non-functional THEME segmented control — mirroring the precedent already shipped for language (`LanguageController` + `LanguagePreferenceStore` in `:core:common`, consumed by `ProvideAppLocale` at the app root).

A follow-up pass made the Time Zone row functional the same way: a new `TimeZoneController` + `TimeZonePreferenceStore` pair in `:core:common` (same expect/actual shape, defaults to `Asia/Tehran` instead of device default) backs a curated world-timezone picker (`TimeZonePickerSheet`, `XModalBottomSheet`). Because `TimeZoneController` is a shared Koin singleton, `feature/matches`, `feature/today`, and `feature/groups` also inject it to localize match kickoff times and date labels — see their specs for the consuming side. The same pass removed the legal section (no destination screens existed) and rewrote `AboutSection` with a first-person description and GitHub links.

## Platform Profile & Capabilities
| Field | Value |
|-------|-------|
| Platform Profile | platform-capability |
| Capabilities | Theme-mode persistence; time-zone-id persistence (per-platform preference stores: SharedPreferences / NSUserDefaults / `java.util.prefs`) |
| Native view | No |
| Sourcing option | 2 (expect/actual) — mirrors the existing `LanguagePreferenceStore`/`LanguageController` pair in `:core:common` |
| iOS-Swift bridge | No |

## Design Decisions

| Decision | Choice | Alternatives Considered | Rationale |
|----------|--------|--------------------------|-----------|
| Theme switching scope | Full app-wide: new `ThemeController` + per-platform `ThemePreferenceStore` actuals in `:core:common` (mirrors `LanguageController`); `XTheme(themeMode)` in `:core:designsystem` picks `XLightColors`/`XDarkColors`/system; `App.kt` collects + passes it | Persist-only (selection stored but XTheme stays dark-only) | User explicitly chose full wiring — avoids shipping a non-functional control; matches the language-toggle precedent |
| `:core:designsystem` → `:core:common` dependency | Add it (new edge) | Duplicate `AppThemeMode` enum in designsystem | `AppThemeMode` is a simple shared enum like the language tag; designsystem depending on common for shared primitives is the natural direction (no cycle — common has zero module deps) |
| Language persistence | Reuse existing `LanguageController`/`LanguagePreferenceStore` — no new code | New settings-local store | Avoids duplicating shipped infra; repository maps `AppLanguage.ENGLISH ↔ "en"`/`null`, `AppLanguage.PERSIAN ↔ "fa"` (same mapping `TodayViewModel.onLanguageToggle` already uses) |
| Time zone selection | Functional picker: tapping the Time Zone row opens `TimeZonePickerSheet` (`XModalBottomSheet`) listing `CURATED_TIME_ZONES` (~25 world zones); selection persists via the new `TimeZoneController`/`TimeZonePreferenceStore` (default `Asia/Tehran`, not device default) and updates `timeZoneId`/`timeZoneLabel` in `SettingsDto` | Read-only label derived from `TimeZone.currentSystemDefault()` (original 1.0.0 scope) | User decision: timezone must be user-selectable (not device-derived) and drive match-time display app-wide — mirrors the `ThemeController`/`LanguageController` precedent |
| Curated time zone list | Hand-picked ~25 IANA ids (`CURATED_TIME_ZONES` in `SettingsUtils.kt`) spanning major UTC offsets, labeled via `TimeZone.cityLabel()`/`offsetLabel()` (`:core:common`) | Full IANA `TimeZone.availableZoneIds` (400+ entries) | Keeps the picker scannable; covers every populated UTC offset relevant to a world-cup audience |
| Legal section | Removed entirely (`SettingsFooter.kt`, `legal_*` strings, `success_background.png` deleted) | Wire as no-ops (original 1.0.0 scope) | No destination screens exist or are planned; a no-op row is dead UI |
| About section | Rewritten: app card unchanged, plus a first-person description and two link rows (`LocalUriHandler.openUri`) to the app's and KMPilot's GitHub repos | Keep static-only | Gives the about section real content now that legal links are gone |
| `appVersion` | Hardcoded `"1.0.0"` constant in the local data source | BuildKonfig plugin / per-platform expect-actual | No build-info plumbing exists yet; constant matches the current single source of truth (`libs.versions.toml` `android-versionName = "1.0.0"`) |
| Repository return type | `SettingsRepository.getSettings(): Either<SettingsDto>` (always `Either.Success` — local reads can't fail) | Plain `SettingsDto` return | Satisfies Rules 2/4/11 and matches the blueprint's `UiState<SettingsDto>` / `AppErrorState` contract (Failed branch present, even if practically unreachable) |

## Last Updated
- 2026-06-15 - Add Persian (fa) locale support: create values-fa/strings.xml sibling with Persian translations for all 24 user-facing strings (settings_title, cd_back, …, error_message). Bilingual (English/Persian) i18n now complete.
- 2026-06-14 - Generated from completed implementation (Group 3: Integration)
- 2026-06-15 - Functional time zone picker (`TimeZoneController` + curated world list, default Asia/Tehran, drives match-time display across matches/today/groups); legal section removed; About section rewritten with first-person description + GitHub/KMPilot links

## Requirements

### Requirement: Settings screen loads local preferences
The system SHALL read the user's current language, theme mode, selected time zone, and app version on screen entry and present them across 4 sections (LANGUAGE / THEME / TIME ZONE / ABOUT).

#### Scenario: Settings loads successfully
- GIVEN the user navigates to the Settings screen
- WHEN `SettingsRepository.getSettings()` returns
- THEN the 4 sections (LANGUAGE/THEME/TIME ZONE/ABOUT) MUST be displayed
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

### Requirement: Time zone selection (TimeZoneController, new)
The system SHALL let the user pick a time zone from a curated world list, applying the change to `TimeZoneController` immediately and persisting it across restarts. The selected zone drives match date/time display across `feature/matches`, `feature/today`, and `feature/groups`.

#### Scenario: Open the time zone picker
- GIVEN the user is on the Settings screen
- WHEN the user taps the Time Zone row
- THEN `isTimeZonePickerOpen` MUST become `true`
- AND `TimeZonePickerSheet` MUST display `CURATED_TIME_ZONES`, with the current `timeZoneId` pre-selected

#### Scenario: Select a time zone
- GIVEN the time zone picker is open
- WHEN the user taps a zone row
- THEN `TimeZoneController.setTimeZone(...)` MUST be called and persisted
- AND `SettingsDto.timeZoneId`/`timeZoneLabel` MUST update to reflect the new zone
- AND the sheet MUST dismiss (`isTimeZonePickerOpen` → `false`)

### Requirement: About section (app info + links)
The system SHALL display static app/about info (app name, subtitle, version) plus a short first-person description and tappable links to the app's and KMPilot's GitHub repositories.

#### Scenario: Open a GitHub link
- GIVEN the user is on the Settings screen
- WHEN the user taps "View on GitHub" or "Powered by KMPilot"
- THEN `LocalUriHandler.openUri(...)` MUST open the corresponding GitHub repo URL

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
│   │   └── SettingsDto.kt        # AppLanguage enum, SettingsDto (incl. timeZoneId)
│   ├── datasource/
│   │   ├── SettingsLocalDataSource.kt
│   │   └── SettingsLocalDataSourceImpl.kt
│   └── repository/
│       ├── SettingsRepository.kt
│       └── SettingsRepositoryImpl.kt
├── presentation/
│   ├── SettingsViewModel.kt
│   ├── SettingsUiModel.kt          # dataState + isTimeZonePickerOpen
│   ├── SettingsScreen.kt           # SettingsScreen, SettingsScreenRoot + 3 @Preview
│   ├── ui/
│   │   ├── SettingsUtils.kt        # CURATED_TIME_ZONES (~25 IANA ids)
│   │   └── components/
│   │       ├── SettingsTopBar.kt
│   │       ├── SectionHeader.kt
│   │       ├── LanguageSection.kt
│   │       ├── ThemeSection.kt
│   │       ├── TimeZoneSection.kt
│   │       ├── TimeZonePickerSheet.kt
│   │       ├── AboutSection.kt
│   │       └── SettingsContent.kt
│   └── navigation/
│       └── SettingsNavigation.kt  # SettingsRoute, NavGraphBuilder.settings(onBackClick)
└── di/
    └── SettingsModules.kt         # settingsModule
```

### Data Flow
```
LanguageController (core:common, existing) ──┐
ThemeController (core:common, existing)      ├─→ SettingsLocalDataSource → SettingsRepository → ViewModel → UiModel
TimeZoneController (core:common, NEW)        ─┤        Either<SettingsDto>     UiState<SettingsDto>
"1.0.0" constant ─────────────────────────────┘
```

- `SettingsLocalDataSourceImpl.getSettings()` reads `LanguageController.language` (mapping `"fa"` → `AppLanguage.PERSIAN`, everything else → `AppLanguage.ENGLISH`), `ThemeController.themeMode.value`, and `TimeZoneController.timeZone.value` (`timeZoneId` = `TimeZone.id`, `timeZoneLabel` = `TimeZone.toDisplayLabel()` → `"GMT±H[:mm] (City)"`), and returns the hardcoded `"1.0.0"` app version — all synchronously, no suspend needed.
- `SettingsRepositoryImpl.getSettings()` wraps the result in `Either.Success(...)` unconditionally (local reads can't fail).
- `setLanguage(AppLanguage)` / `setThemeMode(AppThemeMode)` / `setTimeZone(id: String)` delegate straight through `SettingsLocalDataSource` to `LanguageController.setLanguage(tag)` / `ThemeController.setThemeMode(mode)` / `TimeZoneController.setTimeZone(TimeZone.of(id))` — no return value. `SettingsViewModel.onLanguageSelected`/`onThemeSelected`/`onTimeZoneSelected` call the repository, then optimistically rebuild `UiState.Success(data.copy(...))` on `SettingsUiModel.dataState` (timezone selection also closes the picker sheet).
- `TimeZoneController` is also injected directly into `MatchesRepositoryImpl`/`TodayRepositoryImpl`/`GroupsRepositoryImpl` (Koin auto-resolves the shared singleton) — those repositories read `timeZoneController.timeZone.value` to convert API kickoff times via `:core:common`'s `convertApiDateTime`/`toKickoffTimeLabel` (see their specs).

### Key Classes
| Class | Purpose | Location |
|-------|---------|----------|
| SettingsLocalDataSource / Impl | Reads/writes `LanguageController`/`ThemeController`/`TimeZoneController`, formats time zone label, returns version constant | data/datasource/ |
| SettingsRepository / Impl | Coordinates the data source, returns `Either<SettingsDto>` (Rule 11) | data/repository/ |
| SettingsViewModel | `loadSettings`/`retry`, `onLanguageSelected`, `onThemeSelected`, `onTimeZoneClick`/`onTimeZoneSelected`/`onTimeZonePickerDismiss` | presentation/ |
| SettingsScreen / SettingsScreenRoot | UI composition (`XScreen` + `SettingsTopBar`, state routing, conditionally renders `TimeZonePickerSheet`) | presentation/ |
| TimeZonePickerSheet | `XModalBottomSheet` listing `CURATED_TIME_ZONES` with city/offset labels and a selected radio | presentation/ui/components/ |

### Data Models
```kotlin
// feature/settings/.../data/model/SettingsDto.kt
enum class AppLanguage { ENGLISH, PERSIAN }

data class SettingsDto(
    val language: AppLanguage,
    val themeMode: AppThemeMode,    // thisissadeghi.kickoff.common.theme.AppThemeMode
    val timeZoneId: String,          // e.g. "America/New_York" — IANA id, persisted via TimeZoneController
    val timeZoneLabel: String,       // e.g. "GMT-5 (New York)" — derived via TimeZone.toDisplayLabel()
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

### `:core:common` Time Zone Infrastructure (cross-module prerequisite, new this pass)
| File | Description |
|------|-------------|
| `timezone/TimeZonePreferenceStore.kt` | interface, mirrors `ThemePreferenceStore`/`LanguagePreferenceStore` |
| `androidMain/.../timezone/AndroidTimeZonePreferenceStore.kt` | SharedPreferences-backed |
| `iosMain/.../timezone/IosTimeZonePreferenceStore.kt` | `NSUserDefaults`-backed |
| `desktopMain/.../timezone/DesktopTimeZonePreferenceStore.kt` | `java.util.prefs`-backed |
| `timezone/TimeZoneController.kt` | `StateFlow<TimeZone>` + `setTimeZone()`; defaults to `Asia/Tehran` (not device default) when no preference is stored |
| `timezone/TimeZoneFormat.kt` | `TimeZone.offsetLabel()` (`"GMT±H[:mm]"`), `TimeZone.cityLabel()` (last `/`-segment), `TimeZone.toDisplayLabel()` (combines both) |
| `timezone/MatchTime.kt` | `API_TIME_ZONE` (`Asia/Tehran` — the `worldcup26.ir` API's `local_date` zone), `convertApiDateTime(localDate, targetTimeZone)`, `LocalDateTime.toKickoffTimeLabel()` — shared by `feature/matches`/`feature/today`/`feature/groups` |
| `di/CommonModules.kt` (+ per-platform) | binds `TimeZonePreferenceStore` per platform + `TimeZoneController` in `commonModule` |

`TimeZoneController` and the `MatchTime.kt` helpers are Koin singletons / top-level functions in `:core:common`, auto-resolved by any feature's `singleOf` constructor injection — no per-feature module wiring needed (same pattern as `FavoriteTeamsRepository`).

## State Management

### UiModel Structure
```kotlin
data class SettingsUiModel(
    val dataState: UiState<SettingsDto> = UiState.Uninitialized,
    val isTimeZonePickerOpen: Boolean = false,
)
```

### State Transitions
- `Uninitialized`/`Loading` → `AppLoadingState()`
- `Failed` → `AppErrorState(error_title, error_message, onRetry = ::retry)` (practically unreachable — local reads always succeed, but present per Rules 2/4/11)
- `Success` → `SettingsContent(data, onLanguageSelected, onThemeSelected, onTimeZoneClick)`
- `onLanguageSelected(language)` → `repository.setLanguage(language)`, then `setState { copy(dataState = UiState.Success(state.value.copy(language = language))) }` (optimistic, no refetch)
- `onThemeSelected(mode)` → `repository.setThemeMode(mode)`, then `setState { copy(dataState = UiState.Success(state.value.copy(themeMode = mode))) }` (optimistic, no refetch)
- `onTimeZoneClick` → `setState { copy(isTimeZonePickerOpen = true) }`
- `onTimeZonePickerDismiss` → `setState { copy(isTimeZonePickerOpen = false) }`
- `onTimeZoneSelected(id)` → `repository.setTimeZone(id)`, then `setState { copy(dataState = UiState.Success(state.value.copy(timeZoneId = id, timeZoneLabel = TimeZone.of(id).toDisplayLabel())), isTimeZonePickerOpen = false) }` (optimistic, no refetch)
- `SettingsScreenRoot` renders `TimeZonePickerSheet` (passing `dataState.value.timeZoneId` as the pre-selection) whenever `isTimeZonePickerOpen && dataState is UiState.Success`

## Strings (composeResources/values/strings.xml — 23 keys)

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
| `time_zone_picker_title` | Select Time Zone |
| `about_app_name` | Kickoff 26 |
| `about_subtitle` | World Cup 2026 |
| `about_version_label` | Version |
| `about_description` | Kickoff26 is a World Cup 2026 companion app for Android & iOS, built and maintained by ThisIsSadeghi. |
| `about_github_label` | View on GitHub |
| `about_kmpilot_label` | Powered by KMPilot |
| `cd_open_link` | Open link |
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
- **Internal:** none (single screen); Time Zone row opens `TimeZonePickerSheet` as an in-screen modal (no navigation); About links open externally via `LocalUriHandler`

## Design Source
- Blueprint: `.claude/docs/settings/designs/settings_blueprint.md`
- Icons: `arrow_back`, `sports_soccer_fill` (`feature/settings/.../composeResources/drawable/`); `success_background` removed (legal section deleted)
- `stitch-project.json.features.settings.blueprintConsumed`: `false` → `true` (Group 3 pass, 2026-06-14)
