# Groups Specification

## Metadata
| Field | Value |
|-------|-------|
| Version | 1.1.3 |
| Status | Active |
| Created | 2026-06-14 |
| Updated | 2026-06-16 |

## Purpose
"Groups" is the World Cup group-stage standings + fixtures tab. The user picks a group (A-H) via a horizontal pill row; the screen shows that group's 4-team standings table (P/W/D/L/GF/GA/GD/Pts) plus a list of that group's fixtures (LIVE first, then FINISHED, then UPCOMING). It is the 3rd of the app's 4 bottom-nav tabs (`today`, `matches` done; `groups` next, `teams` last), sourced from the same `worldcup26.ir` API as `matches`/`today`.

## Goals
- Show an accurate, sortable standings table (P/W/D/L/GF/GA/GD/Pts) per group, computed from finished group-stage games.
- Show all of a group's fixtures with correct LIVE / FINISHED / UPCOMING presentation.
- Switching the selected group (A-H) updates both standings and fixtures without leaving the screen.

## Non-Goals
- Knockout stage, matchday filters - out of scope (that's `matches`).
- Match-detail screen - `FixtureCard`'s `onFixtureClick` is wired as a callback per Rule 10; integration wires it to a no-op `{}` for now (no `matchdetail`/`groupdetail` feature exists yet - same precedent as `matches`' `onMatchClick = {}`).
- Search - top-bar search icon removed (was decorative chrome only, no search screen/logic ever existed).
- Stadium info in fixture cards (standings-only flag images; fixtures show team codes as text).

## Background & Rationale
Stitch design approved 2026-06-14 (`.claude/docs/groups/designs/groups_blueprint.md`). `TopLevelDestination.GROUPS` already existed in the app shell pointing at a placeholder route (`TodayRoute`) - this feature supplies the real `GroupsRoute` and rebinds it as Integration Point 5.

## Platform Profile & Capabilities
| Field | Value |
|-------|-------|
| Platform Profile | network |
| Capabilities | none |
| Native view | No |
| Sourcing option | n/a |
| iOS-Swift bridge needed | No |

## Design Decisions

| Decision | Choice | Alternatives Considered | Rationale |
|----------|--------|------------------------|-----------|
| Data source | Inject the **shared** `TournamentRemoteDataSource` from `:core:data` `data.app` (`/get/games`, `/get/teams` + canonical `GameItem`/`TeamItem`); repo maps wire DTOs → `TeamDto` | Feature-local Resource/DTO copies (the previous approach — duplicated across `matches`/`today`/`teams`) | Cross-feature shared remote belongs in the `data.app` tier, not per-feature copies (generic-vs-`app` tier; `:core:data` is a shared dependency, not a feature dependency). See `_shared/patterns.md` → "Core Module Tiers" + `architecture/data.md` → "Shared remote data". |
| Standings scope | Computed only from games with `finished == "TRUE"` in the selected group | Include in-progress LIVE scores | Matches conventional "MP" semantics (a live match isn't yet a completed result) |
| Standings tiebreak | Points desc -> Goal Difference desc -> Goals For desc -> team code asc | Head-to-head | API has no head-to-head endpoint; GD/GF tiebreak matches sample data ordering (BRA GD+1 ranks above CRO GD 0 at equal points) |
| Fixtures ordering | Status priority LIVE -> FINISHED -> UPCOMING; FINISHED sorted by date desc (most recent first), UPCOMING sorted by date asc (soonest first) | Pure chronological | Matches blueprint's "newest/live first" sample ordering (CRO 1-1 GHA LIVE, then MEX 2-1 BRA FT, then MEX vs GHA upcoming) |
| `liveMinuteLabel` | Always `null` (LIVE status derived from `time_elapsed == "live"`, API provides no minute) | Parse a minute from API | Same precedent as `matches`/`today` - `liveMinuteLabel = null` always in the real-data path |
| `onFixtureClick` target | No-op `{}` at integration time (hardwired inside `GroupsScreen`) | Wire to a stub `matchdetail` route | No `matchdetail` feature exists; same as `matches`' `onMatchClick = {}` |
| Timezone-aware fixture dates & sort order | `GroupsRepositoryImpl` injects `TimeZoneRepository` (`:core:data`, Koin auto-resolves the existing singleton — no DI wiring change); `local_date` is the **venue local time** — `venueTimeZone(game.stadiumId)` (from `STADIUM_TIMEZONES` map in `core/data/.../timezone/MatchTime.kt`) is the source timezone, converted to `timeZoneRepository.timeZone.value` via `convertApiDateTime(localDate, venueTimeZone, targetTimeZone)` before deriving `FixtureDto.dateLabel`/`kickoffTimeLabel` (UPCOMING) and the FINISHED-desc/UPCOMING-asc `fixtureDateSortKey` (epoch-seconds of the converted instant) | Sort/format directly from the raw string; treat all games as DC time | API `local_date` is venue local (LA=PDT/UTC-7, NY=EDT/UTC-4, Dallas=CDT/UTC-5, Mexico City=UTC-6) — fixed timezone caused 3h errors for western venues; shared `:core:data` helper keeps every displayed fixture date/time consistent across Matches/Today/Groups |

## Last Updated
- 2026-06-16 - Fix venue timezone bug: API `local_date` is venue local time, not Washington DC time. Added `@SerialName("stadium_id") val stadiumId: String` to `GroupsItems.GameItem` (was missing). `GroupsRepositoryImpl` now calls `convertApiDateTime(localDate, venueTimeZone(game.stadiumId), targetTimeZone)` — both `fixtureDateSortKey` and `toFixtureDto` call sites updated.
- 2026-06-15 - Fix live-match detection & remove unused minute placeholder: change `timeElapsed` check from `"playing"` to `"live"` per actual API response format. Remove minute template from `live_minute_template` → `live_label` ("Live"). Update `LiveBadge` to not accept `minuteLabel` parameter. LIVE fixtures now display simple "Live" badge without minute since API provides no elapsed-minute data; status priority sort (LIVE -> FINISHED -> UPCOMING) works correctly.
- 2026-06-15 - Add Persian (fa) locale support: create values-fa/strings.xml sibling with Persian translations for all 18 user-facing strings (groups_title, group_tab_template, …, error_message). Bilingual (English/Persian) i18n now complete.
- 2026-06-15 - Correct API timezone source from `Asia/Tehran` to `America/New_York` (Washington, DC / EDT): API `local_date` values are in DC time, not Tehran. Updated `:core:common`'s `API_TIME_ZONE` constant and `convertApiDateTime` documentation; updated Design Decision to reflect the correct source timezone
- 2026-06-15 - Fix JSON parse crash on `/get/games`: `GameItem.homeScore`/`awayScore` now default `""` so `coerceInputValues` handles JSON `null` on not-yet-played knockout games; remove top-bar search icon and per-status trailing fixture icons (chevron/calendar/stadium) - fixture row content now centered horizontally+vertically, `LiveBadge` overlay remains sole live indicator; `GroupsTopBar` (no border, icon+title row with `spacedBy(16.dp)`) is the baseline style for other features' top bars; make fixture dates/times and fixture sort order timezone-aware — `GroupsRepositoryImpl` now injects `TimeZoneController` and converts `local_date` (America/New_York) via `:core:common`'s `convertApiDateTime`/`toKickoffTimeLabel` to the user's selected time zone (Settings) before computing `dateLabel`/`kickoffTimeLabel`/`fixtureDateSortKey`

## Requirements

### Requirement: Group standings table
The system SHALL show a sortable 4-team standings table (P/W/D/L/GF/GA/GD/Pts) for the selected group, computed from `finished == "TRUE"` group-stage games.

#### Scenario: Groups data loads successfully
- GIVEN the user navigates to the Groups tab
- WHEN the API call (`/get/games`, `/get/teams`) completes successfully
- THEN Group A's standings table and fixtures MUST be displayed
- AND the loading state MUST transition to success

#### Scenario: Negative goal difference
- GIVEN a standings row has `goalDifference < 0`
- WHEN the table renders
- THEN the GD cell MUST be colored `error`, with no `+` prefix

### Requirement: Group fixtures list
The system SHALL show all of the selected group's fixtures, ordered LIVE -> FINISHED -> UPCOMING, each rendered per its status.

#### Scenario: LIVE fixture
- GIVEN the group has a LIVE game (`time_elapsed == "live"`)
- WHEN the screen renders fixtures
- THEN `LiveBadge` MUST be shown, pulsing (respecting reduced-motion), with border `primary @ 20%`

#### Scenario: FINISHED fixture
- GIVEN the group has a FINISHED game (`finished == "TRUE"`)
- WHEN the screen renders fixtures
- THEN the card MUST be clickable -> `onFixtureClick(id)`, and the winner's score MUST be tinted `primary`

### Requirement: Group selection
The system SHALL let the user switch the selected group (A-H) via a horizontal pill row, re-rendering standings + fixtures without leaving the screen.

#### Scenario: Group selection updates content
- GIVEN the user is on the Groups tab with Group A selected
- WHEN the user taps the "Group B" pill
- THEN `selectedGroup` MUST update to "B" via `setState`
- AND the standings table and fixtures list MUST re-render for Group B (recomputed from cached games/teams, no re-fetch)

### Requirement: Error handling
The system SHALL show a shared error state with retry on network failure.

#### Scenario: Groups handles network errors
- GIVEN the user is on the Groups tab
- WHEN a network error occurs
- THEN `AppErrorState` MUST be displayed with `error_title`/`error_message` and a retry button
- AND tapping retry MUST call `GroupsViewModel.retry()` and transition `dataState` to `Success` on a subsequent successful call

### Requirement: Bottom-nav integration
The system SHALL wire `GroupsRoute` as the 3rd bottom-nav tab (`TopLevelDestination.GROUPS`).

#### Scenario: Groups tab navigates to GroupsScreen
- GIVEN the app is running with the bottom nav visible
- WHEN the user taps the "Groups" tab
- THEN `GroupsScreen` (Group A standings + fixtures) MUST be displayed

### Requirement: Timezone-aware fixture times
The system SHALL display fixture dates/times (`FixtureDto.dateLabel`, `kickoffTimeLabel`) and order fixtures, in the user's selected time zone (Settings → Time Zone), converting from each venue's local time using `venueTimeZone(game.stadiumId)`.

#### Scenario: Fixture dates, times, and ordering follow the selected time zone
- GIVEN the user has selected a time zone in Settings
- WHEN `GroupsRepositoryImpl.getGroups(selectedGroup)` builds `GroupsDto`
- THEN every UPCOMING `FixtureDto.dateLabel`/`kickoffTimeLabel` MUST reflect the `LocalDateTime` converted from `venueTimeZone(game.stadiumId)` to the user's selected zone
- AND `fixtureDateSortKey` MUST be computed from the converted instant's epoch seconds, so FINISHED-desc/UPCOMING-asc ordering reflects the selected zone

## Architecture

### Package Structure (as built)
```
feature/groups/src/commonMain/
├── kotlin/thisissadeghi/kickoff/groups/
│   ├── data/
│   │   ├── model/
│   │   │   ├── GroupsItems.kt    (GameItem, TeamItem — API models)
│   │   │   └── GroupsDtos.kt     (GroupsDto + nested DTOs, FixtureStatus enum)
│   │   ├── remote/
│   │   │   └── GroupsResources.kt (GamesResource, TeamsResource)
│   │   ├── datasource/
│   │   │   ├── GroupsRemoteDataSource.kt
│   │   │   └── GroupsRemoteDataSourceImpl.kt
│   │   └── repository/
│   │       ├── GroupsRepository.kt
│   │       └── GroupsRepositoryImpl.kt
│   ├── presentation/
│   │   ├── GroupsUiModel.kt
│   │   ├── GroupsViewModel.kt
│   │   ├── ui/
│   │   │   ├── GroupsScreen.kt          (GroupsScreen, GroupsScreenRoot + previews)
│   │   │   ├── GroupsUtils.kt           (formatGoalDifference)
│   │   │   ├── motion/
│   │   │   │   └── GroupsMotion.kt      (rememberLiveBadgePulseAlpha, reduced-motion gated)
│   │   │   └── components/
│   │   │       ├── GroupsTopBar.kt
│   │   │       ├── GroupTabRow.kt
│   │   │       ├── GroupsContent.kt
│   │   │       ├── StandingsTable.kt
│   │   │       ├── FixturesSectionHeader.kt
│   │   │       ├── FixtureCard.kt
│   │   │       └── LiveBadge.kt
│   │   └── navigation/
│   │       └── GroupsNavigation.kt      (GroupsRoute, NavGraphBuilder.groups())
│   └── di/
│       └── GroupsModules.kt             (groupsModule)
└── composeResources/
    ├── values/strings.xml                (21 keys)
    └── drawable/
        └── stadium.xml
```

### Data Flow
```
worldcup26.ir → GroupsRemoteDataSource → GroupsRepository → GroupsViewModel → GroupsScreen
  /get/games        Either<List<GameItem>>      getGroups(          UiState<GroupsDto>
  /get/teams        Either<List<TeamItem>>        selectedGroup):   (inside GroupsUiModel)
                                                   Either<GroupsDto>
```
`GroupsRepositoryImpl` caches raw `games`/`teams` after the first success; every `getGroups(selectedGroup)` call recomputes `GroupsDto` (groups list, standings, fixtures) from the cache - no UI mapping in the data layer (Rule 11), and no re-fetch on group switch.

`GroupsRepositoryImpl` also injects `TimeZoneRepository` (`:core:data`, Koin-auto-resolved) and reads `timeZoneRepository.timeZone.value` on every `getGroups(...)` call; `local_date` is **venue local time** — `venueTimeZone(game.stadiumId)` (from `STADIUM_TIMEZONES` map in `core/data/.../timezone/MatchTime.kt`) provides the source timezone to `convertApiDateTime(localDate, venueTimeZone, targetTimeZone)`; `LocalDateTime.toKickoffTimeLabel()`/date formatters derive `FixtureDto.dateLabel`/`kickoffTimeLabel`, while `fixtureDateSortKey` uses the converted instant's epoch seconds — so a Settings time-zone change is reflected on the next `getGroups(...)` call without restart.

### Key Classes
| Class | Purpose | Location |
|-------|---------|----------|
| GroupsRemoteDataSource / Impl | 2 `ApiClient.get(...)` calls (`/get/games`, `/get/teams`), envelope unwrap | data/datasource/ |
| GroupsRepository / Impl | Caching, group-list derivation, standings computation (finished games only, tiebreak Pts->GD->GF->code), timezone-aware fixtures ordering + date/time label formatting (via injected `TimeZoneRepository` + `venueTimeZone(stadiumId)`/`convertApiDateTime`/`toKickoffTimeLabel` from `:core:data`) | data/repository/ |
| GroupsViewModel | `loadGroups`/`retry`/`onGroupSelected` | presentation/ |
| GroupsScreen / GroupsScreenRoot | UI composition - `XScreen` with `topBar = GroupsTopBar`, routes `UiState` to `AppLoadingState`/`AppErrorState`/`GroupsContent` | presentation/ui/ |

### Data Models
```kotlin
// data/model/GroupsItems.kt — API models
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
)

@Serializable
data class TeamItem(
    val id: String,
    @SerialName("name_en") val nameEn: String,
    val flag: String,
    @SerialName("fifa_code") val fifaCode: String,
)

// data/model/GroupsDtos.kt — presentation DTOs
enum class FixtureStatus { LIVE, FINISHED, UPCOMING }

data class GroupsDto(
    val groups: ImmutableList<String>,            // ["A".."H"]
    val standings: ImmutableList<StandingRowDto>, // for selectedGroup, rank 1-4
    val fixtures: ImmutableList<FixtureDto>,       // for selectedGroup, LIVE/FINISHED/UPCOMING order
)

data class TeamDto(val code: String, val name: String, val flagUrl: String)

data class StandingRowDto(
    val rank: Int,
    val team: TeamDto,
    val played: Int,
    val won: Int,
    val drawn: Int,
    val lost: Int,
    val goalsFor: Int,
    val goalsAgainst: Int,
    val goalDifference: Int,
    val points: Int,
)

data class FixtureDto(
    val id: String,
    val homeTeam: TeamDto,
    val awayTeam: TeamDto,
    val homeScore: Int? = null,
    val awayScore: Int? = null,
    val status: FixtureStatus,
    val liveMinuteLabel: String? = null,
    val dateLabel: String? = null,        // "June 24" — UPCOMING only
    val kickoffTimeLabel: String? = null, // "18:00"  — UPCOMING only
)
```

`FixtureDto.dateLabel`/`kickoffTimeLabel` (UPCOMING) and fixture ordering (`fixtureDateSortKey`) are computed in the user's selected time zone (see Design Decisions → "Timezone-aware fixture dates & sort order").

## Repository Contract
```kotlin
interface GroupsRepository {
    suspend fun getGroups(selectedGroup: String): Either<GroupsDto>
}
```

## DI Module
```kotlin
// di/GroupsModules.kt
val groupsModule: Module =
    module {
        singleOf(::GroupsRemoteDataSourceImpl).bind<GroupsRemoteDataSource>()
        singleOf(::GroupsRepositoryImpl).bind<GroupsRepository>()
        viewModelOf(::GroupsViewModel)
    }
```

`GroupsRepositoryImpl`'s second constructor parameter, `TimeZoneRepository`, is a `:core:data` singleton — Koin resolves it automatically; no module change needed.

## Integration Points

| Point | File | Status |
|-------|------|--------|
| Module include | settings.gradle.kts | done - `include(":feature:groups")` |
| Dependency | composeApp/build.gradle.kts | done - `implementation(project(":feature:groups"))` |
| DI init | initKoin.kt | done - `groupsModule` added to `modules(...)` |
| Navigation | BaseAppNavHost.kt | done - `groups()` added alongside `today()`/`matches()` |
| Bottom-bar tab | TopLevelDestination.kt | done - `GROUPS(TodayRoute)` -> `GROUPS(GroupsRoute)`; no `App.kt` change (icon/label/shape/insets already correct) |

## State Management

### UiModel Structure
```kotlin
data class GroupsUiModel(
    val selectedGroup: String = "A",
    val dataState: UiState<GroupsDto> = UiState.Uninitialized,
)
```

### State Transitions
- `init { loadGroups() }` - fires on ViewModel creation; sets `dataState = UiState.Loading`, then `Success(GroupsDto)` or `Failed(error)`.
- `retry()` - re-invokes `loadGroups()`.
- `onGroupSelected(group)` - `setState { copy(selectedGroup = group) }`, then `loadGroups()` (repository recomputes from cache, no network call).

## Navigation

- **Route:** `GroupsRoute` (`@Serializable object`, `presentation/navigation/GroupsNavigation.kt`)
- **Entry:** `navController.navigate(GroupsRoute)` - wired as `TopLevelDestination.GROUPS.route`, the app's 3rd bottom-nav tab
- **Callbacks:** `GroupsNavigation.kt`'s `NavGraphBuilder.groups()` takes no params; `GroupsScreen` wires `onFixtureClick` as a no-op `{}` internally (Non-Goals)

## UI Composition

`GroupsContent` (LazyColumn): `stickyHeader { GroupTabRow }` -> `item { StandingsTable }` -> `item { FixturesSectionHeader }` -> `items(fixtures) { FixtureCard }`.

| Component | Purpose |
|-----------|---------|
| `GroupsTopBar` | Top app bar - "GROUPS" title |
| `GroupTabRow` / `GroupTabChip` | Horizontal A-H pill row, sticky header |
| `StandingsTable` / `StandingsHeaderCell` / `StandingsRow` / `StandingsStatCell` | 4-team standings table; rank-1/2 highlighted (top-2 advance visual); GD cell colored `error` when negative |
| `FixturesSectionHeader` | "Group fixtures" section header |
| `FixtureCard` / `FixtureTeamCode` / `FixtureCenter` / `ScorePill` / `KickoffPill` / `ScoreDigit` | Per-fixture row, content centered horizontally+vertically; LIVE/FINISHED/UPCOMING rendering, winner's score tinted `primary`. Trailing status icon removed - `LiveBadge` overlay remains sole live indicator |
| `LiveBadge` | Pulsing LIVE indicator (reduced-motion aware) |

## Strings
18 keys in `feature/groups/src/commonMain/composeResources/values/strings.xml`: `groups_title`, `group_tab_template`, `standings_header_template`, `standings_col_*` (rank/team/mp/w/d/l/gf/ga/gd/pts), `fixtures_header`, `live_minute_template`, `ft_label`, `error_title`, `error_message`.
