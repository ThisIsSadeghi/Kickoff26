# Groups Screen — Compose Implementation Blueprint

**Stitch Project**: 18114147449396774731
**Screen ID (success)**: 252856dad28043efb6f17c12f24303f4
**Feature**: `groups`
**Package prefix**: `thisissadeghi.kickoff`
**Generated**: 2026-06-14

---

## Pre-Implementation Contract

### Missing M3 Roles

None — all 13 roles used (`background`, `surface`, `surfaceVariant`, `onSurface`, `onSurfaceVariant`, `primary`, `onPrimary`, `primaryContainer`, `onPrimaryContainer`, `outlineVariant`, `error`, `onError`, `tertiary`) already exist in `XDarkColors`/`XLightColors` with matching hex values. Full audit: `groups.md` Color Audit.

### Typography Updates Required

None. Public Sans is already the app-global theme font (`XFontFamily()` in `XTheme.kt` ships `public_sans_regular/medium/bold`). This screen needs only per-node `.copy(...)` overrides — see Typography Scale below (full per-node table: `groups.md` Typography Audit).

### Component Overrides

| Component | Design value | Compose |
|-----------|--------------|---------|
| Standings table card corner radius | 24dp (`rounded-xl`) | `RoundedCornerShape(24.dp)` — override |
| Fixture card corner radius | 24dp (`rounded-xl`) | `RoundedCornerShape(24.dp)` — override |
| Group tab pill corner radius | 24dp (`rounded-xl`) | `RoundedCornerShape(24.dp)` — override |
| Score pill / kickoff-time pill corner radius | 16dp (`rounded-lg`) | `RoundedCornerShape(16.dp)` — override |
| LIVE badge shape | `rounded-full` | `CircleShape` |
| Flag-square placeholder corner radius | `rounded-sm` | `RoundedCornerShape(4.dp)` — override |
| Standings header bar bg | `primaryContainer` @ 10% | `MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)` |
| Standings column-header row bg | `surfaceVariant` @ 30% | `MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)` |
| Standings card border | `outlineVariant` @ 20% | `MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f)` |
| Standings row divider | `outlineVariant` @ 10% | `MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.1f)` |
| Rank-1 row tint (MEX) | `primaryContainer` @ 20% | `.copy(alpha = 0.2f)` |
| Rank-2 row tint (BRA) | `primaryContainer` @ 10% | `.copy(alpha = 0.1f)` |
| Rank-1/2 row accent stripe | 4dp `primary` left edge | `Modifier.width(4.dp).fillMaxHeight().background(primary)`, absolutely aligned `CenterStart` |
| GD cell (negative value) | `error` | `MaterialTheme.colorScheme.error` |
| LIVE fixture card border | 2dp `primary` @ 20% | `Modifier.border(2.dp, primary.copy(alpha = 0.2f), shape)` |
| FINISHED / UPCOMING fixture card border | 1dp `outlineVariant` @ 30% | `.copy(alpha = 0.3f)` |
| LIVE score pill bg / border | `primaryContainer` @ 30% / `primary` @ 20% | `.copy(alpha = 0.3f)` / `.copy(alpha = 0.2f)` |
| FINISHED score pill bg / border | `background` @ 50% / `outlineVariant` @ 20% | `.copy(alpha = 0.5f)` / `.copy(alpha = 0.2f)` |
| UPCOMING kickoff pill bg / border | `background` @ 80% / `outlineVariant` @ 20% | `.copy(alpha = 0.8f)` / `.copy(alpha = 0.2f)` |
| LIVE badge bg / text+dot | `error` (solid) / `onError` | `MaterialTheme.colorScheme.error` / `.onError` — **not** `errorContainer@0.2f` (that's `matches`' pattern; this design uses solid `error`, per Color Audit) |

### Navigation Update Required (App-Shell, Integration Point 5)

**Already fully implemented** — unlike `matches`/`today`, no nav-bar redesign needed for this screen:

- `TopLevelDestination` (`composeApp/.../TopLevelDestination.kt`) is already a 4-entry enum: `TODAY(TodayRoute), MATCHES(MatchesRoute), GROUPS(TodayRoute), TEAMS(TodayRoute)`.
- `App.kt`'s `XNavigationBar` already renders all 4 tabs with the correct icon (`grid_view` for Groups, active = `primaryContainer` pill + `onPrimaryContainer` icon/label), label (`tab_groups`), corner radius (`RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)`), and insets (`NavigationBarDefaults.windowInsets`, Case B shell).

**Action for the implementation skill**: once `GroupsRoute` + `fun NavGraphBuilder.groups(...)` exist (Integration Point 4), rebind line 11 of `TopLevelDestination.kt`:
```kotlin
GROUPS(TodayRoute),   // →
GROUPS(GroupsRoute),
```
No other `App.kt` change required.

### Icons Required

**Chrome icons** (cross-feature, `core/designsystem/src/commonMain/composeResources/drawable/`, `DesignSystemResources.drawable.*`):

| `name` | `res_reference` | Usage | Status |
|--------|-----------------|-------|--------|
| `grid_view` | `DesignSystemResources.drawable.grid_view` | Top app bar leading icon | already present |
| `calendar_today` | `DesignSystemResources.drawable.calendar_today` | Upcoming-fixture card trailing icon | already present |
| `search` | `DesignSystemResources.drawable.search` | Top app bar trailing icon | **needs download** |

**Domain icons** (feature-local, `feature/groups/src/commonMain/composeResources/drawable/`, `Res.drawable.*`):

| `name` | `res_reference` | Usage | Status |
|--------|-----------------|-------|--------|
| `stadium` | `Res.drawable.stadium` | LIVE-fixture card trailing icon | needs download |
| `chevron_right` | `Res.drawable.chevron_right` | FINISHED-fixture card trailing icon (tappable → match detail) | needs download |

> `icons.json` also lists `groups`, `sports_soccer`, `shield` as design occurrences — these only appear in Stitch's **bottom-nav mockup** section of `stitch_success.html`, which is app-shell chrome **already implemented** in `App.kt` with its own icon choices (`groups`→Teams tab, `sports_score`/`sports_score_fill`→Matches tab). Do **not** re-materialize these for the `groups` feature's own content.

### Images Required — all REMOTE (`AsyncImage`, user-confirmed)

4 team-flag images (MEX/BRA/CRO/GHA), `delivery: remote`, `delivery_locked: true`, `placeholder_ref: DesignSystemResources.drawable.ds_image_placeholder`, bound via `TeamDto.flagUrl`. Single display size: 20dp square (`rounded-sm`, `RoundedCornerShape(4.dp)`), in the standings table only — fixture cards show team codes as text, no flags.

| Team | Used in |
|------|---------|
| Mexico (MEX) | Standings row 1, fixture cards (FT vs BRA, upcoming vs GHA) — text code only in fixtures |
| Brazil (BRA) | Standings row 2, fixture card (FT vs MEX) — text code only |
| Croatia (CRO) | Standings row 3, fixture card (LIVE vs GHA) — text code only |
| Ghana (GHA) | Standings row 4, fixture cards (LIVE vs CRO, upcoming vs MEX) — text code only |

No download — `AsyncImage(url = team.flagUrl, ...)` with `placeholder_ref` fallback per `images.json`.

---

## Design Tokens

### Color Roles Used

| Token | Hex | Compose reference |
|-------|-----|--------------------|
| background | #0A1209 | `MaterialTheme.colorScheme.background` |
| surface | #141E12 | `MaterialTheme.colorScheme.surface` |
| surfaceVariant | #1E3020 | `MaterialTheme.colorScheme.surfaceVariant` |
| onSurface | #E2EEDF | `MaterialTheme.colorScheme.onSurface` |
| onSurfaceVariant | #A5C0A0 | `MaterialTheme.colorScheme.onSurfaceVariant` |
| primary | #86E8AB | `MaterialTheme.colorScheme.primary` |
| onPrimary | #003919 | `MaterialTheme.colorScheme.onPrimary` |
| primaryContainer | #005227 | `MaterialTheme.colorScheme.primaryContainer` |
| onPrimaryContainer | #C8FFD7 | `MaterialTheme.colorScheme.onPrimaryContainer` |
| outlineVariant | #2E4A2C | `MaterialTheme.colorScheme.outlineVariant` |
| error | #FFB4AB | `MaterialTheme.colorScheme.error` |
| onError | #690005 | `MaterialTheme.colorScheme.onError` |
| tertiary | #4FC3F7 | `MaterialTheme.colorScheme.tertiary` |

### Typography Scale

| Node | M3 Role | Override |
|------|---------|----------|
| "GROUPS" title | titleLarge | `.copy(fontWeight = FontWeight.Bold)` |
| Group tab pill (active) | labelLarge | `.copy(fontWeight = FontWeight.Bold)` |
| Group tab pill (inactive) | labelLarge | `.copy(fontWeight = FontWeight.SemiBold)` |
| "Standings: Group A" header | titleMedium | `.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.025.em)` |
| Standings column-header row | labelSmall | `.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.05).em)` |
| Standings team code | bodyMedium | `.copy(fontWeight = FontWeight.Bold)` |
| Standings numeric cell (MP/W/D/L/GF/GA/GD) | bodyMedium | none |
| Standings PTS cell | bodyMedium | `.copy(fontWeight = FontWeight.Bold)` |
| "Group fixtures" header | titleLarge | `.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold)` |
| Fixture card team code | titleMedium | `.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold)` |
| LIVE badge text ("Live 54'") | labelSmall | `.copy(fontSize = 8.sp, fontWeight = FontWeight.Black)` |
| Score digit | headlineSmall | `.copy(fontWeight = FontWeight.ExtraBold)` |
| Live score separator "-" | labelLarge | `.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.1.em)` |
| "FT" label | labelLarge | `.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold)` |
| "June 24" date label | labelLarge | `.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold)` |
| "18:00" kickoff-time pill | titleLarge | `.copy(fontSize = 20.sp, fontWeight = FontWeight.Black, letterSpacing = (-0.05).em)` |

Full per-node detail: `groups.md` Typography Audit. (Bottom-nav label override is app-shell chrome, already implemented.)

### Spacing Grid

| Token | Value | Compose |
|-------|-------|---------|
| Screen horizontal margin | 16dp | `Modifier.padding(horizontal = 16.dp)` |
| Top app bar height | 64dp | `Modifier.height(64.dp)` |
| Group-tab-row vertical padding | 12dp | `Modifier.padding(vertical = 12.dp)` |
| Group-tab gap | 8dp | `Arrangement.spacedBy(8.dp)` |
| Group-tab pill padding | 20dp horizontal / 8dp vertical | `Modifier.padding(horizontal = 20.dp, vertical = 8.dp)` |
| Section gap (standings → fixtures) | 32dp | top padding on fixtures header |
| Standings header bar padding | 16dp horizontal / 12dp vertical | `Modifier.padding(horizontal = 16.dp, vertical = 12.dp)` |
| Standings row padding | 12–16dp per cell, 16dp vertical | see `StandingsRow` |
| Fixtures section header → first card gap | 16dp | top padding on first card / bottom padding on header |
| Fixture card gap | 12dp | `Arrangement.spacedBy(12.dp)` |
| Fixture card padding | 16dp | `Modifier.padding(16.dp)` |
| Fixture team-code column width | 48dp | `Modifier.width(48.dp)` |
| Score / kickoff pill padding | 16dp horizontal / 8dp vertical | `Modifier.padding(horizontal = 16.dp, vertical = 8.dp)` |
| Score pill internal gap | 12dp | `Arrangement.spacedBy(12.dp)` |
| Bottom nav height | 80dp | app-shell chrome, already implemented |

---

## Component Tree

### Top-Level Structure

```
GroupsScreenRoot
└── XScreen(topBar = { GroupsTopBar() })
    └── when (uiModel.dataState) {
          Uninitialized, Loading -> AppLoadingState()
          Failed(error)          -> AppErrorState(title, message, onRetry = viewModel::retry)
          Success(data)          -> GroupsContent(data, uiModel.selectedGroup, onGroupSelected, onFixtureClick)
        }

GroupsContent (LazyColumn)
├── stickyHeader { GroupTabRow(groups, selectedGroup, onGroupSelected) }
├── item { StandingsTable(groupLabel = selectedGroup, standings = data.standings) }
├── item { FixturesSectionHeader() }
└── items(data.fixtures) { FixtureCard(fixture, onClick) }
```

> **Bottom nav** (Today / Matches / Groups[active] / Teams): app-shell chrome — **Integration Point 5**, already fully implemented. Do NOT put in `XScreen(bottomBar = {...})`. See "Navigation Update Required" above — only the route binding needs updating.

`uiModel.selectedGroup` drives which group's standings/fixtures are shown. `GroupsViewModel.onGroupSelected(group)` does `_uiModel.setState { copy(selectedGroup = group) }` and either re-filters a cached `GroupsDto` or re-fetches via the repository for that group.

---

### GroupsTopBar

Custom `Row` (not `XTopAppBar` — its title is forced center-aligned; this design is left-aligned, same precedent as `MatchesTopBar`/`TodayTopBar`). No bottom border (unlike `MatchesTopBar`).

```kotlin
@Composable
private fun GroupsTopBar() {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(64.dp)
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            XIcon(
                painter = painterResource(DesignSystemResources.drawable.grid_view),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp),
            )
            XText(
                text = stringResource(Res.string.groups_title),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary,
            )
        }
        XIcon(
            painter = painterResource(DesignSystemResources.drawable.search),
            contentDescription = stringResource(Res.string.cd_search),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(24.dp),
        )
    }
}
```

---

### GroupTabRow / GroupTabChip

Horizontal-scroll row of 8 pills (Group A–H), sticky below the top bar via `LazyColumn`'s `stickyHeader`.

```kotlin
@Composable
private fun GroupTabRow(
    groups: ImmutableList<String>,
    selectedGroup: String,
    onGroupSelected: (String) -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.95f))
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        groups.forEach { group ->
            GroupTabChip(
                group = group,
                selected = group == selectedGroup,
                onClick = { onGroupSelected(group) },
            )
        }
    }
}

@Composable
private fun GroupTabChip(
    group: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val bg = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
    val fg = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
    val weight = if (selected) FontWeight.Bold else FontWeight.SemiBold
    XText(
        text = stringResource(Res.string.group_tab_template, group),
        style = MaterialTheme.typography.labelLarge.copy(fontWeight = weight),
        color = fg,
        modifier =
            Modifier
                .clip(RoundedCornerShape(24.dp))
                .background(bg)
                .clickable(onClick = onClick)
                .padding(horizontal = 20.dp, vertical = 8.dp),
    )
}
```

---

### StandingsTable / StandingsHeaderCell / StandingsRow

One full-width card: title bar ("Standings: Group A") + column-header row + 4 team rows. Rows 1–2 (MEX/BRA) carry a `primaryContainer` tint + 4dp `primary` left accent stripe (top-2 / advancing highlight); GD shows `error` when negative (GHA "-6").

```kotlin
@Composable
private fun StandingsTable(
    groupLabel: String,
    standings: ImmutableList<StandingRowDto>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f), RoundedCornerShape(24.dp)),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            XText(
                text = stringResource(Res.string.standings_header_template, groupLabel),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.025.em),
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        XHorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                    .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StandingsHeaderCell(stringResource(Res.string.standings_col_rank), modifier = Modifier.width(32.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_team), modifier = Modifier.weight(1f), startPadding = 8.dp)
            StandingsHeaderCell(stringResource(Res.string.standings_col_mp), modifier = Modifier.width(28.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_w), modifier = Modifier.width(28.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_d), modifier = Modifier.width(24.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_l), modifier = Modifier.width(24.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_gf), modifier = Modifier.width(28.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_ga), modifier = Modifier.width(28.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_gd), modifier = Modifier.width(32.dp))
            StandingsHeaderCell(
                text = stringResource(Res.string.standings_col_pts),
                modifier = Modifier.width(36.dp),
                color = MaterialTheme.colorScheme.primary,
            )
        }
        standings.forEachIndexed { index, row ->
            StandingsRow(row)
            if (index != standings.lastIndex) {
                XHorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.1f))
            }
        }
    }
}

@Composable
private fun StandingsHeaderCell(
    text: String,
    modifier: Modifier = Modifier,
    startPadding: Dp = 0.dp,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
) {
    XText(
        text = text,
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.05).em),
        color = color,
        textAlign = TextAlign.Center,
        modifier = modifier.padding(start = startPadding),
    )
}

@Composable
private fun StandingsRow(row: StandingRowDto) {
    val highlighted = row.rank <= 2
    val tintAlpha = if (row.rank == 1) 0.2f else if (row.rank == 2) 0.1f else 0f
    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .then(
                    if (highlighted) {
                        Modifier.background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = tintAlpha))
                    } else {
                        Modifier
                    },
                ),
    ) {
        if (highlighted) {
            Box(
                modifier =
                    Modifier
                        .width(4.dp)
                        .fillMaxHeight()
                        .align(Alignment.CenterStart)
                        .background(MaterialTheme.colorScheme.primary),
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp).padding(start = 12.dp, end = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            XText(
                text = row.rank.toString(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.width(32.dp),
            )
            Row(
                modifier = Modifier.weight(1f).padding(start = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AsyncImage(
                    url = row.team.flagUrl,
                    loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
                    contentDescription = row.team.name,
                    contentScale = ContentScale.Crop,
                    modifier =
                        Modifier
                            .size(20.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(4.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                )
                XText(
                    text = row.team.code,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            StandingsStatCell(row.played)
            StandingsStatCell(row.won)
            StandingsStatCell(row.drawn, width = 24.dp)
            StandingsStatCell(row.lost, width = 24.dp)
            StandingsStatCell(row.goalsFor)
            StandingsStatCell(row.goalsAgainst)
            StandingsStatCell(
                text = formatGoalDifference(row.goalDifference),
                width = 32.dp,
                color = if (row.goalDifference < 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface,
            )
            XText(
                text = row.points.toString(),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = if (highlighted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.width(36.dp),
            )
        }
    }
}

@Composable
private fun StandingsStatCell(value: Int, width: Dp = 28.dp) {
    StandingsStatCell(text = value.toString(), width = width)
}

@Composable
private fun StandingsStatCell(
    text: String,
    width: Dp = 28.dp,
    color: Color = MaterialTheme.colorScheme.onSurface,
) {
    XText(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = color,
        textAlign = TextAlign.Center,
        modifier = Modifier.width(width),
    )
}
```

`formatGoalDifference` (non-`@Composable`, in `GroupsUtils.kt`): formats `+3`/`0`/`-6` — sign-prefixed for positive/zero, default `toString()` for negative (already carries `-`).

```kotlin
fun formatGoalDifference(value: Int): String =
    if (value > 0) "+$value" else value.toString()
```

---

### FixturesSectionHeader

```kotlin
@Composable
private fun FixturesSectionHeader(modifier: Modifier = Modifier) {
    XText(
        text = stringResource(Res.string.fixtures_header),
        style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface,
        modifier = modifier,
    )
}
```

---

### FixtureCard / FixtureTeamCode / FixtureCenter / ScorePill / KickoffPill / FixtureTrailingIcon

One card per fixture, three visual variants by `FixtureStatus`. LIVE cards carry a pulsing `LiveBadge` in the top-right corner; FINISHED cards are clickable (→ match detail).

```kotlin
@Composable
fun FixtureCard(
    fixture: FixtureDto,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isLive = fixture.status == FixtureStatus.LIVE
    val borderColor =
        if (isLive) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        } else {
            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
        }
    val borderWidth = if (isLive) 2.dp else 1.dp
    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(borderWidth, borderColor, RoundedCornerShape(24.dp))
                .then(
                    if (fixture.status == FixtureStatus.FINISHED) Modifier.clickable(onClick = onClick) else Modifier,
                ).padding(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FixtureTeamCode(fixture.homeTeam.code)
                FixtureCenter(fixture)
                FixtureTeamCode(fixture.awayTeam.code)
            }
            FixtureTrailingIcon(fixture.status)
        }
        if (isLive) {
            LiveBadge(
                minuteLabel = fixture.liveMinuteLabel,
                modifier = Modifier.align(Alignment.TopEnd).padding(6.dp),
            )
        }
    }
}

@Composable
private fun FixtureTeamCode(code: String) {
    XText(
        text = code,
        style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface,
        textAlign = TextAlign.Center,
        modifier = Modifier.width(48.dp),
    )
}

@Composable
private fun FixtureCenter(fixture: FixtureDto) {
    when (fixture.status) {
        FixtureStatus.LIVE, FixtureStatus.FINISHED -> ScorePill(fixture)
        FixtureStatus.UPCOMING -> KickoffPill(fixture)
    }
}

@Composable
private fun ScorePill(fixture: FixtureDto) {
    val isLive = fixture.status == FixtureStatus.LIVE
    val bg =
        if (isLive) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
        } else {
            MaterialTheme.colorScheme.background.copy(alpha = 0.5f)
        }
    val borderColor =
        if (isLive) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        } else {
            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f)
        }
    val homeColor =
        if (!isLive && (fixture.homeScore ?: 0) > (fixture.awayScore ?: 0)) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.onSurface
        }
    val awayColor =
        if (!isLive && (fixture.awayScore ?: 0) > (fixture.homeScore ?: 0)) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.onSurface
        }
    Row(
        modifier =
            Modifier
                .clip(RoundedCornerShape(16.dp))
                .background(bg)
                .border(1.dp, borderColor, RoundedCornerShape(16.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ScoreDigit(fixture.homeScore, color = homeColor)
        if (isLive) {
            XText(
                text = "-",
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.1.em),
                color = MaterialTheme.colorScheme.tertiary,
            )
        } else {
            XText(
                text = stringResource(Res.string.ft_label),
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        ScoreDigit(fixture.awayScore, color = awayColor)
    }
}

@Composable
private fun ScoreDigit(score: Int?, color: Color) {
    XText(
        text = score?.toString().orEmpty(),
        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
        color = color,
    )
}

@Composable
private fun KickoffPill(fixture: FixtureDto) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        XText(
            text = fixture.dateLabel.orEmpty(),
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 4.dp),
        )
        XText(
            text = fixture.kickoffTimeLabel.orEmpty(),
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.Black, letterSpacing = (-0.05).em),
            color = MaterialTheme.colorScheme.onSurface,
            modifier =
                Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.background.copy(alpha = 0.8f))
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
                    .padding(horizontal = 20.dp, vertical = 8.dp),
        )
    }
}

@Composable
private fun FixtureTrailingIcon(status: FixtureStatus) {
    when (status) {
        FixtureStatus.LIVE ->
            XIcon(
                painter = painterResource(Res.drawable.stadium),
                contentDescription = stringResource(Res.string.cd_stadium),
                tint = MaterialTheme.colorScheme.primary,
            )
        FixtureStatus.FINISHED ->
            XIcon(
                painter = painterResource(Res.drawable.chevron_right),
                contentDescription = stringResource(Res.string.cd_view_fixture),
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
            )
        FixtureStatus.UPCOMING ->
            XIcon(
                painter = painterResource(DesignSystemResources.drawable.calendar_today),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
    }
}
```

---

### LiveBadge

Solid `error`/`onError` pill (differs from `matches`' `errorContainer@0.2f` outline variant — per Color Audit, this design uses solid `error` bg). Whole-pill pulse via `GroupsMotion.kt`.

```kotlin
@Composable
private fun LiveBadge(minuteLabel: String?, modifier: Modifier = Modifier) {
    val alpha = rememberLiveBadgePulseAlpha()
    Row(
        modifier =
            modifier
                .graphicsLayer { this.alpha = alpha }
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.error)
                .padding(horizontal = 8.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(4.dp).background(MaterialTheme.colorScheme.onError, CircleShape))
        XText(
            text = stringResource(Res.string.live_minute_template, minuteLabel.orEmpty()),
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp, fontWeight = FontWeight.Black),
            color = MaterialTheme.colorScheme.onError,
        )
    }
}
```

---

## UiModel

```kotlin
enum class FixtureStatus { LIVE, FINISHED, UPCOMING }

data class GroupsUiModel(
    val selectedGroup: String = "A",
    val dataState: UiState<GroupsDto> = UiState.Uninitialized,
)

data class GroupsDto(
    val groups: ImmutableList<String>,            // ["A", "B", ..., "H"]
    val standings: ImmutableList<StandingRowDto>, // for selectedGroup
    val fixtures: ImmutableList<FixtureDto>,      // for selectedGroup, live/newest first
)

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

data class TeamDto(val code: String, val name: String, val flagUrl: String)

data class FixtureDto(
    val id: String,
    val homeTeam: TeamDto,
    val awayTeam: TeamDto,
    val homeScore: Int? = null,
    val awayScore: Int? = null,
    val status: FixtureStatus,
    val liveMinuteLabel: String? = null,
    val dateLabel: String? = null,
    val kickoffTimeLabel: String? = null,
)
```

`StandingRowDto.rank <= 2` drives the top-2 highlight (tint + accent stripe) in `StandingsRow` — no separate presentation flag needed (Rule 11: derive in the composable, don't mirror data as a display field). `GroupsViewModel.onGroupSelected(group)` updates `selectedGroup` and re-fetches/re-filters `standings`/`fixtures` for that group.

`TeamDto` is duplicated per-feature (same shape as `matches`' `TeamDto`) — features never depend on other features (Rule: Features NEVER depend on other features).

---

## String Inventory (Rule 12)

| Key | Value (English) |
|-----|-----------------|
| `groups_title` | GROUPS |
| `cd_search` | Search |
| `group_tab_template` | Group %1$s |
| `standings_header_template` | Standings: Group %1$s |
| `standings_col_rank` | # |
| `standings_col_team` | Team |
| `standings_col_mp` | MP |
| `standings_col_w` | W |
| `standings_col_d` | D |
| `standings_col_l` | L |
| `standings_col_gf` | GF |
| `standings_col_ga` | GA |
| `standings_col_gd` | GD |
| `standings_col_pts` | PTS |
| `fixtures_header` | Group fixtures |
| `live_minute_template` | Live %1$s' |
| `ft_label` | FT |
| `cd_stadium` | Stadium |
| `cd_view_fixture` | View match details |
| `error_title` | Couldn't load groups |
| `error_message` | Check your connection and try again |

`standings_col_rank` ("#") is a single-glyph numeric symbol (Rule 12 exception candidate) but is kept as a resource for translation consistency with the other 9 column headers, which are abbreviations (MP/W/D/L/GF/GA/GD/PTS) that DO vary by locale.

"June 24" / "18:00" / "54'" / team codes / numeric stats are repository-supplied data (dates, times, scores, codes) — not string resources (Rule 12 "Not strings" exception).

No `composeApp` strings.xml additions — Integration Point 5 is already fully wired (`tab_groups` already exists).

---

## Motion

| Element | Family | Compose primitive | Params (dur/easing/repeat/trigger) | Magnitude | Target file |
|---------|--------|-------------------|-------------------------------------|-----------|-------------|
| LIVE badge pulse (whole pill: dot + "Live 54'") | Loading/Attention loop | `rememberInfiniteTransition` + `animateFloat` (alpha, via `graphicsLayer`) | 2000ms / cubic-bezier(0.4,0,0.6,1) / Forever / auto-start | opacity 1.0 ↔ 0.5 | `feature/groups/.../presentation/ui/motion/GroupsMotion.kt` |

```kotlin
// GroupsMotion.kt
package thisissadeghi.kickoff.groups.presentation.ui.motion

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import thisissadeghi.kickoff.designsystem.motion.XMotion
import thisissadeghi.kickoff.designsystem.motion.rememberReducedMotion

@Composable
fun rememberLiveBadgePulseAlpha(): Float {
    val reducedMotion = rememberReducedMotion()
    if (reducedMotion) return 1f

    val transition = rememberInfiniteTransition(label = "live-badge-pulse")
    val alpha by transition.animateFloat(
        initialValue = 1f,
        targetValue = 0.5f,
        animationSpec =
            infiniteRepeatable(
                animation = tween(durationMillis = XMotion.PULSE, easing = XMotion.Standard),
                repeatMode = RepeatMode.Reverse,
            ),
        label = "alpha",
    )
    return alpha
}
```

Mirrors `matches`' `rememberLiveBadgePulseAlpha()` exactly (whole-pill alpha pulse, `XMotion.PULSE`/`XMotion.Standard` tokens, reduced-motion gate).

**Dropped** (interaction + web-only, per `groups.md` Motion Audit): `hover:opacity-80`+`cursor-pointer` (grid icon), `hover:bg-outline-variant` (inactive group pills), `active:scale-95` (active pill + all fixture cards), `group-hover:opacity-100` (FT chevron), `hover:text-primary`/`active:scale-90` (bottom nav, app-shell chrome), all `transition-*`/`duration-150` classes.

---

## Loading State

`UiState.Loading` → `AppLoadingState()` from `thisissadeghi.kickoff.designsystem.app`
Shared screen: `.claude/docs/_shared/designs/loading.png`

## Failed State

`UiState.Failed` → `AppErrorState(title = stringResource(Res.string.error_title), message = stringResource(Res.string.error_message), onRetry = viewModel::retry)` from `thisissadeghi.kickoff.designsystem.app`
Shared screen: `.claude/docs/_shared/designs/failed.png`

No empty state — `groups.md` specifies `states.empty: false`.

---

## Post-Implementation Checklist

- [ ] Download icons: chrome `search` (verify `grid_view`/`calendar_today` already present in `core/designsystem/.../drawable/`), domain `stadium`/`chevron_right` into `feature/groups/.../drawable/`
- [ ] Wire `TeamDto.flagUrl` for MEX/BRA/CRO/GHA via `AsyncImage` (20dp square, `RoundedCornerShape(4.dp)`, standings table only)
- [ ] Resolve **Navigation Update** — rebind `TopLevelDestination.GROUPS` from `TodayRoute` → `GroupsRoute` once `GroupsRoute` + `fun NavGraphBuilder.groups(...)` exist (Integration Points 4 & 5; `App.kt`'s nav bar itself needs no change)
- [ ] Verify standings rank-1/2 tint (`primaryContainer` @ 20%/10%) + 4dp `primary` accent stripe renders only for `rank <= 2`
- [ ] Verify GD cell uses `error` color when `goalDifference < 0` (GHA "-6"), `formatGoalDifference` sign-prefixes positive values (MEX "+3")
- [ ] Verify FINISHED score-pill winner highlight (`primary` on the higher score, e.g. MEX "2" vs BRA "1")
- [ ] Verify LIVE badge pulse respects `Reduce Motion` OS setting and animates the **whole pill** (dot + text)
- [ ] Verify FINISHED fixture cards are clickable (→ match detail via `onFixtureClick`); LIVE/UPCOMING are not
- [ ] Run `/verify-ui groups` after implementation
