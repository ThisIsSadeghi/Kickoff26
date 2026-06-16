# Matches Specification

## Metadata
| Field | Value |
|-------|-------|
| Version | 1.2.2 |
| Status | Active |
| Created | 2026-06-11 |
| Updated | 2026-06-16 |

## Purpose
"Matches" is the WC2026 fixtures tab: a Group Stage fixtures browser (filterable by matchday + group) and a Knockout bracket (Round of 32 → Final), sourced from the same `worldcup26.ir` API as `today`. Built design-aware from the approved Stitch blueprint `.claude/docs/matches/designs/matches_blueprint.md`.

## Goals
- Let users browse all WC2026 group-stage fixtures, filterable by matchday and group.
- Show the full knockout bracket (R32 → R16 → QF → SF → Final) with real fixture data, including locked/TBD placeholders for unresolved ties.
- Become the app's 2nd bottom-nav tab (`Matches`, active), completing the 4-tab nav (`Today`/`Matches`/`Groups`/`Teams`) started by `today`.

## Non-Goals
- Match detail screen — `onMatchClick` is a no-op callback for now (mirrors `today`'s precedent).
- Penalty-shootout score notation (e.g. "1 (4)") — the live API exposes no penalty field; `KnockoutTieDto.homeScore`/`awayScore` are plain ints-as-strings, populated only once `finished == "TRUE"`.
- `Groups`/`Teams` features — out of scope, already stubbed as placeholder tabs by `today`.
- Search — top-bar search icon removed entirely; no search UI or callback.
- Per-match favorites — favorites are a Teams-feature concept, not Matches. No favorite star on match cards, no favorites-only filter, no favorite state/storage in this feature.

## Background & Rationale
`today` established the WC2026 data source (`worldcup26.ir`: `/get/games`, `/get/teams`, `/get/stadiums`) and the 4-tab nav skeleton (`TopLevelDestination.MATCHES` currently points at the `today` placeholder route). `matches` is the first feature to fill in a real screen for that 2nd tab, using the **same live API**, which already contains full WC2026 schedule data including `matchday` (1–9), `type` (`group`/`r32`/`r16`/`qf`/`sf`/`third`/`final`), and knockout placeholder labels (`home_team_label`/`away_team_label`, e.g. "Runner-up Group A") for ties not yet resolved.

## Platform Profile & Capabilities
| Field | Value |
|-------|-------|
| Platform Profile | network |
| Capabilities | none |
| Native view | No |
| Sourcing option | n/a |
| iOS-Swift bridge | No |

## Design Decisions
| Decision | Choice | Alternatives Considered | Rationale |
|----------|--------|--------------------------|-----------|
| Matchdays / groups (filter chips) | Derived dynamically from `/get/games` (`type == "group"`): matchdays = `[1,2,3]`, groups = `A`–`L` (12) | Hardcode "Matchday 1–4" / "A–F" per the Stitch mockup | Live data has 3 group matchdays and 12 groups (48 teams). Mirrors `today`'s precedent of deriving filters from real API data, not the mockup's illustrative numbers. |
| Group/matchday filter combination | `dateSections` = group-stage games where `matchday == selectedMatchday AND group == selectedGroup`, grouped by date | Filter by matchday only (group chips cosmetic) | Matches the blueprint's two independent sticky filter rows (`StickyFilterRow` has both a matchday row and a group row) — both are real filters on the same dataset. |
| Knockout bracket size | Render the **full real bracket**: 16 R32 / 8 R16 / 4 QF / 2 SF ties + 1 Final, not the blueprint's reduced 8/4/2/1 mockup counts | Truncate to blueprint's exact counts (8/4/2/1) | `worldcup26.ir` returns the real 16/8/4/2/1 bracket. `BracketColumn`'s `Arrangement.spacedBy` + the blueprint's "compute each tie's vertical center via `onGloballyPositioned`" connector approach are count-agnostic, so rendering the real counts costs nothing extra and is more correct. Connector pairing generalizes to "every consecutive pair of ties in column N feeds slot ⌈pair/2⌉ in column N+1". |
| Unresolved knockout teams | `KnockoutTieDto.homeTeam`/`awayTeam` = `null` (renders "TBD") whenever `home_team_id`/`away_team_id == "0"` — the descriptive `home_team_label`/`away_team_label` (e.g. "Runner-up Group A") from the API is **not** surfaced | Show `*_team_label` as the TBD row's text | Blueprint's `TieRow` only defines a generic "TBD" string for `team == null`; no field for a descriptive label exists in `KnockoutTieDto`. Keeps v1 pixel-aligned with the approved design. Future enhancement, not blocking. |
| Re-filter without re-fetch | `MatchesRepositoryImpl` caches raw `games`/`teams`/`stadiums` after the first successful fetch; `getMatches(matchday, group)` recomputes `MatchesDto` from the cache on every call (matchday/group/tab changes never re-hit the network) | Re-fetch all 3 endpoints on every filter change | 104 games / 48 teams / 17 stadiums is trivial to re-filter in memory; avoids redundant network calls on every chip tap. Matches blueprint note: "both come from the same `MatchesDto`". |
| MatchStatus mapping | `finished == "TRUE"` → `FINISHED`; `time_elapsed == "live"` → `LIVE`; else → `UPCOMING`. `liveMinuteLabel = null` (API exposes no elapsed-minute field) | Hardcode LIVE/FINISHED examples per the mockup | Live match detection via `time_elapsed` status field. No minute data available from the API. |
| Date header format | "Friday, June 12" (day-of-week + month + day), computed in `MatchesRepositoryImpl` from `local_date` (`MM/dd/yyyy HH:mm`) via `kotlinx.datetime.LocalDate` | Reuse `today`'s `formatMatchDateLabel` ("Tomorrow"/"Jun 12") | Blueprint's `DateHeader` shows full weekday names; `today`'s short format doesn't fit. New formatter lives alongside `MatchesRepositoryImpl` (data-layer DTO field, same placement precedent as `today`'s formatter). |
| Timezone-aware kickoff & final times | `MatchesRepositoryImpl` injects `TimeZoneRepository` (`:core:data`, Koin auto-resolves the existing singleton — no DI wiring change); `local_date` is the **venue local time** — `venueTimeZone(game.stadiumId)` (from `STADIUM_TIMEZONES` map in `core/data/.../timezone/MatchTime.kt`) is the source timezone, converted to `timeZoneRepository.timeZone.value` via `convertApiDateTime(localDate, venueTimeZone, targetTimeZone)`; then `LocalDateTime.toKickoffTimeLabel()` and the date formatters derive `MatchDto.kickoffTimeLabel`, `MatchDateSectionDto.dateLabel`, and `KnockoutFinalDto.dateLabel`; date-section grouping/sorting also sorts on the converted `LocalDateTime` | Format directly from the raw string; treat all games as DC time | API `local_date` is venue local (LA=PDT/UTC-7, NY=EDT/UTC-4, Dallas=CDT/UTC-5, Mexico City=UTC-6); a single fixed `America/New_York` source caused 3h errors for western venues; converting per-stadium keeps kickoff, date headers, grouping/sorting, and the Final date mutually consistent across features |
| Group badge accent colors | Per blueprint: Group A → `primary` accent, Group C → `tertiary`, Group E → `secondary`, all others (B, D, F–L) → neutral `surfaceVariant` | Assign each of the 12 groups a unique accent | Blueprint only defines 3 accent variants + 1 neutral default; extending to 12 unique colors isn't specified by the design and would require new color roles. |

## Last Updated
- 2026-06-16 - Fix venue timezone bug: API `local_date` is venue local time, not Washington DC time. `MatchesRepositoryImpl` now calls `convertApiDateTime(localDate, venueTimeZone(game.stadiumId), targetTimeZone)` — `venueTimeZone` looks up the stadium's IANA timezone from `STADIUM_TIMEZONES` in `MatchTime.kt` (16 venues: Eastern/Central/Western US + Mexico). All 3 conversion call sites updated (date sections, kickoff label, Final date).
- 2026-06-15 - Fix live-match detection & remove unused minute placeholder: change `timeElapsed` check from `"playing"` to `"live"` per actual API response format. Remove minute template from `live_minute_template` → `live_label` ("Live"). Update `LiveBadge` to not accept `minuteLabel` parameter. Live matches now display simple "Live" badge without minute since API provides no elapsed-minute data.
- 2026-06-15 - Add Persian (fa) locale support: create values-fa/strings.xml sibling with Persian translations for all 22 user-facing strings (matches_title, segment_group_stage, …, error_message). Bilingual (English/Persian) i18n now complete; runtime locale selection via Settings → Language drives Res string access.
- 2026-06-15 - Correct API timezone source from `Asia/Tehran` to `America/New_York` (Washington, DC / EDT): API `local_date` values are in DC time, not Tehran. Updated `:core:common`'s `API_TIME_ZONE` constant and `convertApiDateTime` documentation; updated Design Decision to reflect the correct source timezone
- 2026-06-15 - Fix JSON parse crash on `/get/games`: `GameItem.homeScore`/`awayScore` now default `""` so `coerceInputValues` handles JSON `null` on not-yet-played knockout games; align `MatchesTopBar` to Groups baseline (remove border, flatten layout, title fontWeight Bold); make kickoff times, date-section headers, and the Final date label timezone-aware — `MatchesRepositoryImpl` now injects `TimeZoneController` and converts `local_date` (America/New_York) via `:core:common`'s `convertApiDateTime`/`toKickoffTimeLabel` to the user's selected time zone (Settings)
- 2026-06-14 - Remove search functionality (top-bar search icon/callback) and per-match favorites (favorite star on match cards, favorites-only filter, `isFavorite`/`toggleFavorite`/`favoritesOnly` throughout the data and presentation layers) — favorites belong to the Teams feature, not Matches
- 2026-06-14 - Fix SF→Final connector target: `ConnectorLeft` now computes its target y as the connector `Canvas`'s own vertical center (`size.height / 2f`) instead of an out-of-bounds `positions` lookup that always defaulted to `0f` (canvas top), which made the semi-final lines converge away from the Final card
- 2026-06-14 - Fix Knockout bracket layout: shared `bracketHeight` across all columns/connectors (driven by R32's 16x64dp+15x16dp+40dp header), per-round `Arrangement` (SpaceBetween/SpaceAround/Center) replacing uniform `spacedBy(16.dp)`, and `verticalScroll` on the bracket `LazyRow` so R32 ties 9-16 / R16-QF-SF/Final / all connectors are reachable
- 2026-06-14 - Fix spacing grid: 16dp match-card gap within a date section, 32dp gap before the next `DateHeader`, drop double `navigationBarsPadding` above the bottom nav bar
- 2026-06-11 - Generated from existing implementation (Group 3: Integration)

## Requirements

### Requirement: Group Stage fixtures browsing
The system SHALL let users browse WC2026 group-stage fixtures, filtered by matchday and group, with date-grouped match cards.

#### Scenario: Matches data loads successfully
- GIVEN the user navigates to the Matches tab
- WHEN `/get/games`, `/get/teams`, `/get/stadiums` all succeed
- THEN `MatchesUiModel.dataState` MUST become `UiState.Success(MatchesDto(...))`
- AND `MatchesTopBar`, `SegmentedControl`, and `GroupStageContent` (default tab) MUST render

#### Scenario: Matches handles network errors
- GIVEN the user is on the Matches screen
- WHEN any of the 3 API calls fails
- THEN `AppErrorState` MUST be displayed with `error_title`/`error_message` and a retry button
- AND tapping retry MUST call `MatchesViewModel.retry()` and transition `dataState` to `Success` on a subsequent successful call

#### Scenario: Matchday and group filters narrow the fixtures list
- GIVEN `dataState = Success` and the Group Stage tab is active
- WHEN the user selects a different matchday chip and/or group chip
- THEN `MatchesUiModel.selectedMatchday`/`selectedGroup` MUST update via `setState`
- AND `MatchesDto.dateSections` MUST be recomputed (via repository, from cached data) to only include matches for that matchday+group
- AND if the result is empty, `EmptyContent` MUST render

### Requirement: Knockout bracket
The system SHALL render the full real WC2026 knockout bracket (R32 → Final) with locked/TBD placeholders for unresolved ties.

#### Scenario: Knockout bracket renders real bracket data
- GIVEN `dataState = Success` and the Knockout tab is active
- WHEN `KnockoutContent` renders
- THEN it MUST show 5 columns (R32/R16/QF/SF/Final) with 16/8/4/2/1 entries respectively
- AND ties with `home_team_id`/`away_team_id == "0"` MUST render "TBD" (R32) or a dashed locked placeholder (R16/QF/SF)
- AND the Final column MUST show `dateLabel = "July 19, 2026"`, `stadiumName = "MetLife Stadium"`

#### Scenario: Tab switch without re-fetch
- GIVEN Group Stage tab showing `Success`
- WHEN the user taps the "Knockout" segment
- THEN `KnockoutContent` renders from the same `MatchesDto.knockoutRounds`/`final`, no reload

### Requirement: Bottom-nav integration
The system SHALL wire `MatchesRoute` as the 2nd bottom-nav tab with active/inactive icon states.

#### Scenario: Bottom-nav Matches tab is wired
- GIVEN the app launches with the 4-tab bottom nav (Today/Matches/Groups/Teams)
- WHEN the user taps "Matches"
- THEN `TopLevelDestination.MATCHES.route` MUST be `MatchesRoute` (not the `today` placeholder)
- AND the tab icon MUST switch between `sports_score` (inactive) and `sports_score_fill` (active)
- AND the bottom-nav container MUST have `RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)`

### Requirement: Timezone-aware match times
The system SHALL display kickoff times, date-section headers, and the Final date label in the user's selected time zone (Settings → Time Zone), converting from each venue's local time using `venueTimeZone(stadiumId)`.

#### Scenario: Kickoff times follow the selected time zone
- GIVEN the user has selected a time zone in Settings
- WHEN `MatchesRepositoryImpl.getMatches(...)` builds `MatchesDto`
- THEN every `MatchDto.kickoffTimeLabel`, `MatchDateSectionDto.dateLabel`, and `KnockoutFinalDto.dateLabel` MUST reflect the `LocalDateTime` converted from `venueTimeZone(game.stadiumId)` to the user's selected zone
- AND date-section grouping/sorting MUST use the converted `LocalDateTime`, not the raw venue string

## Architecture

### Package Structure (as built)
```
feature/matches/src/commonMain/
├── kotlin/thisissadeghi/kickoff/matches/
│   ├── data/
│   │   ├── model/
│   │   │   ├── MatchesItems.kt    (GameItem, TeamItem, StadiumItem — API models)
│   │   │   └── MatchesDtos.kt     (MatchesDto + nested DTOs, MatchesTab/MatchStatus/KnockoutSide enums)
│   │   ├── remote/
│   │   │   └── MatchesResources.kt (GamesResource, TeamsResource, StadiumsResource)
│   │   ├── datasource/
│   │   │   ├── MatchesRemoteDataSource.kt
│   │   │   └── MatchesRemoteDataSourceImpl.kt
│   │   └── repository/
│   │       ├── MatchesRepository.kt
│   │       └── MatchesRepositoryImpl.kt
│   ├── presentation/
│   │   ├── MatchesUiModel.kt
│   │   ├── MatchesViewModel.kt
│   │   ├── ui/
│   │   │   ├── MatchesScreen.kt          (MatchesScreen, MatchesScreenRoot + previews)
│   │   │   ├── motion/
│   │   │   │   └── MatchesMotion.kt      (rememberLiveBadgePulseAlpha, rememberReducedMotion-gated)
│   │   │   └── components/
│   │   │       ├── EmptyContent.kt       (lives here, NOT in MatchesScreen.kt — see deviations)
│   │   │       ├── MatchesTopBar.kt
│   │   │       ├── SegmentedControl.kt
│   │   │       ├── StickyFilterRow.kt
│   │   │       ├── MatchdayChip.kt
│   │   │       ├── GroupChip.kt
│   │   │       ├── DateHeader.kt
│   │   │       ├── GroupStageContent.kt
│   │   │       ├── MatchCard.kt
│   │   │       ├── GroupBadge.kt
│   │   │       ├── TeamColumn.kt
│   │   │       ├── StadiumRow.kt
│   │   │       ├── MatchCenter.kt
│   │   │       ├── LiveBadge.kt
│   │   │       ├── KnockoutContent.kt
│   │   │       ├── BracketColumn.kt
│   │   │       ├── TieCard.kt
│   │   │       ├── TieRow.kt
│   │   │       ├── LockedPlaceholderCard.kt
│   │   │       ├── FinalColumn.kt
│   │   │       ├── BracketConnector.kt
│   │   │       └── ConnectorLeft.kt
│   │   └── navigation/
│   │       └── MatchesNavigation.kt      (MatchesRoute, NavGraphBuilder.matches())
│   └── di/
│       └── MatchesModules.kt             (matchesModule)
└── composeResources/
    ├── values/strings.xml                (23 keys)
    └── drawable/
        ├── emoji_events.xml
        ├── event_busy.xml
        └── lock.xml
```

### Data Flow
```
worldcup26.ir → MatchesRemoteDataSource → MatchesRepository → MatchesViewModel → MatchesScreen
  /get/games        Either<List<GameItem>>      getMatches(          UiState<MatchesDto>
  /get/teams        Either<List<TeamItem>>        matchday, group):  (inside MatchesUiModel)
  /get/stadiums     Either<List<StadiumItem>>     Either<MatchesDto>
```
`MatchesRepositoryImpl` caches raw `games`/`teams`/`stadiums` after the first success; every `getMatches(...)` call recomputes `MatchesDto` (matchdays/groups lists, filtered `dateSections`, full `knockoutRounds`, `final`) from the cache — no UI mapping in the data layer (Rule 11).

`MatchesRepositoryImpl` also injects `TimeZoneRepository` (`:core:data`, Koin-auto-resolved) and reads `timeZoneRepository.timeZone.value` on every `getMatches(...)` call; `local_date` is **venue local time** — `venueTimeZone(game.stadiumId)` (from `STADIUM_TIMEZONES` map in `core/data/.../timezone/MatchTime.kt`) provides the source timezone to `convertApiDateTime(localDate, venueTimeZone, targetTimeZone)`; `LocalDateTime.toKickoffTimeLabel()`/date formatters derive `kickoffTimeLabel`, `dateSections[].dateLabel`, and `final.dateLabel` — so a Settings time-zone change is reflected on the next `getMatches(...)` call without restart.

### Key Classes
| Class | Purpose | Location |
|-------|---------|----------|
| MatchesRemoteDataSource / Impl | 3 `ApiClient.get(...)` calls (`/get/games`, `/get/teams`, `/get/stadiums`), envelope unwrap | data/datasource/ |
| MatchesRepository / Impl | Caching, matchday/group filtering, timezone-aware date-section grouping + kickoff/date formatting (via injected `TimeZoneRepository` + `venueTimeZone(stadiumId)`/`convertApiDateTime`/`toKickoffTimeLabel` from `:core:data`), knockout round/tie building | data/repository/ |
| MatchesViewModel | `loadMatches`/`retry`/`onTabSelected`/`onMatchdaySelected`/`onGroupSelected` | presentation/ |
| MatchesScreen / MatchesScreenRoot | UI composition — XScreen with topBar = MatchesTopBar, routes UiState to AppLoadingState/AppErrorState/GroupStageContent/KnockoutContent | presentation/ui/ |

### Data Models
```kotlin
// data/model/MatchesItems.kt — API models
@Serializable
data class GameItem(
    val id: String,
    @SerialName("home_team_id") val homeTeamId: String,
    @SerialName("away_team_id") val awayTeamId: String,
    @SerialName("home_score") val homeScore: String = "",
    @SerialName("away_score") val awayScore: String = "",
    val group: String,
    val matchday: String,
    val type: String,
    @SerialName("local_date") val localDate: String,
    @SerialName("time_elapsed") val timeElapsed: String,
    val finished: String,
    @SerialName("stadium_id") val stadiumId: String,
    @SerialName("home_team_label") val homeTeamLabel: String? = null,
    @SerialName("away_team_label") val awayTeamLabel: String? = null,
)

@Serializable
data class TeamItem(val id: String, @SerialName("name_en") val nameEn: String, val flag: String, @SerialName("fifa_code") val fifaCode: String)

@Serializable
data class StadiumItem(val id: String, @SerialName("name_en") val nameEn: String, @SerialName("city_en") val cityEn: String)

// data/model/MatchesDtos.kt — presentation DTOs
enum class MatchesTab { GROUP_STAGE, KNOCKOUT }
enum class MatchStatus { LIVE, FINISHED, UPCOMING }
enum class KnockoutSide { HOME, AWAY }

data class MatchesDto(
    val matchdays: ImmutableList<Int>,
    val groups: ImmutableList<String>,
    val dateSections: ImmutableList<MatchDateSectionDto>,
    val knockoutRounds: ImmutableList<KnockoutRoundDto>,
    val final: KnockoutFinalDto,
)

data class MatchDateSectionDto(val dateLabel: String, val matches: ImmutableList<MatchDto>)

data class MatchDto(
    val id: String,
    val group: String,
    val homeTeam: TeamDto,
    val awayTeam: TeamDto,
    val homeScore: Int? = null,
    val awayScore: Int? = null,
    val status: MatchStatus,
    val liveMinuteLabel: String? = null,
    val kickoffTimeLabel: String? = null,
    val stadiumName: String,
    val stadiumLocation: String,
)

data class TeamDto(val code: String, val name: String, val flagUrl: String)

data class KnockoutRoundDto(val roundLabel: String, val ties: ImmutableList<KnockoutTieDto>)

data class KnockoutTieDto(
    val homeTeam: TeamDto? = null,
    val awayTeam: TeamDto? = null,
    val homeScore: String? = null,
    val awayScore: String? = null,
    val winner: KnockoutSide? = null,
)

data class KnockoutFinalDto(val dateLabel: String, val stadiumName: String, val stadiumLocation: String)
```

`MatchDto.kickoffTimeLabel`, `MatchDateSectionDto.dateLabel`, and `KnockoutFinalDto.dateLabel` are formatted in the user's selected time zone, converted from each venue's local time via `venueTimeZone(game.stadiumId)` (see Design Decisions → "Timezone-aware kickoff & final times").

## Repository Contract
```kotlin
interface MatchesRepository {
    suspend fun getMatches(matchday: Int, group: String): Either<MatchesDto>
}
```

## DI Module
```kotlin
// di/MatchesModules.kt
val matchesModule: Module =
    module {
        singleOf(::MatchesRemoteDataSourceImpl).bind<MatchesRemoteDataSource>()
        singleOf(::MatchesRepositoryImpl).bind<MatchesRepository>()
        viewModelOf(::MatchesViewModel)
    }
```

`MatchesRepositoryImpl`'s second constructor parameter, `TimeZoneRepository`, is a `:core:data` singleton — Koin resolves it automatically; no module change needed.

## Integration Points

| Point | File | Status |
|-------|------|--------|
| Module include | settings.gradle.kts | ✅ (added in Task 1, verified in Task 13) |
| Dependency | composeApp/build.gradle.kts | ✅ |
| DI init | initKoin.kt | ✅ (`matchesModule` added to `modules(...)`) |
| Navigation | BaseAppNavHost.kt | ✅ (`matches()` added alongside `today()`) |
| Bottom-bar tab | App.kt + navigation/TopLevelDestination.kt | ✅ (`TopLevelDestination.MATCHES = MatchesRoute`, active/inactive icon swap, 20dp top corners) |

## State Management

### UiModel Structure
```kotlin
data class MatchesUiModel(
    val selectedTab: MatchesTab = MatchesTab.GROUP_STAGE,
    val selectedMatchday: Int = 1,
    val selectedGroup: String = "A",
    val dataState: UiState<MatchesDto> = UiState.Uninitialized,
)
```

### State Transitions
- `init { loadMatches() }` — fires on ViewModel creation; sets `dataState = UiState.Loading`, then `Success(MatchesDto)` or `Failed(error)`.
- `retry()` — re-invokes `loadMatches()`.
- `onTabSelected(tab)` — `setState { copy(selectedTab = tab) }`, no reload (Group Stage ↔ Knockout share the same `MatchesDto`).
- `onMatchdaySelected(matchday)` / `onGroupSelected(group)` — `setState` the selection, then `loadMatches()` (repository recomputes from cache, no network call).

## Navigation

- **Route:** `MatchesRoute` (`@Serializable object`, `presentation/navigation/MatchesNavigation.kt`)
- **Entry:** `navController.navigate(MatchesRoute)` — wired as `TopLevelDestination.MATCHES.route`, the app's 2nd bottom-nav tab
- **Callbacks:** `MatchesNavigation.kt`'s `NavGraphBuilder.matches()` takes no callback params; `MatchesScreen` wires `onMatchClick` as a no-op internally (Non-Goals)

## As-Implemented Deviations from Blueprint

- **`GroupChip`** renders the raw group letter (`"A"`, `"B"`, ...) directly via `XText`, not the `group_badge_template` ("Group %1$s") string — Rule 12 single-glyph/control-data exemption. The `group_badge_template` resource is reserved for `GroupBadge` (the larger match-card badge), not this 40dp filter chip.
- **`EmptyContent`** lives in `presentation/ui/components/EmptyContent.kt`, not inlined in `MatchesScreen.kt` — keeps `MatchesScreen.kt` to its allowlist (`MatchesScreen`, `MatchesScreenRoot`, previews) per the UI File Organization rule.
- **`LockedPlaceholderCard(height: Dp = 96.dp, opacity: Float = 1f, modifier: Modifier = Modifier)`** is parameterized for reuse across knockout rounds with varying placeholder sizes/opacities (R16/QF/SF locked slots), rather than a single fixed-size card.
- **Bracket connectors** (`BracketConnector`/`ConnectorLeft`) are explicit 48dp-wide items placed directly in the knockout `LazyRow` between columns, rather than via `Arrangement.spacedBy`. Each is now a `Column` of a `KNOCKOUT_HEADER_HEIGHT` (40dp) `Spacer` + a `Canvas` in the remaining `weight(1f)` — mirroring `BracketColumn`'s header+ties split so the Canvas's local y=0 aligns with every column's tie-content origin. Connector line endpoints are still computed per-tie via `onGloballyPositioned` (real bracket has 16/8/4/2/1 ties, generalized 2-to-1 pairing).
- **`ConnectorLeft`'s target y** (SF -> Final) is the connector `Canvas`'s own vertical center (`size.height / 2f`), not a passed-in `targetCenter` from the `positions` map (the Final column never reports a tie position, so that lookup always missed and defaulted to `0f`). `size.height / 2f` is geometrically identical to `FinalColumn`'s trophy card center (`Box(Modifier.weight(1f), contentAlignment = Alignment.Center)` over the same `bracketHeight - KNOCKOUT_HEADER_HEIGHT` content height), so the SF lines always converge exactly on the Final card.
- **Shared `bracketHeight`**: `KnockoutContent` computes one `Dp` height — `KNOCKOUT_HEADER_HEIGHT (40dp) + 64dp * r32TieCount + 16dp * (r32TieCount-1)` — from the Round of 32 column (the tallest) and passes it to every `BracketColumn`, `FinalColumn`, `BracketConnector`, `ConnectorLeft` as `.height(bracketHeight)`. This makes every column/connector the same height so cross-column tie y-centers are directly comparable.
- **Per-round tie `Arrangement`** in `BracketColumn`'s `weight(1f)` ties container, replacing the previous uniform `Arrangement.spacedBy(16.dp)` for all rounds: R32 (16 ties) -> `SpaceBetween` (matches tokens_knockout.md's `justify-between`, numerically identical to the old `spacedBy(16.dp)` for 16 ties), R16/QF (8/4 ties) -> `SpaceAround` (`justify-around`), SF (2 ties) -> `Center` (`justify-center`). `FinalColumn`'s card is similarly centered in its `weight(1f)` slot below the header.
- **`KnockoutContent`'s `LazyRow`** has `Modifier.fillMaxSize().verticalScroll(rememberScrollState())` — the bracket's intrinsic height (~1300dp for 16 R32 ties) exceeds the viewport, so without vertical scroll, R32 ties 9-16, most of R16/QF/SF/Final, and all connectors are clipped and unreachable.
- **`GroupStageContent`** drops `Modifier.navigationBarsPadding()` on the `LazyColumn` — App.kt (Case B, bottom-nav shell) already pads `BaseAppNavHost` by `innerPadding.calculateBottomPadding()`; the feature-level call double-applied the inset, leaving dead space above the nav bar.
- **`MatchCard`** takes a `modifier: Modifier = Modifier` (applied to the root `Column`) so `GroupStageContent` can apply the Spacing Grid's "Match card gap" (16dp) and "Date section gap" (32dp) tokens per-item via `itemsIndexed` — 16dp bottom padding on every card except the last in a date section, which gets 32dp before the next `DateHeader`.
