# Matches Screen — Compose Implementation Blueprint

**Stitch Project**: 18114147449396774731
**Screen ID (success, Group Stage)**: afccc98c5fa54a438f51fdb9f95398f4
**Screen ID (success, Knockout content variant)**: d46d9b833293426f9caac361b8cd2e56
**Screen ID (empty)**: 55baa9fcbf024427afc7d26d3b64224e
**Feature**: `matches`
**Package prefix**: `thisissadeghi.kickoff`
**Generated**: 2026-06-11

---

## Pre-Implementation Contract

### Missing M3 Roles

None — all 14 roles used (`background`, `surface`, `surfaceVariant`, `onSurface`, `onSurfaceVariant`, `primary`, `onPrimary`, `primaryContainer`, `onPrimaryContainer`, `outlineVariant`, `secondary`, `tertiary`, `error`, `errorContainer`) already exist in `XDarkColors`/`XLightColors`.

### Typography Updates Required

None. The Public Sans swap (originally flagged in `today_blueprint.md`) is **already implemented** in `XTheme.kt` — `XFontFamily()` ships `public_sans_regular/medium/bold`, applied to all 15 M3 roles. This screen needs only per-node `.copy(...)` overrides — see Typography Scale below (full per-node table: `matches.md` Typography Audit).

### Component Overrides

| Component | Design value | Compose |
|-----------|--------------|---------|
| Match card corner radius | 20dp (`rounded-large`) | `MaterialTheme.shapes.large` — no override |
| Knockout tie-card corner radius | 12dp (`rounded-medium`) | `MaterialTheme.shapes.medium` — no override |
| Group/FT badge corner radius | 6dp (`rounded-small`) | `MaterialTheme.shapes.small` — no override |
| Segmented-control track corner radius | 24dp (`rounded-xl`) | `RoundedCornerShape(24.dp)` — override |
| Segment button corner radius | 8dp (`rounded-lg`) | `RoundedCornerShape(8.dp)` — override |
| Group chip / Final-card corner radius | 24dp (`rounded-xl`) | `RoundedCornerShape(24.dp)` — override |
| Match card border | `outline-variant` @ 30% | `MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)` |
| Score separator "-" | `primary` @ 30% | `MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)` |
| LIVE badge bg / border | `errorContainer` @ 20% / `error` @ 20% | `.copy(alpha = 0.2f)` on each |
| Group A badge | `primaryContainer` @ 30% bg, `primary` text/border @ 20% | accent group-badge variant |
| Group C badge | `tertiary` @ 10% bg/text, `tertiary` @ 20% border | accent group-badge variant |
| Group E badge | `secondary` @ 10% bg/text, `secondary` @ 20% border | accent group-badge variant |
| Group B (and unlisted) badge | `surfaceVariant` bg, `onSurfaceVariant` text, `outlineVariant` border | neutral group-badge variant (default) |
| Avatar ring | 56dp circle, 2dp `outlineVariant` ring + 2dp inner padding | `Modifier.border(2.dp, outlineVariant, CircleShape).padding(2.dp).clip(CircleShape)` |
| Knockout R32 tie-card height | 64dp | `Modifier.height(64.dp)` |
| Knockout R16 / QF placeholder height | 96dp / 112dp | `Modifier.height(96.dp)` / `112.dp` |
| Knockout SF placeholder height | 128dp | `Modifier.height(128.dp)` |
| Knockout column width | 192dp (R32–SF), 224dp (Final) | `Modifier.width(192.dp)` / `224.dp` |
| Knockout column gap | 48dp | `Arrangement.spacedBy(48.dp)` on the bracket `LazyRow` |
| Bracket connector | `.bracket-connector` border-only L-shapes, 48dp wide | `Canvas` + `Path`/`drawLine`, see "Bracket Connector" below |
| Locked-placeholder dashed border | `border-dashed` | `Modifier.drawBehind { drawRoundRect(..., style = Stroke(1.dp, pathEffect = PathEffect.dashPathEffect(...))) }` |

### Navigation Update Required (App-Shell, Integration Point 5)

Current `TopLevelDestination` (`composeApp/src/commonMain/kotlin/thisissadeghi/kickoff/TopLevelDestination.kt`) is a 3-entry placeholder:

```kotlin
enum class TopLevelDestination(val route: Any) {
    HOME(HomeRoute),
    MATCHES(HomeRoute),   // ← stub, not wired to a real feature
    PROFILE(HomeRoute),
}
```

This screen's bottom nav (and `today`'s — already flagged in `today_blueprint.md`) specifies a **4-tab** layout: **Today / Matches / Groups / Teams**, 80dp height, `surface` bg, `rounded-t-large` (20dp top corners). Active tab = `primaryContainer` pill bg + `onPrimaryContainer` icon/label; inactive = `onSurfaceVariant`. Per this screen's tokens, **Matches is active** here using `sports_score` (FILL=1, → `Res.drawable.sports_score_fill`); **Today is inactive** using `calendar_today` (outlined, → `DesignSystemResources.drawable.calendar_today`) — confirms the icon convention already established by `today_blueprint.md` for its own active "Today" tab (active = filled variant, inactive = outlined).

**Action for the implementation skill** (shared with `today` — resolve once, both designs converge on it):

1. Replace `TopLevelDestination` with 4 entries: `TODAY(TodayRoute)`, `MATCHES(MatchesRoute)`, `GROUPS(...)`, `TEAMS(...)`.
2. `today` feature already has `TodayRoute` (`feature/today/.../navigation/TodayNavigation.kt`, `fun NavGraphBuilder.today()`) — wire it.
3. This feature (`matches`) adds `MatchesRoute` + `fun NavGraphBuilder.matches(...)` — wire `MATCHES → MatchesRoute`.
4. `Groups`/`Teams` features don't exist yet — point those entries at a placeholder route (e.g. `HomeRoute`) until those features land, or omit the tabs for now. Not blocking for `matches`.
5. Update `App.kt`: nav-bar icons (`calendar_today` outlined / `sports_score_fill` / `grid_view` / `groups`), labels via `composeApp` strings.xml — add `tab_today`, `tab_groups`, `tab_teams` (replace `tab_home`/`tab_profile`; `tab_matches` already exists), and bottom-nav top-corner radius `RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)` (currently `12.dp`).
6. `App.kt`'s shell already follows Case B (`{ innerPadding -> }` + `.padding(bottom = innerPadding.calculateBottomPadding())` on the NavHost, `XNavigationBar(windowInsets = NavigationBarDefaults.windowInsets)`) — no structural Scaffold change needed, only the enum + icons/labels/corner-radius above.

### Icons Required

**Chrome icons** (cross-feature, `core/designsystem/src/commonMain/composeResources/drawable/`, `DesignSystemResources.drawable.*`):

| `name` | `res_reference` | Usage |
|--------|-----------------|-------|
| `calendar_today` (outlined) | `DesignSystemResources.drawable.calendar_today` | Bottom nav "Today" tab icon (inactive) |
| `grid_view` | `DesignSystemResources.drawable.grid_view` | Bottom nav "Groups" tab icon |
| `groups` | `DesignSystemResources.drawable.groups` | Bottom nav "Teams" tab icon |
| `location_on` | `DesignSystemResources.drawable.location_on` | Match card stadium row |
| `sports_soccer` | `DesignSystemResources.drawable.sports_soccer` | Top bar wordmark icon |

**Domain icons** (feature-local, `feature/matches/src/commonMain/composeResources/drawable/`, `Res.drawable.*`):

| `name` | `res_reference` | Usage |
|--------|-----------------|-------|
| `emoji_events` | `Res.drawable.emoji_events` | Knockout Final column trophy |
| `event_busy` | `Res.drawable.event_busy` | Empty state icon |
| `lock` | `Res.drawable.lock` | Knockout locked-placeholder cards (R16/QF/SF) |
| `search` | `Res.drawable.search` | Top bar search icon |
| `sports_score_fill` (FILL=1) | `Res.drawable.sports_score_fill` | Bottom nav "Matches" tab icon (active) |
| `star` | `Res.drawable.star` | Match card favorite toggle (unfavorited) |
| `star_fill` (FILL=1) | `Res.drawable.star_fill` | Match card favorite toggle (favorited) + top bar favorites filter |

> `calendar_today`/`grid_view`/`groups`/`sports_soccer`/`location_on` are shared with `today`/`home` — already promoted to `chrome` scope in their manifests by this run's `download_assets.py --type icons --manifest-only`.

### Images Required — all REMOTE (`AsyncImage`, user-confirmed)

8 team-flag images, `delivery: remote`, `delivery_locked: true`, `placeholder_ref: DesignSystemResources.drawable.ds_image_placeholder`, bound via `TeamDto.flagUrl`. Two display sizes — same field, different `Modifier.size(...)`: 56dp circle (group-stage match cards), 16dp circle (knockout tie cards).

| Team | Used in |
|------|---------|
| Mexico, Netherlands | Group-stage LIVE card + Knockout R32 tie 1 |
| USA, England | Knockout R32 tie 2 (penalty shootout: "1 (4)" / "1 (2)") |
| Argentina, Brazil | Group-stage UPCOMING card (Friday) |
| Spain, Germany | Group-stage UPCOMING card (Saturday) |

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
| secondary | #FFD700 | `MaterialTheme.colorScheme.secondary` |
| tertiary | #4FC3F7 | `MaterialTheme.colorScheme.tertiary` |
| error | #FFB4AB | `MaterialTheme.colorScheme.error` |
| errorContainer | #93000A | `MaterialTheme.colorScheme.errorContainer` |

### Typography Scale

| Node | M3 Role | Override |
|------|---------|----------|
| "MATCHES" wordmark | titleLarge | `.copy(fontWeight = FontWeight.ExtraBold)` |
| Segment label (active / inactive) | labelLarge | active: `.copy(fontWeight = FontWeight.Bold)` / inactive: none |
| Matchday chip | labelMedium | `.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.6.sp)` |
| Group chip letter | titleMedium | `.copy(fontWeight = FontWeight.Bold)` |
| Date header | labelSmall | `.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)` |
| Group badge | labelSmall | `.copy(fontWeight = FontWeight.Bold)` |
| Team code | titleMedium | `.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold)` |
| Team full name | labelSmall | `.copy(fontSize = 10.sp)` |
| Score digits / separator / kickoff time | displaySmall | `.copy(fontSize = 30.sp, fontWeight = FontWeight.Black)` |
| "Live 67'" / "FT" badge | labelSmall | `.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp)` |
| "VS" separator | labelSmall | `.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp)` |
| Stadium row | bodySmall | `.copy(fontSize = 10.sp, fontWeight = FontWeight.Medium)` |
| Knockout column header | labelSmall | `.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp)` ("Final" header: `primary`) |
| Tie-card team code | labelSmall | `.copy(fontWeight = FontWeight.Bold)` |
| Tie-card score | labelSmall | `.copy(fontWeight = FontWeight.Black)` (`primary` if winner) |
| "TBD" | labelSmall | `.copy(fontSize = 10.sp)` |
| "Decided after / group stage" | labelSmall | `.copy(fontSize = 8.sp, fontWeight = FontWeight.Bold, lineHeight = 10.sp)` |
| Final date | labelSmall | `.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp)`, `primary` |
| Final stadium | bodySmall | none |
| "No matches found" | titleLarge | `.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold)` |
| Empty subtitle | bodyMedium | none |
| Bottom nav label | labelSmall | `.copy(fontSize = 10.sp, letterSpacing = 1.sp)` (chrome-inherited from `today`) |

Full per-node detail: `matches.md` Typography Audit.

### Spacing Grid

| Token | Value | Compose |
|-------|-------|---------|
| Screen horizontal margin | 16dp | `Modifier.padding(horizontal = 16.dp)` |
| Top app bar height | 64dp | `Modifier.height(64.dp)` |
| Segmented control container padding | 4dp | `Modifier.padding(4.dp)` |
| Sticky filter row chip gap | 8dp | `Arrangement.spacedBy(8.dp)` |
| Date section gap | 32dp | `Arrangement.spacedBy(32.dp)` |
| Match card gap (within date section) | 16dp | `Arrangement.spacedBy(16.dp)` |
| Match card padding | 16dp | `Modifier.padding(16.dp)` |
| Avatar size | 56dp | `Modifier.size(56.dp)` |
| Knockout column width (R32–SF / Final) | 192dp / 224dp | `Modifier.width(192.dp)` / `224.dp` |
| Knockout column gap | 48dp | `Arrangement.spacedBy(48.dp)` |
| Knockout R32 tie-card gap | 16dp | `Arrangement.spacedBy(16.dp)` |
| Bottom nav height | 80dp | `Modifier.height(80.dp)` |

---

## Component Tree

### Top-Level Structure

```
MatchesScreenRoot
└── XScreen(topBar = { MatchesTopBar(uiModel.favoritesOnly, onSearchClick, onFavoritesToggle) })
    └── Column {
          SegmentedControl(uiModel.selectedTab, onTabSelected)
          when (uiModel.dataState) {
            Uninitialized, Loading -> AppLoadingState()
            Failed(error)          -> AppErrorState(title, message, onRetry = viewModel::retry)
            Success(data)          -> when (uiModel.selectedTab) {
              GROUP_STAGE -> GroupStageContent(data, uiModel.selectedMatchday, uiModel.selectedGroup, callbacks)
              KNOCKOUT    -> KnockoutContent(data.knockoutRounds, data.final)
            }
          }
        }
```

> **Bottom nav** (Today / Matches[active] / Groups / Teams): app-shell chrome — **Integration Point 5**. Do NOT put in `XScreen(bottomBar = {...})`. Wire via `TopLevelDestination` + `XNavigationBar` in `App.kt`. See "Navigation Update Required" above. Tab icons → `composeApp`'s `composeResources/drawable/` (chrome icons referenced via `DesignSystemResources`, `sports_score_fill`/`star*` stay feature-local); labels → `composeApp/composeResources/values/strings.xml`.

---

### MatchesTopBar

Custom `Row` (not `XTopAppBar` — its title is forced center-aligned; this design is left-aligned, same precedent as `TodayTopBar`).

```kotlin
@Composable
private fun MatchesTopBar(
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
                text = stringResource(Res.string.matches_title),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = MaterialTheme.colorScheme.primary,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            XIconButton(onClick = onSearchClick) {
                XIcon(
                    painter = painterResource(Res.drawable.search),
                    contentDescription = stringResource(Res.string.cd_search),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }
            XIconButton(onClick = onFavoritesToggle) {
                XIcon(
                    painter = painterResource(if (favoritesOnly) Res.drawable.star_fill else Res.drawable.star),
                    contentDescription = stringResource(Res.string.cd_favorites_filter),
                    tint = if (favoritesOnly) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}
```

---

### SegmentedControl

```kotlin
@Composable
private fun SegmentedControl(selected: MatchesTab, onSelect: (MatchesTab) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(24.dp))
            .padding(4.dp),
    ) {
        SegmentButton(
            label = stringResource(Res.string.segment_group_stage),
            active = selected == MatchesTab.GROUP_STAGE,
            onClick = { onSelect(MatchesTab.GROUP_STAGE) },
            modifier = Modifier.weight(1f),
        )
        SegmentButton(
            label = stringResource(Res.string.segment_knockout),
            active = selected == MatchesTab.KNOCKOUT,
            onClick = { onSelect(MatchesTab.KNOCKOUT) },
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun SegmentButton(label: String, active: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val bg = if (active) MaterialTheme.colorScheme.primary else Color.Transparent
    val fg = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
    val style = if (active) {
        MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
    } else {
        MaterialTheme.typography.labelLarge
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bg)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        XText(text = label, style = style, color = fg)
    }
}
```

---

### Group Stage — StickyFilterRow + GroupStageContent

```
GroupStageContent
└── LazyColumn {
      stickyHeader { StickyFilterRow(matchdays, selectedMatchday, groups, selectedGroup, onMatchdaySelect, onGroupSelect) }
      if (dateSections.isEmpty()) {
        item { EmptyContent() }
      } else {
        dateSections.forEach { section ->
          item { DateHeader(section.dateLabel) }
          items(section.matches, key = { it.id }) { match ->
            MatchCard(match, onFavoriteToggle, onMatchClick)
          }
        }
      }
    }
```

`StickyFilterRow` = two horizontally-scrollable `Row`s (Matchday chips, Group chips) inside a `Modifier.background(MaterialTheme.colorScheme.background.copy(alpha = 0.95f))` container — `LazyColumn`'s `stickyHeader` reproduces the `sticky top-[64px]` token.

```kotlin
@Composable
private fun StickyFilterRow(
    matchdays: ImmutableList<Int>,
    selectedMatchday: Int,
    groups: ImmutableList<String>,
    selectedGroup: String,
    onMatchdaySelect: (Int) -> Unit,
    onGroupSelect: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.95f))
            .padding(bottom = 8.dp),
    ) {
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            matchdays.forEach { day ->
                MatchdayChip(
                    label = stringResource(Res.string.matchday_template, day),
                    active = day == selectedMatchday,
                    onClick = { onMatchdaySelect(day) },
                )
            }
        }
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            groups.forEach { letter ->
                GroupChip(letter = letter, active = letter == selectedGroup, onClick = { onGroupSelect(letter) })
            }
        }
    }
}

@Composable
private fun MatchdayChip(label: String, active: Boolean, onClick: () -> Unit) {
    val bg = if (active) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
    val fg = if (active) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
    val border = if (active) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f) else MaterialTheme.colorScheme.outlineVariant
    XText(
        text = label,
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.6.sp),
        color = fg,
        modifier = Modifier
            .clip(CircleShape)
            .background(bg)
            .border(1.dp, border, CircleShape)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp),
    )
}

@Composable
private fun GroupChip(letter: String, active: Boolean, onClick: () -> Unit) {
    val bg = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
    val fg = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(bg)
            .then(if (!active) Modifier.border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(24.dp)) else Modifier)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        XText(text = letter, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = fg)
    }
}

@Composable
private fun DateHeader(label: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        XHorizontalDivider(modifier = Modifier.weight(1f))
        XText(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        XHorizontalDivider(modifier = Modifier.weight(1f))
    }
}
```

---

### MatchCard

One composable, branches on `match.status` for the center score/status block. Shared shell: `surface` bg, `MaterialTheme.shapes.large` (20dp), 1dp border `outlineVariant @ 30%`, 16dp padding.

```kotlin
@Composable
fun MatchCard(match: MatchDto, onFavoriteToggle: (String) -> Unit, onClick: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f), MaterialTheme.shapes.large)
            .clickable { onClick(match.id) }
            .padding(16.dp),
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
            GroupBadge(match.group)
            FavoriteStar(favorited = match.isFavorite, onToggle = { onFavoriteToggle(match.id) })
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TeamColumn(match.homeTeam, modifier = Modifier.weight(1f))
            MatchCenter(match)
            TeamColumn(match.awayTeam, modifier = Modifier.weight(1f))
        }
        StadiumRow(
            stadiumName = match.stadiumName,
            stadiumLocation = match.stadiumLocation,
            modifier = Modifier.padding(top = 24.dp).align(Alignment.CenterHorizontally),
        )
    }
}

@Composable
private fun MatchCenter(match: MatchDto) {
    val scoreStyle = MaterialTheme.typography.displaySmall.copy(fontSize = 30.sp, fontWeight = FontWeight.Black)
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        when (match.status) {
            MatchStatus.LIVE -> {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    XText("${match.homeScore}", style = scoreStyle, color = MaterialTheme.colorScheme.onSurface)
                    XText("-", style = scoreStyle, color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                    XText("${match.awayScore}", style = scoreStyle, color = MaterialTheme.colorScheme.onSurface)
                }
                LiveBadge(minuteLabel = match.liveMinuteLabel.orEmpty())
            }
            MatchStatus.FINISHED -> {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    XText("${match.homeScore}", style = scoreStyle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    XText("-", style = scoreStyle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    XText("${match.awayScore}", style = scoreStyle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                XText(
                    text = stringResource(Res.string.ft_label),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                )
            }
            MatchStatus.UPCOMING -> {
                XText(match.kickoffTimeLabel.orEmpty(), style = scoreStyle, color = MaterialTheme.colorScheme.primary)
                XText(
                    text = stringResource(Res.string.vs_label),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun GroupBadge(group: String) {
    val (bg, fg, border) = when (group) {
        "A" -> Triple(
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
        )
        "C" -> Triple(
            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.1f),
            MaterialTheme.colorScheme.tertiary,
            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f),
        )
        "E" -> Triple(
            MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f),
            MaterialTheme.colorScheme.secondary,
            MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f),
        )
        else -> Triple(
            MaterialTheme.colorScheme.surfaceVariant,
            MaterialTheme.colorScheme.onSurfaceVariant,
            MaterialTheme.colorScheme.outlineVariant,
        )
    }
    XText(
        text = stringResource(Res.string.group_badge_template, group),
        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp),
        color = fg,
        modifier = Modifier
            .clip(MaterialTheme.shapes.small)
            .background(bg)
            .border(1.dp, border, MaterialTheme.shapes.small)
            .padding(horizontal = 8.dp, vertical = 2.dp),
    )
}

@Composable
private fun FavoriteStar(favorited: Boolean, onToggle: () -> Unit) {
    XIconButton(onClick = onToggle) {
        XIcon(
            painter = painterResource(if (favorited) Res.drawable.star_fill else Res.drawable.star),
            contentDescription = stringResource(Res.string.cd_favorite_star),
            tint = if (favorited) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp),
        )
    }
}

@Composable
private fun TeamColumn(team: TeamDto, modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        AsyncImage(
            url = team.flagUrl,
            contentDescription = team.name,
            modifier = Modifier
                .size(56.dp)
                .border(2.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                .padding(2.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant),
        )
        XText(
            text = team.code,
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = 8.dp),
        )
        XText(
            text = team.name.uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun StadiumRow(stadiumName: String, stadiumLocation: String, modifier: Modifier = Modifier) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
        XIcon(
            painter = painterResource(DesignSystemResources.drawable.location_on),
            contentDescription = stringResource(Res.string.cd_location),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(14.dp),
        )
        XText(
            text = stringResource(Res.string.stadium_template, stadiumName, stadiumLocation),
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
```

---

### LiveBadge (pulsing)

```kotlin
@Composable
private fun LiveBadge(minuteLabel: String) {
    val alpha = rememberLiveBadgePulseAlpha()
    Row(
        modifier = Modifier
            .graphicsLayer { this.alpha = alpha }
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.2f))
            .border(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.2f), CircleShape)
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(Modifier.size(6.dp).background(MaterialTheme.colorScheme.error, CircleShape))
        XText(
            text = stringResource(Res.string.live_minute_template, minuteLabel),
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp),
            color = MaterialTheme.colorScheme.error,
        )
    }
}
```

`rememberLiveBadgePulseAlpha()` lives in `feature/matches/.../presentation/ui/motion/MatchesMotion.kt` — see Motion below.

---

### Knockout — KnockoutContent + bracket

```
KnockoutContent
└── LazyRow(contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp), horizontalArrangement = spacedBy(48.dp)) {
      item { BracketColumn(stringResource(Res.string.knockout_round_of_32), width = 192.dp) {
               // 8 R32 ties, 64dp tall, spacedBy(16.dp); paired connectors to R16
             } }
      item { BracketColumn(stringResource(Res.string.knockout_round_of_16), width = 192.dp) {
               // 4 LockedPlaceholderCard, 96dp, opacity 0.6, spacedBy(32.dp)
             } }
      item { BracketColumn(stringResource(Res.string.knockout_quarter_finals), width = 192.dp) {
               // 2 LockedPlaceholderCard, 112dp, opacity 0.4, spacedBy(48.dp)
             } }
      item { BracketColumn(stringResource(Res.string.knockout_semi_finals), width = 192.dp) {
               // 1 LockedPlaceholderCard, 128dp, opacity 0.3, connector-left → Final
             } }
      item { FinalColumn(final = data.final, width = 224.dp) }
    }
```

```kotlin
@Composable
private fun BracketColumn(title: String, width: Dp, modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier = modifier.width(width)) {
        XText(
            text = title,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
        )
        content()
    }
}

@Composable
private fun TieCard(tie: KnockoutTieDto, modifier: Modifier = Modifier) {
    val resolved = tie.homeTeam != null
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = if (resolved) 0.3f else 0.1f), MaterialTheme.shapes.medium)
            .alpha(if (resolved) 1f else 0.4f)
            .padding(8.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        TieRow(tie.homeTeam, tie.homeScore, tie.winner == KnockoutSide.HOME)
        TieRow(tie.awayTeam, tie.awayScore, tie.winner == KnockoutSide.AWAY)
    }
}

@Composable
private fun TieRow(team: TeamDto?, score: String?, isWinner: Boolean) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            if (team != null) {
                AsyncImage(url = team.flagUrl, contentDescription = team.name, modifier = Modifier.size(16.dp).clip(CircleShape))
                XText(team.code, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
            } else {
                Box(Modifier.size(16.dp).clip(CircleShape).background(MaterialTheme.colorScheme.surfaceVariant))
                XText(
                    text = stringResource(Res.string.knockout_tbd),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
        score?.let {
            XText(
                text = it,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black),
                color = if (isWinner) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun LockedPlaceholderCard(height: Dp, opacity: Float, modifier: Modifier = Modifier) {
    val borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .alpha(opacity)
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            .drawBehind {
                drawRoundRect(
                    color = borderColor,
                    style = Stroke(width = 1.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 4f))),
                    cornerRadius = CornerRadius(12.dp.toPx()),
                )
            }
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
    ) {
        XIcon(
            painter = painterResource(Res.drawable.lock),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp),
        )
        XText(
            text = stringResource(Res.string.knockout_locked_label),
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp, fontWeight = FontWeight.Bold, lineHeight = 10.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun FinalColumn(final: KnockoutFinalDto, width: Dp, modifier: Modifier = Modifier) {
    Column(modifier = modifier.width(width)) {
        XText(
            text = stringResource(Res.string.knockout_final),
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f))
                .border(2.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            XIcon(
                painter = painterResource(Res.drawable.emoji_events),
                contentDescription = stringResource(Res.string.cd_trophy),
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(48.dp),
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                XText(
                    text = final.dateLabel,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp),
                    color = MaterialTheme.colorScheme.primary,
                )
                XText(
                    text = final.stadiumName,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(top = 4.dp),
                )
                XText(
                    text = final.stadiumLocation,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
        }
    }
}
```

---

### Bracket Connector → Compose mapping

CSS source:
```css
.bracket-connector { position: absolute; border-color: #2E4A2C (outlineVariant); border-style: solid; pointer-events: none; }
.connector-right { border-width: 1px 1px 1px 0; border-radius: 0 8px 8px 0; }   /* opens left, rounds top/bottom-right */
.connector-left  { border-width: 0 0 1px 0; }                                   /* simple horizontal line */
```

Each tie/placeholder draws an L-shaped connector into the **48dp gap to its right** (`connector-right`), pairing top/bottom siblings into the next round's single slot. The Semi-Finals → Final connector is a flat line (`connector-left`).

```kotlin
@Composable
private fun BracketConnector(
    height: Dp,        // 40dp (R32→R16), 80dp (R16→QF), 160dp (QF→SF)
    fromTop: Boolean,  // true = top sibling (drops down to midpoint), false = bottom sibling (rises to midpoint)
    modifier: Modifier = Modifier,
) {
    val color = MaterialTheme.colorScheme.outlineVariant
    Canvas(modifier.width(48.dp).height(height)) {
        val stroke = 1.dp.toPx()
        val corner = 8.dp.toPx()
        val path = Path().apply {
            if (fromTop) {
                moveTo(0f, 0f)
                lineTo(size.width - corner, 0f)
                quadraticTo(size.width, 0f, size.width, corner)
                lineTo(size.width, size.height)
            } else {
                moveTo(0f, size.height)
                lineTo(size.width - corner, size.height)
                quadraticTo(size.width, size.height, size.width, size.height - corner)
                lineTo(size.width, 0f)
            }
        }
        drawPath(path, color = color, style = Stroke(width = stroke))
    }
}

@Composable
private fun ConnectorLeft(modifier: Modifier = Modifier) {
    val color = MaterialTheme.colorScheme.outlineVariant
    Canvas(modifier.width(48.dp).height(1.dp)) {
        drawLine(color, start = Offset(0f, 0f), end = Offset(size.width, 0f), strokeWidth = 1.dp.toPx())
    }
}
```

> Recommended layout: per `BracketColumn`, overlay a single `Canvas` sized to the column's content height, computing each tie's vertical center via `Modifier.onGloballyPositioned { ... }` and drawing all connectors for that column in one pass — simpler than per-tie absolute-positioned overlays and avoids the 48dp-gap layout gymnastics `Arrangement.spacedBy` would otherwise require.

---

### EmptyContent

```kotlin
@Composable
private fun EmptyContent() {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        XIcon(
            painter = painterResource(Res.drawable.event_busy),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(60.dp),
        )
        XText(
            text = stringResource(Res.string.empty_title),
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = 16.dp),
        )
        XText(
            text = stringResource(Res.string.empty_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp),
        )
    }
}
```

Per the UI File Organization rule, `EmptyContent` is the optional 3rd allowed top-level composable in `MatchesScreen.kt` — this design specifies a dedicated empty screen, reached when `dateSections` is empty after matchday/group/favorites filtering (Group Stage tab only).

---

## UiModel

```kotlin
enum class MatchesTab { GROUP_STAGE, KNOCKOUT }
enum class MatchStatus { LIVE, FINISHED, UPCOMING }
enum class KnockoutSide { HOME, AWAY }

data class MatchesUiModel(
    val selectedTab: MatchesTab = MatchesTab.GROUP_STAGE,
    val favoritesOnly: Boolean = false,
    val selectedMatchday: Int = 1,
    val selectedGroup: String = "A",
    val dataState: UiState<MatchesDto> = UiState.Uninitialized,
)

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
    val isFavorite: Boolean = false,
)

data class TeamDto(val code: String, val name: String, val flagUrl: String)

data class KnockoutRoundDto(val roundLabel: String, val ties: ImmutableList<KnockoutTieDto>)

data class KnockoutTieDto(
    val homeTeam: TeamDto? = null,
    val awayTeam: TeamDto? = null,
    val homeScore: String? = null,  // display string — supports "1 (4)" penalty notation
    val awayScore: String? = null,
    val winner: KnockoutSide? = null,
)

data class KnockoutFinalDto(val dateLabel: String, val stadiumName: String, val stadiumLocation: String)
```

`uiModel.selectedMatchday`/`selectedGroup`/`favoritesOnly` drive `dateSections` filtering — `MatchesViewModel` re-fetches (or re-filters a cached `MatchesDto`) on filter change via `_uiModel.setState { copy(...) }` + repository call. `knockoutRounds` (4 rounds, R32→SF) + `final` are independent of the Group Stage filters.

---

## String Inventory (Rule 12)

| Key | Value (English) |
|-----|-----------------|
| `matches_title` | MATCHES |
| `cd_search` | Search |
| `cd_favorites_filter` | Favorites filter |
| `cd_favorite_star` | Favorite |
| `segment_group_stage` | Group Stage |
| `segment_knockout` | Knockout |
| `matchday_template` | Matchday %1$d |
| `group_badge_template` | Group %1$s |
| `live_minute_template` | Live %1$s' |
| `ft_label` | FT |
| `vs_label` | VS |
| `cd_location` | Location |
| `stadium_template` | %1$s, %2$s |
| `knockout_round_of_32` | Round of 32 |
| `knockout_round_of_16` | Round of 16 |
| `knockout_quarter_finals` | Quarter-Finals |
| `knockout_semi_finals` | Semi-Finals |
| `knockout_final` | Final |
| `knockout_tbd` | TBD |
| `knockout_locked_label` | Decided after\ngroup stage |
| `cd_trophy` | Trophy |
| `empty_title` | No matches found |
| `empty_subtitle` | Try a different matchday or group filter |
| `error_title` | Couldn't load matches |
| `error_message` | Check your connection and try again |

`composeApp` strings.xml additions (Integration Point 5 — shared with `today`, resolve once): `tab_today`, `tab_groups`, `tab_teams` (replace `tab_home`/`tab_profile`); `tab_matches` already exists.

`cd_location` may already exist from `today`'s string inventory — reuse if so, don't duplicate.

---

## Motion

| Element | Family | Compose primitive | Params (dur/easing/repeat/trigger) | Magnitude | Target file |
|---------|--------|-------------------|-------------------------------------|-----------|-------------|
| LIVE badge pulse (whole pill: dot + "Live 67'") | Loading/Attention loop | `rememberInfiniteTransition` + `animateFloat` (alpha, applied to the badge `Row` via `graphicsLayer`) | 2000ms / cubic-bezier(0.4,0,0.6,1) / Forever / auto-start | opacity 1.0 ↔ 0.5 | `feature/matches/.../presentation/ui/motion/MatchesMotion.kt` |

```kotlin
// MatchesMotion.kt
@Composable
fun rememberLiveBadgePulseAlpha(): Float {
    if (rememberReducedMotion()) return 1f
    val transition = rememberInfiniteTransition(label = "live-badge-pulse")
    return transition.animateFloat(
        initialValue = 1f,
        targetValue = 0.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = CubicBezierEasing(0.4f, 0f, 0.6f, 1f)),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "alpha",
    ).value
}
```

**Reduced motion**: gated by `rememberReducedMotion()` (`:core:designsystem` `XMotion.kt`, `expect/actual` reading the OS setting) — static alpha 1.0 when reduced.

> Differs from `today`'s LIVE pulse, which animates only the dot — here the **entire pill** (dot + text) pulses via `graphicsLayer { alpha = ... }` on the enclosing `Row`. Same `rememberInfiniteTransition`/`animateFloat` pattern, different target.

**Dropped (interaction + web-only)**: `hover:bg-surface-variant/50` + `active:scale-95` (top-bar icon buttons), `hover:text-on-surface`/`transition-all` (segment buttons), `active:scale-[0.98]`/`transition-transform` (match cards), `hover:text-secondary`/`transition-colors` (favorite star), `active:scale-90`/`transition-transform`/`duration-200`/`hover:text-primary` (bottom-nav items), `transition-colors` (chips, segment, stadium-row).

---

## Loading State

`UiState.Loading` → `AppLoadingState()` from `thisissadeghi.kickoff.designsystem.app`
Shared screen: `.claude/docs/_shared/designs/loading.png`

## Failed State

`UiState.Failed` → `AppErrorState(title, message, onRetry = viewModel::retry)` from `thisissadeghi.kickoff.designsystem.app`
Shared screen: `.claude/docs/_shared/designs/failed.png`

---

## Post-Implementation Checklist

- [ ] Run `download_assets.py` (full) for 5 chrome icons (verify already present from `today`/`home`: `calendar_today`, `grid_view`, `groups`, `location_on`, `sports_soccer`) + 7 domain icons into `feature/matches/.../drawable/` (`emoji_events`, `event_busy`, `lock`, `search`, `sports_score_fill`, `star`, `star_fill`)
- [ ] Wire `TeamDto.flagUrl` to the data layer for all 8 teams (56dp circle in match cards, 16dp circle in knockout tie cards — same field, different size)
- [ ] Resolve **Navigation Update** (4-tab Today/Matches/Groups/Teams, `rounded-t-large` 20dp top corners) — update `TopLevelDestination` + `XNavigationBar`/icons/labels in `App.kt`, add `MatchesRoute` + `fun NavGraphBuilder.matches(...)`. Shared with `today` — resolve once
- [ ] Implement bracket connectors (`Canvas` + `Path`/`drawLine`, `connector-right`/`connector-left` per "Bracket Connector" mapping)
- [ ] Implement dashed border for locked-placeholder cards (`drawBehind` + `PathEffect.dashPathEffect`)
- [ ] Verify LIVE badge pulse respects `Reduce Motion` OS setting and animates the **whole pill** (dot + text — divergence from `today`, which pulses only the dot)
- [ ] Verify Empty state renders when `dateSections` is empty after matchday/group/favorites filtering (Group Stage only — Knockout has no empty state)
- [ ] Verify group-badge accent colors (A→primary, C→tertiary, E→secondary, others→neutral surfaceVariant) per Component Overrides
- [ ] Verify segmented control switches `GroupStageContent` ↔ `KnockoutContent` without re-fetching (both come from the same `MatchesDto`)
- [ ] Run `/verify-ui matches` after implementation
