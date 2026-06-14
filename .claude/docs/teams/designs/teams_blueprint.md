# Teams Screen — Compose Implementation Blueprint

**Stitch Project**: 18114147449396774731 (shared)
**Screen ID (success)**: e192f425368242238cc1640550f5cb83
**Screen ID (empty)**: 886e4d19a36f478eb1641df23d28c3e3
**Feature**: teams
**Package prefix**: thisissadeghi.kickoff
**Generated**: 2026-06-14

## Pre-Implementation Contract

### Missing M3 Roles

None — all 14 roles used by this design (`background`, `surface`, `surfaceContainer`, `surfaceVariant`, `onSurface`, `onSurfaceVariant`, `primary`, `onPrimary`, `primaryContainer`, `onPrimaryContainer`, `secondary`, `secondaryContainer`, `onSecondaryContainer`, `outlineVariant`) are already defined in `XLightColors`/`XDarkColors`. See `teams.md` Color Audit.

### Typography Updates Required

None — Public Sans matches the current `XFontFamily()`. Per-node `.copy(...)` overrides only (see Typography Scale below), same precedent as `today`/`matches`/`groups`.

### Component Overrides

| Component | Design value | Compose override |
|-----------|--------------|-------------------|
| Team card | `rounded-xl` (24dp) | `Modifier.clip(RoundedCornerShape(24.dp))` |
| Flag image | `rounded-lg` (16dp) + `shadow-md` (~4dp) | `Modifier.shadow(4.dp, RoundedCornerShape(16.dp)).clip(RoundedCornerShape(16.dp))` |
| Group-letter badge | `rounded-full`, `w-6 h-6` (24dp) | `Modifier.size(24.dp).clip(CircleShape)` |
| Card favorite-star icon | `text-lg` (18sp) | `Modifier.size(18.dp)` on `XIcon` (no size default) |
| Card favorite-star (unfavorited) | `text-on-surface-variant/40` | `MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)` |
| Empty-state icon | `text-6xl` (60sp), `opacity-40` | `Modifier.size(60.dp)`, `onSurfaceVariant.copy(alpha = 0.4f)` |
| Empty-state subtitle | `opacity-40` | `onSurfaceVariant.copy(alpha = 0.4f)` |
| `TeamsTopBar` | `border-b border-outline-variant` | `Modifier.border(BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), RectangleShape)` |
| Inactive filter chip | `border border-outline-variant` | `Modifier.border(BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), CircleShape)` |
| Filter chips (`TeamsFilterChip`) | `rounded-full`, custom active/inactive colors | Custom `XText` + `clip(CircleShape)` pill, **not** `XFilterChip` — see note below |
| `XIconButton` (top-bar search/favorites, card star) | no `bg-*` class | `colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)` (avoids default `surface`-colored circle, per `X_COMPONENTS_CATALOG.md` trap) |

> **Why not `XFilterChip`?** `XFilterChip` defaults to `primaryContainer`/`onPrimaryContainer` (selected) and `surface` (unselected). This design's active "All" chip is `primary`/`onPrimary` and inactive chips are `surfaceVariant`/`onSurfaceVariant` + `outlineVariant` border — both diverge from `XFilterChipDefaults`. Use a custom `TeamsFilterChip` pill (`XText` + `clip` + `background` + `clickable` + `padding`), the same pattern as `groups_blueprint.md`'s `GroupTabChip`.

### Navigation Update Required (App-Shell, Integration Point 5)

Bottom nav chrome (Today / Matches / Groups / **Teams**) is already implemented as app-shell chrome (Case B, `XNavigationBar` in `App.kt`'s `Scaffold.bottomBar`). Two gaps remain, both app-shell-only — no feature code is involved:

1. **Route rebind** — `TopLevelDestination.TEAMS` currently points at the `TodayRoute` placeholder:
   ```kotlin
   // composeApp/src/commonMain/kotlin/thisissadeghi/kickoff/TopLevelDestination.kt
   TEAMS(TodayRoute),   // placeholder
   ```
   Once `TeamsRoute` + `fun NavGraphBuilder.teams(...)` exist (Integration Point 4), rebind:
   ```kotlin
   TEAMS(TeamsRoute),
   ```
   and register `teams()` in `BaseAppNavHost.kt` alongside `today()`/`matches()`.

2. **Active-tab icon swap (`groups_fill`)** — `App.kt`'s current TEAMS icon block always renders the unfilled `groups` icon, regardless of selection:
   ```kotlin
   // composeApp/src/commonMain/kotlin/thisissadeghi/kickoff/App.kt (current, lines ~139-143)
   TopLevelDestination.TEAMS ->
       Icon(
           painter = painterResource(Res.drawable.groups),
           contentDescription = stringResource(Res.string.tab_teams),
       )
   ```
   The design's active "Teams" tab uses the **filled** `groups` icon (`groups_fill`, `font-variation-settings: 'FILL' 1`) inside a `primaryContainer` pill. Add `groups_fill.xml` to **`composeApp/src/commonMain/composeResources/drawable/`** (composeApp's own generated `Res` — this dir already has `groups.xml`, a file distinct from `core/designsystem`'s `groups.xml`) and branch on `selected`:
   ```kotlin
   TopLevelDestination.TEAMS ->
       Icon(
           painter = if (selected) painterResource(Res.drawable.groups_fill) else painterResource(Res.drawable.groups),
           contentDescription = stringResource(Res.string.tab_teams),
       )
   ```
   The `primaryContainer` pill background + `onPrimaryContainer` tint/label for the active tab are already handled by the existing `XNavigationBarItem` selected-color wiring (same as the other 3 tabs).

### Icons Required

**Chrome icons** (`core/designsystem/src/commonMain/composeResources/drawable/`, via `DesignSystemResources.drawable.*`):

| Icon | res_reference | Usage | Status |
|------|---------------|-------|--------|
| `sports_soccer` | `DesignSystemResources.drawable.sports_soccer` | Top-bar wordmark icon (success + empty) | Already present |
| `search` | `DesignSystemResources.drawable.search` | Top-bar search button (success + empty) | Needs download |
| `star` | `DesignSystemResources.drawable.star` | 5 unfavorited card stars (success) + large empty-state icon (empty) | Needs download |
| `star_fill` | `DesignSystemResources.drawable.star_fill` | Canada's favorited card star (success); top-bar favorites-toggle ON state (inferred, see `matches` precedent) | Needs download |

**Domain icons** (`feature/teams/src/commonMain/composeResources/drawable/`, via `Res.drawable.*`):

| Icon | res_reference | Usage | Status |
|------|---------------|-------|--------|
| `star_outline` | `Res.drawable.star_outline` | Top-bar favorites-toggle OFF state (success + empty) | Needs download |

> **Bottom-nav-mockup-only icons** (`calendar_today`, `format_list_bulleted`, `groups`, `groups_fill`): these appear in the Stitch HTML's bottom-nav mockup, not the Teams screen content itself. `calendar_today` (chrome) and `groups` (composeApp-local) are already present on disk. `format_list_bulleted` is the Groups tab's own icon — out of scope for this feature. `groups_fill` is the one real gap, covered by the Navigation Update above (goes into **composeApp's** drawable dir, not `core/designsystem` or `feature/teams`, despite `icons.json` classifying it as `domain`/`feature/teams/...` — that classification is a manifest artifact of the bottom-nav mockup).

### Images Required — all REMOTE

6 team flags, bound via `TeamDto.flagUrl` → `AsyncImage(url = ..., loadingResId = DesignSystemResources.drawable.ds_image_placeholder, contentScale = ContentScale.Crop)`. Each renders full-width, 64dp tall, 16dp corners, ~4dp shadow.

| drawable_name (manifest) | Team | Code | Group |
|---------------------------|------|------|-------|
| `success_hero` | England | ENG | B |
| `success_hero_1` | Canada | CAN | A |
| `success_hero_2` | United States | USA | A |
| `success_hero_3` | Argentina | ARG | C |
| `success_hero_4` | Mexico | MEX | B |
| `success_hero_5` | France | FRA | C |

`drawable_name` values are manifest bookkeeping only — there is nothing to download; repository data supplies `flagUrl` per team at runtime.

## Design Tokens

### Color Roles Used

| Token | Hex (dark) | Compose reference |
|-------|------------|---------------------|
| background | #0A1209 | `MaterialTheme.colorScheme.background` |
| surface | #141E12 | `MaterialTheme.colorScheme.surface` |
| surfaceContainer | #192317 | `MaterialTheme.colorScheme.surfaceContainer` |
| surfaceVariant | #1E3020 | `MaterialTheme.colorScheme.surfaceVariant` |
| onSurface | #E2EEDF | `MaterialTheme.colorScheme.onSurface` |
| onSurfaceVariant | #A5C0A0 | `MaterialTheme.colorScheme.onSurfaceVariant` |
| primary | #86E8AB | `MaterialTheme.colorScheme.primary` |
| onPrimary | #003919 | `MaterialTheme.colorScheme.onPrimary` |
| primaryContainer | #005227 | `MaterialTheme.colorScheme.primaryContainer` |
| onPrimaryContainer | #C8FFD7 | `MaterialTheme.colorScheme.onPrimaryContainer` |
| secondaryContainer | #4C4700 | `MaterialTheme.colorScheme.secondaryContainer` |
| onSecondaryContainer | #FFE264 | `MaterialTheme.colorScheme.onSecondaryContainer` |
| secondary | #FFD700 | `MaterialTheme.colorScheme.secondary` |
| outlineVariant | #2E4A2C | `MaterialTheme.colorScheme.outlineVariant` |

### Typography Scale

| Node (usage) | M3 Role | Override |
|--------------|---------|----------|
| "KICKOFF26" wordmark | `titleLarge` | `.copy(fontWeight = FontWeight.Black, letterSpacing = (-1).sp)` |
| "All" filter chip (active) | `labelLarge` | `.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.35.sp)` |
| "A"–"L" filter chips (inactive) | `labelLarge` | `.copy(letterSpacing = 0.35.sp)` |
| Group header ("GROUP A/B/C") | `labelSmall` | `.copy(fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 2.4.sp)` |
| Group-letter badge ("A"/"B"/"C") | `labelSmall` | `.copy(fontWeight = FontWeight.Bold)` |
| Team name ("Canada", "United States", …) | `bodyMedium` | `.copy(fontWeight = FontWeight.Bold)` |
| Team code ("CAN", "USA", …) | `labelMedium` | `.copy(letterSpacing = 1.2.sp)` |
| "No favorite teams yet" (empty) | `titleMedium` | `.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold)` |
| Empty subtitle ("Tap the star on a team…") | `bodyMedium` | none |
| Bottom-nav label (inactive) | `labelSmall` | `.copy(fontSize = 10.sp, letterSpacing = 0.25.sp)` (chrome-inherited) |
| Bottom-nav label (active "Teams") | `labelSmall` | `.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.25.sp)` (chrome-inherited) |

### Spacing Grid

| Token | Value | Compose |
|-------|-------|---------|
| Screen horizontal margin | 16dp | `contentPadding` horizontal |
| Top app bar height | 64dp | `TeamsTopBar` `Modifier.height(64.dp)` |
| Content top padding (post-topbar) | 16dp | `contentPadding` top |
| Content bottom padding (post-navbar) | 32dp | `contentPadding` bottom |
| Filter row bottom margin | 24dp (`mb-6`) | `Modifier.padding(bottom = 24.dp)` |
| Filter chip gap | 8dp (`gap-2`) | `Arrangement.spacedBy(8.dp)` |
| Filter chip padding | 20dp / 8dp (`px-5 py-2`) | `Modifier.padding(horizontal = 20.dp, vertical = 8.dp)` |
| Group section bottom margin | 40dp (`mb-10`) | trailing `Spacer(Modifier.height(24.dp))` (16dp already covered by last card row's bottom padding) |
| Group header bottom margin | 16dp (`mb-4`) | `Modifier.padding(bottom = 16.dp)` |
| Group header left padding | 4dp (`pl-1`) | `Modifier.padding(start = 4.dp)` |
| Team-card grid gap | 16dp (`gap-4`) | `Arrangement.spacedBy(16.dp)` (row) + `Modifier.padding(bottom = 16.dp)` (row spacing) |
| Team card padding | 16dp (`p-4`) | `Modifier.padding(16.dp)` |
| Team card corner radius | 24dp (`rounded-xl`) | `RoundedCornerShape(24.dp)` |
| Badge/star inset | 8dp (`top-2`/`left-2`/`right-2`) | `Modifier.padding(8.dp)` |
| Badge size | 24dp (`w-6 h-6`) | `Modifier.size(24.dp)` |
| Flag image height | 64dp (`h-16`) | `Modifier.height(64.dp)` |
| Flag image corner radius | 16dp (`rounded-lg`) | `RoundedCornerShape(16.dp)` |
| Flag image bottom margin | 12dp (`mb-3`) | `Modifier.height(12.dp)` spacer |
| Flag image shadow | ~4dp (`shadow-md`) | `Modifier.shadow(4.dp, ...)` |
| Bottom nav height | 80dp | app-shell chrome (already implemented) |

## Component Tree

### Top-Level Structure

```
TeamsScreenRoot
└── XScreen(topBar = { TeamsTopBar(favoritesOnly, onSearchClick, onFavoritesToggle) })
    └── when (uiModel.dataState) {
          Uninitialized, Loading -> AppLoadingState()
          Failed(error)          -> AppErrorState(title, message, onRetry = viewModel::retry)
          Success(data)          ->
              if (uiModel.favoritesOnly && data.groups.flatMap { it.teams }.none { it.isFavorite }) {
                  EmptyContent()
              } else {
                  TeamsContent(
                      data = data,
                      selectedFilter = uiModel.selectedFilter,
                      favoritesOnly = uiModel.favoritesOnly,
                      onFilterSelected = viewModel::onFilterSelected,
                      onFavoriteToggle = viewModel::onFavoriteToggle,
                  )
              }
        }

TeamsContent (LazyColumn)
├── item { TeamsFilterRow(selectedFilter, onFilterSelected) }
└── for each visible group (filtered by selectedFilter, and by isFavorite when favoritesOnly):
    ├── item { GroupSectionHeader(letter) }
    └── items(teams.chunked(2)) { Row { TeamCard × (1 or 2) } }
```

> **`favoritesOnly` behavior**: when on, each group's team list is filtered to `isFavorite == true` and groups left empty are dropped from `TeamsContent` entirely; the filter row (`TeamsFilterRow`) and group headers remain visible as long as at least one group has a favorite. Only when **no** team anywhere is favorited does `TeamsScreenRoot` route to `EmptyContent` (matching the design's "favorites view, simplified chrome" empty state).

Bottom nav (Today / Matches / Groups / **Teams** active) is app-shell chrome (Integration Point 5, Case B `XNavigationBar`) — already implemented; see Navigation Update above for the two remaining gaps.

### `TeamsTopBar`

Adapted from `matches_blueprint.md`'s `MatchesTopBar` — same 64dp custom `Row` w/ bottom border, left = wordmark, right = search + favorites-toggle icon buttons.

```kotlin
@Composable
private fun TeamsTopBar(
    favoritesOnly: Boolean,
    onSearchClick: () -> Unit,
    onFavoritesToggle: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(MaterialTheme.colorScheme.background)
            .border(BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), shape = RectangleShape)
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            XIcon(
                painter = painterResource(DesignSystemResources.drawable.sports_soccer),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp),
            )
            XText(
                text = stringResource(Res.string.teams_title),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black, letterSpacing = (-1).sp),
                color = MaterialTheme.colorScheme.primary,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            XIconButton(
                onClick = onSearchClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            ) {
                XIcon(
                    painter = painterResource(DesignSystemResources.drawable.search),
                    contentDescription = stringResource(Res.string.cd_search),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            XIconButton(
                onClick = onFavoritesToggle,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            ) {
                XIcon(
                    painter = painterResource(
                        if (favoritesOnly) DesignSystemResources.drawable.star_fill else Res.drawable.star_outline,
                    ),
                    contentDescription = stringResource(Res.string.cd_favorites_filter),
                    tint = if (favoritesOnly) {
                        MaterialTheme.colorScheme.secondary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                )
            }
        }
    }
}
```

### `TeamsFilterChip` / `TeamsFilterRow`

Adapted from `groups_blueprint.md`'s `GroupTabChip`/`GroupTabRow` — pill via `XText` + `clip` + `background` + `clickable` + `padding` (not `XFilterChip`, see Component Overrides note).

```kotlin
private val TEAM_GROUP_FILTERS = persistentListOf("All", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L")

@Composable
private fun TeamsFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    XText(
        text = label,
        style = MaterialTheme.typography.labelLarge.copy(
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            letterSpacing = 0.35.sp,
        ),
        color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .clip(CircleShape)
            .then(
                if (selected) {
                    Modifier.background(MaterialTheme.colorScheme.primary)
                } else {
                    Modifier
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .border(BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), CircleShape)
                },
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 8.dp),
    )
}

@Composable
private fun TeamsFilterRow(
    selected: String,
    onSelected: (String) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        TEAM_GROUP_FILTERS.forEach { filter ->
            TeamsFilterChip(
                label = if (filter == "All") stringResource(Res.string.filter_all) else filter,
                selected = filter == selected,
                onClick = { onSelected(filter) },
            )
        }
    }
}
```

### `TeamsContent`

```kotlin
@Composable
fun TeamsContent(
    data: TeamsDto,
    selectedFilter: String,
    favoritesOnly: Boolean,
    onFilterSelected: (String) -> Unit,
    onFavoriteToggle: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val visibleGroups = data.groups
        .map { group -> if (favoritesOnly) group.copy(teams = group.teams.filter { it.isFavorite }.toImmutableList()) else group }
        .filter { it.teams.isNotEmpty() && (selectedFilter == "All" || it.letter == selectedFilter) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 32.dp),
    ) {
        item {
            TeamsFilterRow(selected = selectedFilter, onSelected = onFilterSelected)
        }
        visibleGroups.forEach { group ->
            item {
                GroupSectionHeader(letter = group.letter, modifier = Modifier.padding(bottom = 16.dp))
            }
            items(group.teams.chunked(2)) { row ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    row.forEach { team ->
                        TeamCard(
                            team = team,
                            groupLetter = group.letter,
                            onFavoriteToggle = onFavoriteToggle,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    if (row.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
```

### `GroupSectionHeader`

```kotlin
@Composable
private fun GroupSectionHeader(letter: String, modifier: Modifier = Modifier) {
    XText(
        text = stringResource(Res.string.group_section_template, letter),
        style = MaterialTheme.typography.labelSmall.copy(
            fontSize = 12.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 2.4.sp,
        ),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(start = 4.dp),
    )
}
```

### `TeamCard`

```kotlin
@Composable
private fun TeamCard(
    team: TeamDto,
    groupLetter: String,
    onFavoriteToggle: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(16.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AsyncImage(
                url = team.flagUrl,
                loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
                contentDescription = team.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .shadow(4.dp, RoundedCornerShape(16.dp))
                    .clip(RoundedCornerShape(16.dp)),
            )
            Spacer(modifier = Modifier.height(12.dp))
            XText(
                text = team.name,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
            )
            XText(
                text = team.code,
                style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.2.sp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(8.dp)
                .size(24.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            XText(
                text = groupLetter,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
        }
        XIconButton(
            onClick = { onFavoriteToggle(team.code) },
            modifier = Modifier.align(Alignment.TopEnd).padding(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        ) {
            XIcon(
                painter = painterResource(
                    if (team.isFavorite) DesignSystemResources.drawable.star_fill else DesignSystemResources.drawable.star,
                ),
                contentDescription = stringResource(Res.string.cd_favorite_star),
                tint = if (team.isFavorite) {
                    MaterialTheme.colorScheme.secondary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                },
                modifier = Modifier.size(18.dp),
            )
        }
    }
}
```

### `EmptyContent`

```kotlin
@Composable
private fun EmptyContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        XIcon(
            painter = painterResource(DesignSystemResources.drawable.star),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
            modifier = Modifier.size(60.dp),
        )
        XText(
            text = stringResource(Res.string.empty_teams_title),
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 16.dp),
        )
        XText(
            text = stringResource(Res.string.empty_teams_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
            modifier = Modifier.padding(top = 8.dp),
            textAlign = TextAlign.Center,
        )
    }
}
```

## UiModel

```kotlin
data class TeamsUiModel(
    val selectedFilter: String = "All",
    val favoritesOnly: Boolean = false,
    val dataState: UiState<TeamsDto> = UiState.Uninitialized,
)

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

> `TeamDto` mirrors `groups_blueprint.md`'s `TeamDto(code, name, flagUrl)` shape plus `isFavorite`. Duplicated per-feature — features never depend on other features.

## String Inventory

| Key | Default English | Where used | Notes |
|-----|------------------|------------|-------|
| `teams_title` | KICKOFF26 | `TeamsTopBar` wordmark | feature-local wordmark, same pattern as `matches_title`/`groups_title` |
| `cd_search` | Search | `TeamsTopBar` search button content description | |
| `cd_favorites_filter` | Favorites filter | `TeamsTopBar` favorites-toggle content description | |
| `cd_favorite_star` | Favorite | `TeamCard` star toggle content description | |
| `filter_all` | All | `TeamsFilterChip` "All" label | |
| `group_section_template` | GROUP %1$s | `GroupSectionHeader` | format arg = group letter |
| `empty_teams_title` | No favorite teams yet | `EmptyContent` title | |
| `empty_teams_subtitle` | Tap the star on a team to add it to your favorites | `EmptyContent` subtitle | |
| `error_title` | Something went wrong | `AppErrorState` title (Failed) | groups/matches precedent |
| `error_message` | We couldn't load the teams. Please try again. | `AppErrorState` message (Failed) | groups/matches precedent |

Team names, codes, and group letters are repository-supplied data — excluded per Rule 12.

## Motion

Skipped — `teams.md` Motion Audit: static design, no motion to implement. Dropped: `hover:opacity-80`/`active:scale-95` (top-bar buttons), `hover:bg-surface-variant/50`/`active:scale-95` (bottom-nav items).

## Loading State

`UiState.Loading` (and `Uninitialized`) → `AppLoadingState()` from `thisissadeghi.kickoff.designsystem.app`. Shared screenshot: `.claude/docs/_shared/designs/loading.png`.

## Failed State

`UiState.Failed` → `AppErrorState(title = stringResource(Res.string.error_title), message = stringResource(Res.string.error_message), onRetry = viewModel::retry)` from `thisissadeghi.kickoff.designsystem.app`. Shared screenshot: `.claude/docs/_shared/designs/failed.png`.

## Empty State

Present (`teams.md` states.empty: true) — `EmptyContent()`, routed from `TeamsScreenRoot` when `favoritesOnly == true` and no team is favorited. Screenshot: `designs/teams_empty.png`.

## Post-Implementation Checklist

- [ ] Download `search`, `star`, `star_fill` into `core/designsystem/src/commonMain/composeResources/drawable/` and extend `DesignSystemResources.kt`
- [ ] Download `star_outline` into `feature/teams/src/commonMain/composeResources/drawable/`
- [ ] Download `groups_fill` into `composeApp/src/commonMain/composeResources/drawable/`
- [ ] Wire 6× `AsyncImage(url = team.flagUrl, ...)` with `ds_image_placeholder` loading state
- [ ] Resolve Navigation Update: rebind `TopLevelDestination.TEAMS` to `TeamsRoute`, register `teams()` in `BaseAppNavHost`, branch `App.kt`'s TEAMS icon on `selected` (`groups`/`groups_fill`)
- [ ] Verify `TeamsTopBar`: 64dp height, bottom border (`outlineVariant`), wordmark `titleLarge` Black/-1sp tracking in `primary`, search icon `onSurfaceVariant`, favorites-toggle swaps `star_outline`↔`star_fill` and `onSurfaceVariant`↔`secondary`
- [ ] Verify `TeamsFilterChip`: "All" = `primary`/`onPrimary` filled pill bold; "A"–"L" = `surfaceVariant`/`onSurfaceVariant` + `outlineVariant` border, medium weight
- [ ] Verify `TeamCard`: 24dp corners, `surfaceContainer` bg, group-letter badge (`secondaryContainer`/`onSecondaryContainer`, 24dp circle), flag `AsyncImage` 64dp/16dp-corner/4dp-shadow
- [ ] Verify card star: Canada = `star_fill`/`secondary`; other 5 = `star`/`onSurfaceVariant@40%`; all 18dp
- [ ] Verify `EmptyContent` icon is unfilled `star` (not `star_outline`), 60dp, `onSurfaceVariant@40%`
- [ ] Verify all `XIconButton`s pass `colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)`
- [ ] Verify no `Icons.Default.*` / `androidx.compose.material.icons` imports — all icons via `painterResource`
- [ ] Run `./gradlew :feature:teams:assembleAndroidMain` and `:feature:teams:ktlintFormat`
