# Today Specification

## Metadata
| Field | Value |
|-------|-------|
| Version | 1.3.3 |
| Status | Active |
| Created | 2026-06-11 |
| Updated | 2026-06-16 |

## Purpose
"Today" is the primary (start) tab of Kickoff26, replacing "Home". It surfaces the World Cup 2026 matches happening **today**, the teams the user is implicitly following (those playing today), a short list of upcoming fixtures, and quick-links to other sections of the app. It is built design-aware from the approved Stitch blueprint `.claude/docs/today/designs/today_blueprint.md`.

## Goals
- Replace the countdown-centric "Home" screen with a "Today"-centric daily digest screen.
- Surface live/today's matches, teams playing today ("Following"), and a short upcoming-fixtures list, sourced from the existing `worldcup26.ir` API.
- Become the app's start destination / first bottom-nav tab.
- Cleanly remove the `home` feature (module, DI, nav, tab) once `today` is verified working.

## Non-Goals
- A star-toggle UI for favoriting/unfavoriting teams — `FavoriteTeamsRepository` (shared, `:core:common`) is the source of truth and `today` reads it, but the toggle UI ships with a future "Teams" feature (see Design Decisions).
- Implementing `Bracket` — its Explore quick-link remains a no-op callback (no such feature exists yet).
- An in-app language picker — locale/RTL is driven by the OS setting via `:core:common`'s `ProvideAppLocale`, not a `today`-feature toggle (see settings for the eventual user-facing control).
- Match detail screen — `onMatchClick`/`onTeamClick`/`onViewAll*` are no-op callbacks for now (mirrors `home`'s `onViewAllMatches = {}` precedent).
- Settings screen — `onSettingsClick` is a no-op callback.
- Group standings table (this was `home`'s feature; not part of `today`'s design).

## Background & Rationale
The WC2026 tournament has started (current date 2026-06-11, which is also the first matchday in the live `worldcup26.ir` data). A countdown-to-kickoff hero (the `home` screen's centerpiece) is no longer the most useful entry point — users now want "what's on today, who am I watching, what's next". The approved `today` Stitch design replaces this with a daily-digest layout. Per the original brief, `today` becomes the new primary tab and `home` is retired.

## Platform Profile & Capabilities
| Field | Value |
|-------|-------|
| Platform Profile | network |
| Capabilities | none |
| Native view | No |
| Sourcing option | n/a |
| iOS-Swift bridge | No |

## Design Decisions
| Decision | Choice | Alternatives | Rationale |
|----------|--------|--------------|-----------|
| "Today" reference date | Computed via `resolveReferenceDate()`: the earliest fixture date ≥ `Clock.System.todayIn(timeZoneController.timeZone.value)` (fixture dates are the converted, user-timezone `LocalDate`s), falling back to the tournament's last fixture date once that clock passes every fixture | Hardcoded constant `"06/11/2026"`; `TimeZone.currentSystemDefault()` (device default, original 1.2.0 scope) | The hardcoded matchday-1 constant froze "Today's Matches"/"Upcoming"/date-labels on the first day forever. Anchoring to the user's *selected* time zone (Settings), not the device's, keeps "today" consistent with every displayed kickoff time — late-night kickoffs that shift across a day boundary after conversion are bucketed correctly. |
| Timezone-aware kickoff & date labels | `TodayRepositoryImpl` injects `TimeZoneRepository` (`:core:data`, Koin auto-resolves the existing singleton — no DI wiring change); `local_date` is the **venue local time** — each stadium has its own IANA timezone stored in `STADIUM_TIMEZONES` map in `core/data/.../timezone/MatchTime.kt`; `venueTimeZone(game.stadiumId)` supplies the source timezone to `convertApiDateTime(localDate, venueTimeZone, targetTimeZone)`, which converts to `timeZoneRepository.timeZone.value`; then `LocalDateTime.toKickoffTimeLabel()` derives `MatchDto.kickoffTime` and the converted `.date` drives `matchDateLabel`/`nextMatchDateLabel` and the today/future partitioning | Format directly from the raw string; treat all games as DC time | API `local_date` is venue local (e.g. LA games at PDT/UTC-7, NY games at EDT/UTC-4, Dallas at CDT/UTC-5, Mexico City at UTC-6) — a single fixed timezone caused a 3-hour error for western venues (18:00 LA showed as 01:30 Tehran instead of 04:30) |
| "Following" teams | Derived: each FIFA code in `FavoriteTeamsRepository.favoriteTeamCodes` (new `:core:common` singleton, Koin `singleOf`), annotated with its next future fixture (`nextOpponentCode`, `nextMatchDateLabel`); empty when the user has no favorites | Derive from "teams playing today" (previous approach) | "Following" must reflect the user's chosen teams, not an incidental derivation from today's schedule. `FavoriteTeamsRepository` is the shared source of truth a future "Teams" tab will write to via `toggleFavorite()`; `today` only reads it (Rule: features never depend on other features, but may depend on `:core:common`). `today_following_empty` ("Star teams to follow them here") renders when `favoriteTeamCodes` is empty. |
| Stadium data source | New `/get/stadiums` endpoint + `StadiumItem` model (`name_en`, `city_en` → `stadiumName`/`stadiumLocation`) | Hardcode/omit stadium row | `GameItem.stadium_id` is the only stadium link; `home` never needed stadium info so no existing model. `/get/stadiums` exists on `worldcup26.ir` (verified) and is required by the blueprint's `StadiumRow`. |
| Bottom nav structure | Wire the full **4-tab** nav per blueprint: `Today` (route `TodayRoute`, `startDestination`, icon `calendar_today_fill`, label "Today") / `Matches` (icon `sports_score`, label "Matches") / `Groups` (icon `grid_view`, label "Groups") / `Teams` (icon `groups`, label "Teams"). `Groups`/`Teams` are placeholder destinations (route `TodayRoute`, no-op, same pattern `Matches`/`Profile` had pointing at `HomeRoute`); the existing `Profile` tab is dropped. | Keep existing 3-tab nav (Today/Matches/Profile), rename tab 1 only | Blueprint specifies a 4-tab Today/Matches/Groups/Teams nav with dedicated icons (`calendar_today_fill`/`sports_score`/`grid_view`/`groups`, all already downloaded as feature-domain icons in Task 11). User directed full adoption of the new nav structure rather than the minimal 3-tab rename. `Groups`/`Teams` features don't exist yet, so their tabs are placeholders pointing at `TodayRoute` until those features land. |
| `isLive` / live data | Keep `MatchDto.isLive` + `LiveBadge` (pulsing) per blueprint, fed by `time_elapsed == "live"` | Drop live-card branch entirely since current API data is always `"notstarted"` | Mapping is free, future-proof or-not, costs nothing — `MatchCard` already branches on `isLive`. With current data all of "Today's Matches" render as upcoming-style cards (`KickoffBadge`), which is correct given there's no live match today. |
| Global font swap (Outfit → Public Sans) | Apply now, in this feature, to `:core:designsystem`'s `XFontFamily()` | Defer | Blueprint requires it (user pre-confirmed, project-wide). Since `home` was deleted in this same change, there is no other screen to "re-verify" afterward except `today` itself + the shared loading/failed/app-shell screens. |
| Upcoming list size | Cap at the next 5 future fixtures (sorted by date) | Unbounded list | "Upcoming" is a short preview inside a daily-digest screen ("View All" is the no-op escape hatch to a future full list); 100+ rows in a `LazyColumn` `item {}` block (not its own `LazyColumn`) would be unreasonable. |

## Last Updated
- 2026-06-16 - Fix venue timezone bug: API `local_date` is venue local time, not Washington DC time. Added `STADIUM_TIMEZONES` map + `venueTimeZone(stadiumId)` in `core/data/.../timezone/MatchTime.kt`; updated `convertApiDateTime` signature to accept an explicit `venueTimeZone` parameter; `TodayRepositoryImpl` now passes `venueTimeZone(game.stadiumId)` as the source timezone. Western US venues (LA/Seattle/Vancouver = PDT/UTC-7) were 3h off; fix confirmed Iran vs NZ: 18:00 PDT → 04:30 Tehran (was 01:30).
- 2026-06-15 - Fix live-match detection & remove unused minute placeholder: change `timeElapsed` check from `"playing"` to `"live"` per actual API response format. Remove minute template from `today_live_template` → `today_live_label` ("LIVE"). Update `LiveBadge` to not accept `minuteLabel` parameter. Live matches now display simple "LIVE" badge without minute since API provides no elapsed-minute data.
- 2026-06-15 - Add Persian (fa) locale support: create values-fa/strings.xml sibling with Persian translations for all 20 user-facing strings (today_app_name, cd_settings, today_matches_title, …, today_error_message). Bilingual (English/Persian) i18n now complete; runtime locale selection via Settings → Language drives Res string access.
- 2026-06-15 - Correct API timezone source from `Asia/Tehran` to `America/New_York` (Washington, DC / EDT): API `local_date` values are in DC time, not Tehran. Updated `:core:common`'s `API_TIME_ZONE` constant and `convertApiDateTime` documentation; updated Design Decision, Requirement, and Architecture sections to reflect the correct source timezone
- 2026-06-15 - Fix JSON parse crash on `/get/games`: `GameItem.homeScore`/`awayScore` (in `TodayItems.kt`) now default `""` so `coerceInputValues` handles JSON `null` on not-yet-played knockout games; remove top-bar language selector (`TodayUiModel.language`/`LanguageController` wiring/`LanguagePill` dropped, `today_lang_en`/`today_lang_fa` strings removed); `TodayTopBar` rebuilt to groups' baseline style (64dp Row, no border, background=`colorScheme.background`, leading `sports_soccer` icon + titleLarge Bold title, trailing settings `IconButton` kept); Explore quick-links for Matches/Groups/Teams now navigate to their bottom-nav tab via `BaseAppNavHost`'s `navigateToTab`, Bracket remains a no-op; make kickoff times, match date labels, and the today/upcoming boundary timezone-aware — `TodayRepositoryImpl` now injects `TimeZoneController`, converts `local_date` (America/New_York) via `:core:common`'s `convertApiDateTime`/`toKickoffTimeLabel`, and computes `resolveReferenceDate()` from `Clock.System.todayIn(timeZoneController.timeZone.value)` instead of the device default
- 2026-06-11 - Generated from implementation
- 2026-06-14 - Reference date now computed dynamically (`resolveReferenceDate()`) instead of frozen on matchday 1; "Following" now derives from new shared `FavoriteTeamsRepository` (`:core:common`) instead of "teams playing today"

## Requirements

### Requirement: Today's Matches
The system SHALL fetch the current matchday's fixtures from `worldcup26.ir` and render them as a horizontally scrollable list of match cards, each showing team flags, scores (when live), kickoff time, group, and stadium.

#### Scenario: Today data loads successfully
- GIVEN the user opens the app
- WHEN `/get/games`, `/get/teams`, `/get/stadiums` all succeed
- THEN `TodayUiModel.dataState` MUST become `UiState.Success(TodayDto(...))`
- AND `TodaysMatchesSection`, `FollowingSection`, `UpcomingSection`, `ExploreSection` MUST all render

#### Scenario: Today handles network errors
- GIVEN the user is on the Today screen
- WHEN any of the 3 API calls fails
- THEN `AppErrorState` MUST be displayed with `today_error_title`/`today_error_message` and a retry button

#### Scenario: Retry succeeds after error
- GIVEN `AppErrorState` is displayed
- WHEN the user taps retry
- THEN `TodayViewModel.retry()` MUST call `getToday()` again
- AND a successful response MUST transition `dataState` to `UiState.Success`

#### Scenario: Load empty state (no matches today)
- GIVEN `todayGames` is empty for the reference date
- WHEN the repository computes `TodayDto`
- THEN `TodayDto.matches` MUST be `[]`
- AND `TodaysMatchesSection` MUST render its empty state without crashing

### Requirement: Following
The system SHALL derive a "Following" list from the user's favorited teams (`FavoriteTeamsRepository.favoriteTeamCodes`), each annotated with its next future fixture.

#### Scenario: Following section reflects favorited teams
- GIVEN `FavoriteTeamsRepository.favoriteTeamCodes` contains 2 FIFA codes that each have a future fixture
- WHEN `getToday()` completes
- THEN `TodayDto.followingTeams` MUST contain an entry per favorited code with a future fixture, each with a `nextOpponentCode`/`nextMatchDateLabel` derived from that team's earliest future fixture
- AND a favorited code with no future fixture MUST be omitted

#### Scenario: Following is empty when there are no favorite teams
- GIVEN `FavoriteTeamsRepository.favoriteTeamCodes` is empty
- WHEN the repository computes `TodayDto`
- THEN `TodayDto.followingTeams` MUST be `[]`
- AND `today_following_empty` ("Star teams to follow them here") MUST be shown in `FollowingSection`

### Requirement: Upcoming
The system SHALL show a short preview (up to 5) of the next future fixtures across the tournament, sorted by date.

#### Scenario: Upcoming list is capped at 5
- GIVEN `futureGames` (sorted by `local_date`) contains more than 5 fixtures
- WHEN the repository computes `TodayDto`
- THEN `TodayDto.upcomingMatches` MUST contain exactly the first 5 entries from `futureGames`

#### Scenario: Upcoming list is empty when there are no future fixtures
- GIVEN `futureGames` is empty
- WHEN the repository computes `TodayDto`
- THEN `TodayDto.upcomingMatches` MUST be `[]`
- AND `UpcomingSection` MUST render without crashing

### Requirement: Explore
The system SHALL provide a 2x2 grid of quick-link cards to other app sections (Matches, Groups, Teams, Bracket). Matches/Groups/Teams navigate to their bottom-nav tab; Bracket remains a no-op (no such feature exists).

#### Scenario: Explore quick-links navigate to their tab
- GIVEN the Today screen is in `UiState.Success`
- WHEN the user taps the Matches/Groups/Teams `QuickLinkCard`
- THEN `BaseAppNavHost` MUST switch to the corresponding tab (`MatchesRoute`/`GroupsRoute`/`TeamsRoute`) via the same tab-switch `navigate` pattern used by the bottom nav (`popUpTo(start){saveState=true}`, `launchSingleTop=true`, `restoreState=true`)

#### Scenario: Bracket quick-link is a no-op
- GIVEN the Today screen is in `UiState.Success`
- WHEN the user taps the Bracket `QuickLinkCard`
- THEN tapping it MUST invoke a no-op callback (`onBracketClick`)

### Requirement: App start destination and bottom navigation
The system SHALL launch into the Today screen as the start destination, with a 4-tab bottom navigation bar (Today/Matches/Groups/Teams), replacing the former Home-centric 3-tab nav.

#### Scenario: App start destination is Today
- GIVEN the app launches
- WHEN `BaseAppNavHost` is composed
- THEN `TodayRoute` MUST be the `startDestination` (was `HomeRoute`)

#### Scenario: Bottom nav shows 4 tabs with Today selected by default
- GIVEN the app launches
- WHEN the bottom nav bar renders
- THEN it MUST show 4 tabs: Today (`calendar_today_fill`, selected by default, → `TodayRoute`), Matches (`sports_score`), Groups (`grid_view`), Teams (`groups`)
- AND Groups/Teams MUST be placeholders that route to `TodayRoute`

#### Scenario: Home fully removed
- GIVEN `feature/home/` has been deleted and all references removed
- WHEN `./gradlew assembleDebug` runs
- THEN the build MUST succeed with no unresolved references to `home`/`Home*`/`outfit`

### Requirement: Timezone-aware match times
The system SHALL display kickoff times and date labels (`matchDateLabel`, `nextMatchDateLabel`) in the user's selected time zone (Settings → Time Zone), and SHALL anchor the "today" reference date to that time zone, converting from the API's venue-local `local_date` using each game's stadium timezone.

#### Scenario: Kickoff times and the today boundary follow the selected time zone
- GIVEN the user has selected a time zone in Settings
- WHEN `TodayRepositoryImpl.getToday()` builds `TodayDto`
- THEN every `MatchDto.kickoffTime`, `matchDateLabel`, and `FollowingTeamDto.nextMatchDateLabel` MUST reflect the `LocalDateTime` converted from `venueTimeZone(game.stadiumId)` to the user's selected zone
- AND `resolveReferenceDate()` MUST use `Clock.System.todayIn(timeZoneRepository.timeZone.value)`, so `TodayDto.matches`/`upcomingMatches` partitioning reflects the selected zone's "today"

## Architecture

### Package Structure
```
feature/today/src/commonMain/kotlin/thisissadeghi/kickoff/today/
├── data/
│   ├── model/
│   │   ├── TodayItems.kt        # GameItem, TeamItem, StadiumItem (API models)
│   │   └── TodayDtos.kt         # TodayDto, MatchDto, TeamDto, FollowingTeamDto
│   ├── remote/
│   │   └── TodayResources.kt    # GamesResource, TeamsResource, StadiumsResource
│   ├── datasource/
│   │   ├── TodayRemoteDataSource.kt
│   │   └── TodayRemoteDataSourceImpl.kt
│   └── repository/
│       ├── TodayRepository.kt
│       └── TodayRepositoryImpl.kt
├── presentation/
│   ├── TodayViewModel.kt
│   ├── TodayUiModel.kt
│   ├── TodayScreen.kt
│   ├── ui/
│   │   ├── components/          # TodayContent, TodaysMatchesSection, MatchCard,
│   │   │                         # ScoreRow, TeamColumn, GroupBadge, KickoffBadge,
│   │   │                         # StadiumRow, LiveBadge, FollowingSection, TeamChip,
│   │   │                         # UpcomingSection, UpcomingMatchRow, FlagTeamLabel,
│   │   │                         # ExploreSection, QuickLinkCard, TodayTopBar, SectionHeader
│   │   └── motion/
│   │       └── TodayMotion.kt   # LIVE dot pulse animation
│   └── navigation/
│       └── TodayNavigation.kt   # TodayRoute, NavGraphBuilder.today()
└── di/
    └── TodayModules.kt          # todayModule
```

### Data Flow
```
[worldcup26.ir] → TodayRemoteDataSource → TodayRepository → TodayViewModel → [TodayScreen]
   /get/games        Either<List<GameItem>>     getToday():       UiState<TodayDto>
   /get/teams         Either<List<TeamItem>>    Either<TodayDto>  (inside TodayUiModel)
   /get/stadiums    Either<List<StadiumItem>>
```
(Repository fetches teams/stadiums/games, partitions into today's matches / following teams / upcoming matches, and returns `Either<TodayDto>` unchanged. ViewModel stores it in `UiState<TodayDto>` inside `TodayUiModel`. No mapping to a presentation-layer mirror type — Rule 11.)

`TodayRepositoryImpl` also injects `TimeZoneRepository` (`:core:data`, Koin-auto-resolved) and reads `timeZoneRepository.timeZone.value` on every `getToday()` call; `local_date` is **venue local time** — `venueTimeZone(game.stadiumId)` (from the `STADIUM_TIMEZONES` map in `core/data/.../timezone/MatchTime.kt`) is the source timezone passed to `convertApiDateTime(localDate, venueTimeZone, targetTimeZone)`, and `LocalDateTime.toKickoffTimeLabel()`/`.date` drive `kickoffTime`, `matchDateLabel`, `nextMatchDateLabel`, and the `resolveReferenceDate()` today/future boundary.

### Key Classes
| Class | Purpose | Location |
|-------|---------|----------|
| TodayRemoteDataSource | API operations interface (`getGames`/`getTeams`/`getStadiums`) | data/datasource/ |
| TodayRemoteDataSourceImpl | Ktor `Resources`-based implementation | data/datasource/ |
| TodayRepository | Data coordination interface (`getToday(): Either<TodayDto>`) | data/repository/ |
| TodayRepositoryImpl | Fetches + partitions + maps games/teams/stadiums into `TodayDto`; derives `followingTeams` from `FavoriteTeamsRepository`; converts kickoff times/date labels and the "today" reference date to the user's selected zone via injected `TimeZoneRepository` + `venueTimeZone(stadiumId)`/`convertApiDateTime`/`toKickoffTimeLabel` from `:core:data` (Rule 11) | data/repository/ |
| FavoriteTeamsRepository | Shared `:core:common` singleton holding `favoriteTeamCodes: StateFlow<Set<String>>` + `toggleFavorite()`; read-only here, written by a future "Teams" tab | `:core:common` favorites/ |
| TimeZoneRepository | Shared `:core:data` singleton holding `timeZone: StateFlow<TimeZone>` (user's selected zone) + `setTimeZone()`; read-only here, written by the Settings feature | `:core:data` timezone/ |
| TodayViewModel | Loads `getToday()` on init, exposes `retry()` | presentation/ |
| TodayScreen / TodayScreenRoot | UI composition, routes `UiState`, `XScreen(topBar = TodayTopBar)`; threads `onMatchesClick`/`onGroupsClick`/`onTeamsClick`/`onSettingsClick` to `TodayContent`/`TodayTopBar` | presentation/TodayScreen.kt |

### Data Models
```kotlin
// data/model/TodayDtos.kt
data class TodayDto(
    val matches: List<MatchDto>,
    val followingTeams: List<FollowingTeamDto>,
    val upcomingMatches: List<MatchDto>,
)

data class MatchDto(
    val group: String,
    val homeTeam: TeamDto,
    val awayTeam: TeamDto,
    val homeScore: Int? = null,
    val awayScore: Int? = null,
    val kickoffTime: String,
    val isLive: Boolean = false,
    val liveMinuteLabel: String? = null,
    val stadiumName: String,
    val stadiumLocation: String,
    val matchDateLabel: String,
)

data class TeamDto(
    val code: String,
    val name: String,
    val flagUrl: String,
)

data class FollowingTeamDto(
    val team: TeamDto,
    val nextOpponentCode: String,
    val nextMatchDateLabel: String,
)
```

`MatchDto.kickoffTime`/`matchDateLabel` and `FollowingTeamDto.nextMatchDateLabel` are formatted in the user's selected time zone (see Design Decisions → "Timezone-aware kickoff & date labels").

## Integration Points

| Point | File | Status |
|-------|------|--------|
| Module include | settings.gradle.kts | ✅ |
| Dependency | composeApp/build.gradle.kts | ✅ |
| DI init | initKoin.kt | ✅ |
| Navigation | BaseAppNavHost.kt | ✅ |
| Bottom-bar tab (optional) | App.kt + navigation/TopLevelDestination.kt | ✅ |

## State Management

### UiModel Structure
```kotlin
// presentation/TodayUiModel.kt
data class TodayUiModel(
    val dataState: UiState<TodayDto> = UiState.Uninitialized,
)
```

### State Transitions
- **Uninitialized → Loading**: `TodayViewModel` init block calls `getToday()`, sets `dataState = UiState.Loading`.
- **Loading → Success**: `TodayRepository.getToday()` returns `Either.Success(TodayDto)` → `dataState = UiState.Success(dto)`.
- **Loading → Failed**: any of `/get/games`, `/get/teams`, `/get/stadiums` returns `Either.Failure` → `dataState = UiState.Failed(error)`, `AppErrorState` shown with `today_error_title`/`today_error_message`.
- **Failed → Loading**: user taps retry → `TodayViewModel.retry()` re-invokes `getToday()`, `dataState = UiState.Loading`.

## Navigation

- **Route:** `thisissadeghi.kickoff.today.presentation.navigation.TodayRoute` (`@Serializable object`)
- **Entry:** `today` is the `startDestination` of `BaseAppNavHost` — `XNavHost(startDestination = TodayRoute) { today() }`
- **Callbacks:** `TodayScreen(viewModel = koinViewModel(), onSettingsClick, onMatchesClick, onGroupsClick, onTeamsClick)` — `onSettingsClick` pushes `SettingsRoute`; `onMatchesClick`/`onGroupsClick`/`onTeamsClick` switch the bottom-nav tab to `MatchesRoute`/`GroupsRoute`/`TeamsRoute` (wired in `BaseAppNavHost` via a private `navigateToTab` extension mirroring the bottom-nav tab-switch pattern). `onMatchClick`, `onTeamClick`, `onViewAllMatches`, `onViewAllUpcoming`, `onBracketClick` remain no-ops for this iteration
- **Bottom nav:** 4 `TopLevelDestination` entries — `TODAY` (route `TodayRoute`, icon `calendar_today_fill`, selected by default), `MATCHES` (route `TodayRoute`, icon `sports_score`), `GROUPS` (route `TodayRoute`, icon `grid_view`, placeholder), `TEAMS` (route `TodayRoute`, icon `groups`, placeholder)
