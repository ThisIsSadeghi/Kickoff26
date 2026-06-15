# Teams Specification

## Metadata
| Field | Value |
|-------|-------|
| Version | 1.0.4 |
| Status | Active |
| Created | 2026-06-14 |
| Updated | 2026-06-15 |

## Purpose
Teams is the 4th top-level (bottom-bar) screen. It lists every World Cup 2026 team grouped by group letter (A–L), each with flag, name, code, and a favorite toggle. Users can filter the list by group via a horizontal chip row and switch to a favorites-only view via the top-bar star toggle. Favorite state is shared with the `today` feature's "Following" section through the common `FavoriteTeamsRepository`.

## Goals
- Surface every tournament team, organized by group, with flag imagery.
- Let users mark/unmark favorite teams, sharing favorite state with the `today` feature's "Following" section.
- Provide group-letter filtering (All, A–L) and a favorites-only view.
- Wire Teams as the 4th bottom-bar tab, completing the nav bar (Today / Matches / Groups / Teams).

## Non-Goals
- No team detail screen (tapping a card does nothing beyond the favorite star — out of scope).
- No new favorites storage — reuses existing `core/common` `FavoriteTeamsRepository` singleton (already backs `today`'s "Following" section).

## Background & Rationale
The design pipeline (`/ui-designer`) already produced an approved blueprint for Teams (success + empty states), and the app shell (`App.kt`/`TopLevelDestination.kt`) already had a TEAMS tab slot pointing at a `TodayRoute` placeholder. This feature implements the real screen and closes that placeholder gap, completing the 4-tab bottom nav.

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
| Group-letter derivation | Derive each team's group letter dynamically from `/get/games` (`type == "group"`, `group` field), same as `GroupsRepositoryImpl` | Hardcode a static team→group map | Stays in sync with the existing `games`/`teams` data already proven in `groups`/`today`; no duplicated static data |
| Favorites storage | Reuse existing `thisissadeghi.kickoff.common.favorites.FavoriteTeamsRepository` singleton (constructor-injected, already in `commonModule`) | New feature-local favorites store | Favorite state must be shared with `today`'s "Following" section; `:core:common` is a shared dependency, not a feature dependency, so "features never depend on other features" doesn't apply |
| Favorite toggle UI update | `TeamsRepositoryImpl` caches `teams`/`games` (like `GroupsRepositoryImpl`); `toggleFavorite(code)` flips the shared favorite set and synchronously rebuilds `TeamsDto` from cache — no network refetch | Re-call `getTeams()` (full refetch) on every toggle | Instant star feedback; avoids redundant API calls for a purely local state change |
| Filter chip styling | Custom `TeamsFilterChip`/`TeamsFilterRow` pill (`XText` + `clip` + `background` + `clickable`), per blueprint | `XFilterChip` | `XFilterChip`'s default selected/unselected colors diverge from the design's `primary`/`onPrimary` (active) vs `surfaceVariant`/`onSurfaceVariant`+`outlineVariant` (inactive) — same reasoning as `groups`' `GroupTabChip` |
| Bottom-nav tab | Rebind existing `TopLevelDestination.TEAMS` placeholder to the new `TeamsRoute`; swap chrome icon `groups`↔`groups_fill` on selection | Add a brand-new tab slot | The TEAMS tab + `XNavigationBar` entry already existed as app-shell chrome (Case B) — only the route + active icon needed fixing |

## Last Updated
- 2026-06-15 - Add Persian (fa) locale support: create values-fa/strings.xml sibling with Persian translations for all 9 user-facing strings (teams_title, cd_favorites_filter, …, error_message). Bilingual (English/Persian) i18n now complete.
- 2026-06-15 - Fix JSON parse crash on `/get/games`: `GameItem.homeScore`/`awayScore` now default `""`; align TeamsTopBar to groups baseline (no border, spacing 16.dp, Bold title), remove search icon
- 2026-06-14 - Generated from completed implementation (Group 3: Integration)
- 2026-06-14 - Fixed `TeamCard` badge/star corner positioning: moved the 16dp content padding from the outer Box to the inner Column (flag+text), so the group-letter badge (top-left) and favorite star (top-right) sit at the card's 8dp corner inset matching Stitch `top-2 left-2`/`top-2 right-2`, instead of a 24dp inset that put them fully on top of the flag image.

## Requirements

### Requirement: Browse teams by group
The system SHALL fetch all tournament teams and group-stage games, group teams under their group letter (A–L), and render each group's teams in a two-column grid.

#### Scenario: Teams data loads successfully
- GIVEN the user navigates to the Teams tab
- WHEN `getTeams()` completes successfully
- THEN all group sections (A–L) with team cards MUST be displayed
- AND `dataState` MUST transition `Loading` → `Success`

#### Scenario: Teams handles network errors
- GIVEN the user is on the Teams screen
- WHEN `getTeams()` returns `Either.Failure`
- THEN `AppErrorState` MUST be displayed with `error_title`/`error_message`
- AND tapping retry MUST call `TeamsViewModel.retry()` and re-attempt `getTeams()`

### Requirement: Group filter
The system SHALL let the user scope visible groups via a horizontal chip row (All, A–L).

#### Scenario: Group filter narrows visible sections
- GIVEN teams are loaded (Success)
- WHEN the user taps the "B" chip
- THEN only the Group B section MUST be visible

### Requirement: Favorite toggle (instant, cache-based)
The system SHALL let the user favorite/unfavorite a team from its card, updating instantly without a network refetch, and SHALL share favorite state with `today`'s "Following" section via `FavoriteTeamsRepository`.

#### Scenario: Favoriting a team updates instantly
- GIVEN the Teams screen is in `Success` state
- WHEN the user taps an unfavorited team card's star
- THEN that card's star MUST switch to `star_fill`/filled immediately
- AND no `Loading` state MUST be shown (cache-based rebuild, not a refetch)

### Requirement: Favorites-only view
The system SHALL let the user toggle a favorites-only view via the top-bar star; if no team is favorited, an empty state SHALL explain how to add favorites.

#### Scenario: Favorites-only with favorites
- GIVEN at least one team is favorited
- WHEN the user taps the top-bar favorites toggle
- THEN only groups containing a favorited team MUST show, each filtered to favorited teams only

#### Scenario: Favorites-only, none favorited
- GIVEN no team is favorited
- WHEN the user taps the top-bar favorites toggle
- THEN `EmptyContent` MUST be displayed with `empty_teams_title`/`empty_teams_subtitle`
- AND the unfilled `star` icon MUST render at 60dp, `onSurfaceVariant@40%`

### Requirement: Bottom-bar navigation (4th tab)
The system SHALL register Teams as the 4th bottom-bar destination (`TopLevelDestination.TEAMS`), navigating to `TeamsRoute` and swapping the tab icon between `groups` (inactive) and `groups_fill` (active).

#### Scenario: Teams bottom-bar navigation works correctly
- GIVEN the app is showing any top-level tab
- WHEN the user taps the "Teams" tab
- THEN the app MUST navigate to `TeamsRoute`
- AND the TEAMS tab icon MUST render `groups_fill` while selected and `groups` otherwise

## Architecture

### Package Structure
```
feature/teams/src/commonMain/kotlin/thisissadeghi/kickoff/teams/
├── data/
│   ├── model/
│   │   ├── TeamsItems.kt   # GameItem, TeamItem (@Serializable, raw API shapes)
│   │   └── TeamsDtos.kt    # TeamsDto, TeamGroupDto, TeamDto
│   ├── remote/
│   │   └── TeamsResources.kt   # GamesResource "/get/games", TeamsResource "/get/teams"
│   ├── datasource/
│   │   ├── TeamsRemoteDataSource.kt
│   │   └── TeamsRemoteDataSourceImpl.kt
│   └── repository/
│       ├── TeamsRepository.kt
│       └── TeamsRepositoryImpl.kt
├── presentation/
│   ├── TeamsViewModel.kt
│   ├── TeamsUiModel.kt
│   ├── ui/
│   │   ├── TeamsScreen.kt    # TeamsScreen, TeamsScreenRoot, private EmptyContent
│   │   └── components/
│   │       ├── TeamsTopBar.kt
│   │       ├── TeamsFilterRow.kt   # + private TeamsFilterChip
│   │       ├── TeamsContent.kt
│   │       ├── GroupSectionHeader.kt
│   │       └── TeamCard.kt
│   └── navigation/
│       └── TeamsNavigation.kt   # TeamsRoute, NavGraphBuilder.teams()
└── di/
    └── TeamsModules.kt   # teamsModule
```

### Data Flow
```
ApiClient → TeamsResources (GamesResource "/get/games", TeamsResource "/get/teams")
  → TeamsRemoteDataSource.getGames()/getTeams() → Either<List<GameItem>> / Either<List<TeamItem>>
  → TeamsRepositoryImpl (caches both lists; builds TeamsDto by grouping teams under each
     group-stage game's `group` letter A–L; isFavorite from FavoriteTeamsRepository.favoriteTeamCodes)
  → Either<TeamsDto>
  → TeamsViewModel → UiState<TeamsDto> on TeamsUiModel.dataState
  → TeamsScreenRoot → TeamsContent / EmptyContent
```

`toggleFavorite(code)`: `TeamsRepositoryImpl` calls `favoriteTeamsRepository.toggleFavorite(code)`, then rebuilds `TeamsDto` synchronously from the cached teams/games + refreshed favorite set, returning `Either<TeamsDto>` (no suspend network call). If the cache is empty (toggle before first load), returns `Either.Failure(ErrorModel.Resource(Res.string.error_message))`.

### Key Classes
| Class | Purpose | Location |
|-------|---------|----------|
| TeamsRemoteDataSource | API operations interface (`getGames()`, `getTeams()`) | data/datasource/ |
| TeamsRemoteDataSourceImpl | Ktor-backed implementation via `ApiClient` | data/datasource/ |
| TeamsRepository | Data coordination interface (`getTeams()`, `toggleFavorite(code)`) | data/repository/ |
| TeamsRepositoryImpl | Caches teams+games, derives group letters, merges favorites, returns `Either<TeamsDto>` | data/repository/ |
| TeamsViewModel | State management — `loadTeams`/`retry`, `onFilterSelected`, `onFavoritesToggle`, `onFavoriteToggle(code)` | presentation/ |
| TeamsScreen / TeamsScreenRoot | UI composition (`XScreen` + `TeamsTopBar`, state routing) | presentation/ui/ |

### Data Models
```kotlin
// data/model/TeamsItems.kt — raw API shapes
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
)

@Serializable
data class TeamItem(
    val id: String,
    @SerialName("name_en") val nameEn: String,
    val flag: String,
    @SerialName("fifa_code") val fifaCode: String,
)

// data/model/TeamsDtos.kt — DTOs surfaced via Either<TeamsDto> / UiState<TeamsDto> (Rule 11)
data class TeamsDto(
    val groups: ImmutableList<TeamGroupDto>,
)

data class TeamGroupDto(
    val letter: String,
    val teams: ImmutableList<TeamDto>,
)

data class TeamDto(
    val code: String,
    val name: String,
    val flagUrl: String,
    val isFavorite: Boolean = false,
)
```

## Integration Points

| Point | File | Status |
|-------|------|--------|
| Module include | settings.gradle.kts | ✅ (already present from data-layer pass) |
| Dependency | composeApp/build.gradle.kts | ✅ |
| DI init | initKoin.kt | ✅ |
| Navigation | BaseAppNavHost.kt | ✅ |
| Bottom-bar tab (optional) | App.kt + TopLevelDestination.kt | ✅ — 4th tab (TEAMS → TeamsRoute, `groups`/`groups_fill` icon swap) |

### Shared Dependency
`TeamsRepositoryImpl` injects `FavoriteTeamsRepository` (from `thisissadeghi.kickoff.common.favorites`, bound as a singleton in `commonModule.favoritesModule`). `teamsModule` does **not** rebind it — Koin resolves it automatically. Favorite state set/cleared here is visible to `today`'s "Following" section and vice versa.

## State Management

### UiModel Structure
```kotlin
data class TeamsUiModel(
    val selectedFilter: String = "All",
    val favoritesOnly: Boolean = false,
    val dataState: UiState<TeamsDto> = UiState.Uninitialized,
)
```

### State Transitions
- `Uninitialized`/`Loading` → `AppLoadingState()`
- `Failed` → `AppErrorState(error_title, error_message, onRetry = ::retry)`
- `Success` with `favoritesOnly == true` and no favorited team across all groups → private `EmptyContent` (60dp `star` icon @ `onSurfaceVariant 40%`, `empty_teams_title`/`empty_teams_subtitle`)
- `Success` otherwise → `TeamsContent(data, selectedFilter, favoritesOnly, onFilterSelected, onFavoriteToggle)` — group sections (filtered by `selectedFilter`/`favoritesOnly`), each with `GroupSectionHeader` + 2-column `TeamCard` grid
- `onFilterSelected(letter)` → `setState { copy(selectedFilter = letter) }`
- `onFavoritesToggle()` → `setState { copy(favoritesOnly = !favoritesOnly) }`
- `onFavoriteToggle(code)` → `repository.toggleFavorite(code)` → `Either.Success` rebuilds `dataState = UiState.Success(newDto)` synchronously (no loading flicker); `Either.Failure` → `dataState = UiState.Failed(error)`

## Navigation

- **Route:** `thisissadeghi.kickoff.teams.presentation.navigation.TeamsRoute` (`@Serializable object`)
- **Entry:** `navController.navigate(TeamsRoute)` — 4th bottom-bar tab (`TopLevelDestination.TEAMS`), positioned after Groups
- **Exit:** n/a — top-level destination, no back-stack pop
- **Callbacks:** none (`TeamsScreen(viewModel: TeamsViewModel = koinViewModel())` — top-level tab screens take no navigation callbacks, mirroring `today`/`matches`/`groups`)

## Design Source
- Blueprint: `.claude/docs/teams/designs/teams_blueprint.md` (success + empty states)
- Icons: `star`/`star_fill` (`:core:designsystem`, shared), `star_outline` (`feature/teams`), `groups_fill` (`composeApp`, active TEAMS tab icon)
- Motion: none (static design per `teams.md` Motion Audit)
- `stitch-project.json.features.teams.blueprintConsumed`: `false` → `true` (this pass)
