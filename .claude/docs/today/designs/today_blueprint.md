# Today Screen — Compose Implementation Blueprint

**Stitch Project**: 18114147449396774731
**Screen ID (success)**: 43c3dd90cea44801b513ee92f7caeee7
**Feature**: `today`
**Package prefix**: `thisissadeghi.kickoff`
**Generated**: 2026-06-10

---

## Pre-Implementation Contract

### Missing M3 Roles
None — all roles used (`background`, `surface`, `surfaceVariant`, `onSurface`, `onSurfaceVariant`, `primary`, `primaryContainer`, `onPrimaryContainer`, `outlineVariant`) already exist in `XDarkColors`/`XLightColors`. `tertiary` (added during `home`) is **not** used by this screen.

### Typography Updates Required — Public Sans swap (user-confirmed, project-wide)

Design typeface is **Public Sans**, theme currently ships **Outfit**. User explicitly accepted this as a one-time **global** font swap (affects `home` too).

```kotlin
// XTheme.kt — XFontFamily(): replace Outfit with Public Sans
@Composable
fun XFontFamily() = FontFamily(
    Font(Res.font.public_sans_regular, FontWeight.Normal),
    Font(Res.font.public_sans_medium, FontWeight.Medium),
    Font(Res.font.public_sans_bold, FontWeight.Bold),
)
```

Source: `.claude/docs/today/designs/extracted/fonts.json` (css2 `Public+Sans:wght@300;400;500;600;700;800;900`, route `css2-static`). Download via `download_font.py` full run → `public_sans_regular.ttf` / `public_sans_medium.ttf` / `public_sans_bold.ttf` into `:core:designsystem`'s `composeResources/font/`. Same 3-weight static pattern as the current Outfit files — `.copy(fontWeight = FontWeight.Black)` overrides remain valid (synthetic bold from the 700 file), consistent with `home`'s existing usage.

### Component Overrides

| Component | Design value | Compose |
|-----------|--------------|---------|
| Match card / chip / row / quick-link corner radius | 24dp (`rounded-xl`) | `RoundedCornerShape(24.dp)` — **override**, larger than `MaterialTheme.shapes.large` (20dp) |
| Group / kickoff-time badge corner radius | 8dp (`rounded`) | `RoundedCornerShape(8.dp)` — explicit |
| Top app bar height | 64dp | matches `home` (consistent) |
| Bottom nav height | 80dp | matches `home` (consistent) |
| LIVE badge color | `XTheme.Colors.Danger` (#FF6B6B) | **divergence note**: `home`'s LIVE badge used `tertiary` (#4FC3F7, sky-blue). `today`'s inventory shows red (`bg-red-900/30`/`text-red-400`/`bg-red-500`) → mapped to the existing `Danger` custom color. Two different LIVE conventions now exist across screens — left as-is per Color Audit; user may reconcile later. |

### Navigation Update Required (App-Shell, Integration Point 5)

`today`'s approved design specifies a **4-tab bottom nav**: Today (active) / Matches / Groups / Teams — with `calendar_today` (FILL=1) / `sports_score` / `grid_view` / `groups` icons. This **differs structurally** from `home`'s currently-wired 3-tab nav (Home / Matches / Profile).

Per the original `today` brief, `today` **replaces** `home` as the primary tab. `Groups` and `Teams` features don't exist yet (only `matches` is registered, undesigned). **Flag for the integration agent / user**: either (a) wire all 4 tabs now with `Groups`/`Teams` as placeholder destinations pending those features, or (b) wire `Today`+`Matches` now and add `Groups`/`Teams` when those features land. Either way, `TopLevelDestination.Home` → `Today` (icon `calendar_today_fill`, label "Today").

### Icons Required

**Feature-domain icons** (download to `feature/today/src/commonMain/composeResources/drawable/`):

| `name` | `drawable_name` | `res_reference` | Usage |
|--------|-----------------|-----------------|-------|
| `account_tree` | `account_tree` | `Res.drawable.account_tree` | Explore: "Bracket" quick link |
| `calendar_today` (FILL=1) | `calendar_today_fill` | `Res.drawable.calendar_today_fill` | Bottom nav "Today" tab icon (active) |
| `grid_view` | `grid_view` | `Res.drawable.grid_view` | Explore: "Groups" quick link **and** bottom nav "Groups" tab icon |
| `groups` | `groups` | `Res.drawable.groups` | Explore: "Teams" quick link **and** bottom nav "Teams" tab icon |
| `location_on` | `location_on` | `Res.drawable.location_on` | Live/Upcoming card stadium-location row (×2) |
| `settings` | `settings` | `Res.drawable.settings` | Top bar settings button |
| `sports_score` | `sports_score` | `Res.drawable.sports_score` | Bottom nav "Matches" tab icon |

**Chrome icon** (cross-feature, `core/designsystem/.../composeResources/drawable/`):

| `name` | `drawable_name` | `res_reference` | Usage |
|--------|-----------------|-----------------|-------|
| `sports_soccer` | `sports_soccer` | `DesignSystemResources.drawable.sports_soccer` | Top bar wordmark icon (already shared with `home` + shared failed screen) |

> `calendar_today_fill` and `sports_score` are nav-bar-only (Integration Point 5 — wiring TBD per Navigation Update note above). `grid_view`/`groups` are dual-use (feature quick-link + nav tab); materialize once at the `feature/today` path, app-shell wiring references the same drawable.

### Images Required — all REMOTE (`AsyncImage`, user-confirmed)

13 team-flag images, all `delivery: remote`, `delivery_locked: true`, `placeholder_ref: DesignSystemResources.drawable.ds_image_placeholder`. Unified at the DTO level as `TeamDto.flagUrl` — two display sizes (40dp circle "avatar" in carousel/Following, 24×16dp `rounded-sm` "image" in Upcoming list), same field.

| Team | Manifest role | Used in |
|------|---------------|---------|
| Argentina, France | avatar | Live card (Today's Matches) |
| Brazil, Japan | avatar | Upcoming-today card (Today's Matches) |
| Germany, USA, South Korea | avatar | Following chips |
| Canada, Spain | image | Upcoming row 1 |
| Netherlands, China | image | Upcoming row 2 |
| Portugal, Australia | image | Upcoming row 3 |

No download — `AsyncImage(url = team.flagUrl, loadingResId = DesignSystemResources.drawable.ds_image_placeholder, ...)`.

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
| primaryContainer | #005227 | `MaterialTheme.colorScheme.primaryContainer` |
| onPrimaryContainer | #C8FFD7 | `MaterialTheme.colorScheme.onPrimaryContainer` |
| outlineVariant | #2E4A2C | `MaterialTheme.colorScheme.outlineVariant` |
| Danger (custom) | #FF6B6B | `XTheme.Colors.Danger` |

### Typography Scale

| Node | M3 Role | Override |
|------|---------|----------|
| "KICKOFF 26" wordmark | `titleLarge` | `.copy(fontWeight = FontWeight.Black)` |
| EN/FA toggle text | `labelSmall` | `.copy(fontSize = 10.sp)` |
| Section headers | `titleMedium` | `.copy(fontWeight = FontWeight.Bold)` |
| "View All" link | `labelLarge` | `.copy(fontWeight = FontWeight.Bold)` |
| Group badge | `labelSmall` | `.copy(fontWeight = FontWeight.Black)` |
| "LIVE 67'" badge | `labelSmall` | `.copy(fontWeight = FontWeight.Black)` |
| Team code (carousel) | `bodyMedium` | `.copy(fontSize = 14.sp, fontWeight = FontWeight.Black)` |
| Score digits | `displaySmall` | `.copy(fontSize = 36.sp, fontWeight = FontWeight.Black)` |
| Score separator "—" | `displaySmall` | `.copy(fontSize = 24.sp, fontWeight = FontWeight.Light)` |
| "VS" (carousel, large) | `headlineSmall` | `.copy(fontWeight = FontWeight.Black)` |
| Kickoff-time badge | `labelMedium` | `.copy(fontWeight = FontWeight.Black)` |
| Stadium name + location | `bodySmall` | `.copy(fontSize = 10.sp, fontWeight = FontWeight.Medium)` |
| Following chip code | `labelSmall` | `.copy(fontWeight = FontWeight.Black)` |
| Following chip subtitle | `labelSmall` | none |
| Upcoming row date | `bodyMedium` | `.copy(fontWeight = FontWeight.Black)` |
| Upcoming row time | `labelSmall` | `.copy(fontSize = 11.sp)` |
| Upcoming row team code | `labelSmall` | `.copy(fontWeight = FontWeight.Black)` |
| Upcoming row "VS" | `labelSmall` | none |
| Upcoming row group badge | `labelSmall` | `.copy(fontSize = 9.sp)` |
| Quick-link label | `bodyMedium` | `.copy(fontWeight = FontWeight.Black)` |
| Bottom nav label | `labelSmall` | `.copy(fontSize = 10.sp, letterSpacing = 1.sp)` |

### Spacing Grid

| Token | Value | Compose |
|-------|-------|---------|
| Screen horizontal margin | 16dp | `Modifier.padding(horizontal = 16.dp)` |
| Section vertical gap | 24dp | `Arrangement.spacedBy(24.dp)` |
| Card internal padding | 16dp | `Modifier.padding(16.dp)` |
| Carousel card width | 300dp | `Modifier.width(300.dp)` |
| Carousel card gap | 16dp | `Arrangement.spacedBy(16.dp)` |
| Following chip min-width | 160dp | `Modifier.widthIn(min = 160.dp)` |
| Following chip gap | 12dp | `Arrangement.spacedBy(12.dp)` |
| Upcoming row gap | 12dp | `Arrangement.spacedBy(12.dp)` |
| Quick-link grid gap | 12dp | `Arrangement.spacedBy(12.dp)` |
| Top app bar height | 64dp | `Modifier.height(64.dp)` |
| Bottom nav height | 80dp | `Modifier.height(80.dp)` |

---

## Component Tree

### Top-Level Structure

```
TodayScreenRoot
└── XScreen(topBar = { TodayTopBar(uiModel.language, onLanguageToggle, onSettingsClick) })
    └── TodayContent(uiModel, callbacks)  ← LazyColumn
```

> **Bottom nav bar** (Today/Matches/Groups/Teams): app-shell chrome — **Integration Point 5**. Do NOT put in `XScreen(bottomBar = {...})`. Wire via `TopLevelDestination` + `XNavigationBar` in `App.kt`. See "Navigation Update Required" above. Tab icons → `composeApp/composeResources/drawable/`; labels → `composeApp/composeResources/values/strings.xml`.

---

### TodayTopBar

```kotlin
@Composable
private fun TodayTopBar(language: String, onLanguageToggle: () -> Unit, onSettingsClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.4f))
            .border(BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)))
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(DesignSystemResources.drawable.sports_soccer),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            XText(
                text = stringResource(Res.string.today_app_name),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                color = MaterialTheme.colorScheme.primary
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Row(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), CircleShape)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f), CircleShape)
                    .padding(4.dp)
            ) {
                LanguagePill(stringResource(Res.string.today_lang_en), selected = language == "EN", onClick = onLanguageToggle)
                LanguagePill(stringResource(Res.string.today_lang_fa), selected = language == "FA", onClick = onLanguageToggle)
            }
            IconButton(onClick = onSettingsClick) {
                Icon(
                    painter = painterResource(Res.drawable.settings),
                    contentDescription = stringResource(Res.string.cd_settings),
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun LanguagePill(label: String, selected: Boolean, onClick: () -> Unit) {
    val bg = if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
    val fg = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
    XText(
        text = label,
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold),
        color = fg,
        modifier = Modifier
            .clip(CircleShape)
            .background(bg)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 2.dp)
    )
}
```

---

### TodayContent (LazyColumn)

```kotlin
LazyColumn(
    contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
    verticalArrangement = Arrangement.spacedBy(24.dp)
) {
    item { TodaysMatchesSection(uiModel.matches, onMatchClick, onViewAllMatches) }
    item { FollowingSection(uiModel.followingTeams, onTeamClick) }
    item { UpcomingSection(uiModel.upcomingMatches, onMatchClick, onViewAllUpcoming) }
    item { ExploreSection(onMatchesClick, onGroupsClick, onTeamsClick, onBracketClick) }
}
```

---

### TodaysMatchesSection — LiveMatchCard / UpcomingTodayCard

```kotlin
@Composable
private fun TodaysMatchesSection(matches: List<MatchDto>, onMatchClick: (MatchDto) -> Unit, onViewAll: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionHeader(
            title = stringResource(Res.string.today_matches_title),
            actionLabel = stringResource(Res.string.today_view_all_label),
            onAction = onViewAll,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(matches) { match -> MatchCard(match, onClick = { onMatchClick(match) }) }
        }
    }
}

@Composable
private fun MatchCard(match: MatchDto, onClick: () -> Unit) {
    XCard(
        modifier = Modifier.width(300.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = if (match.isLive) 0.5f else 0.3f))
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                GroupBadge(match.group, faded = !match.isLive)
                if (match.isLive) LiveBadge(match.liveMinuteLabel) else KickoffBadge(match.kickoffTime)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround, verticalAlignment = Alignment.CenterVertically) {
                TeamColumn(match.homeTeam, faded = !match.isLive)
                if (match.isLive) {
                    ScoreRow(match.homeScore, match.awayScore)
                } else {
                    XText(
                        text = stringResource(Res.string.today_vs_label),
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black),
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                    )
                }
                TeamColumn(match.awayTeam, faded = !match.isLive)
            }
            StadiumRow(match.stadiumName, match.stadiumLocation)
        }
    }
}

@Composable
private fun ScoreRow(home: Int?, away: Int?) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
        XText("$home", style = MaterialTheme.typography.displaySmall.copy(fontSize = 36.sp, fontWeight = FontWeight.Black), color = MaterialTheme.colorScheme.onSurface)
        XText("—", style = MaterialTheme.typography.displaySmall.copy(fontSize = 24.sp, fontWeight = FontWeight.Light), color = MaterialTheme.colorScheme.outlineVariant)
        XText("$away", style = MaterialTheme.typography.displaySmall.copy(fontSize = 36.sp, fontWeight = FontWeight.Black), color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun TeamColumn(team: TeamDto, faded: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AsyncImage(
            url = team.flagUrl,
            loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
            contentDescription = team.name,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                .alpha(if (faded) 0.8f else 1f)
        )
        XText(team.code, style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Black))
    }
}

@Composable
private fun GroupBadge(group: String, faded: Boolean) {
    XText(
        text = stringResource(Res.string.today_group_label_template, group),
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if (faded) 0.5f else 1f))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}

@Composable
private fun KickoffBadge(time: String) {
    XText(
        text = time,
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Black),
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.8f))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}

@Composable
private fun StadiumRow(name: String, location: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f)))
            .padding(top = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(Res.drawable.location_on),
            contentDescription = stringResource(Res.string.cd_location),
            modifier = Modifier.size(14.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.width(6.dp))
        XText(
            text = stringResource(Res.string.today_stadium_template, name, location),
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
```

---

### LiveBadge (pulsing)

```kotlin
@Composable
private fun LiveBadge(minuteLabel: String?) {
    val reducedMotion = rememberReducedMotion()
    val alpha = if (reducedMotion) {
        1f
    } else {
        rememberInfiniteTransition(label = "live_pulse").animateFloat(
            initialValue = 1f, targetValue = 0.5f,
            animationSpec = infiniteRepeatable(XMotion.pulseSpec, RepeatMode.Reverse),
            label = "live_dot_alpha"
        ).value
    }
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(XTheme.Colors.Danger.copy(alpha = 0.3f))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(6.dp).clip(CircleShape).background(XTheme.Colors.Danger.copy(alpha = alpha)))
        XText(
            text = stringResource(Res.string.today_live_template, minuteLabel.orEmpty()),
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Black),
            color = XTheme.Colors.Danger
        )
    }
}
```

---

### FollowingSection — TeamChip

```kotlin
@Composable
private fun FollowingSection(teams: List<FollowingTeamDto>, onTeamClick: (FollowingTeamDto) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        XText(
            text = stringResource(Res.string.today_following_title),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        if (teams.isEmpty()) {
            XText(
                text = stringResource(Res.string.today_following_empty),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(teams) { item -> TeamChip(item, onClick = { onTeamClick(item) }) }
            }
        }
    }
}

@Composable
private fun TeamChip(item: FollowingTeamDto, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .widthIn(min = 160.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            url = item.team.flagUrl,
            loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
            contentDescription = item.team.name,
            modifier = Modifier.size(40.dp).clip(CircleShape)
        )
        Column {
            XText(item.team.code, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black))
            XText(
                text = stringResource(Res.string.today_following_subtitle_template, item.nextOpponentCode, item.nextMatchDateLabel),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
```

---

### UpcomingSection — UpcomingMatchRow

```kotlin
@Composable
private fun UpcomingSection(matches: List<MatchDto>, onMatchClick: (MatchDto) -> Unit, onViewAll: () -> Unit) {
    Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(
            title = stringResource(Res.string.today_upcoming_title),
            actionLabel = stringResource(Res.string.today_view_all_label),
            onAction = onViewAll
        )
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            matches.forEach { match -> UpcomingMatchRow(match, onClick = { onMatchClick(match) }) }
        }
    }
}

@Composable
private fun UpcomingMatchRow(match: MatchDto, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f), RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            XText(match.matchDateLabel, style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Black))
            XText(match.kickoffTime, style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FlagTeamLabel(match.homeTeam)
            XText(stringResource(Res.string.today_vs_label), style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.outlineVariant)
            FlagTeamLabel(match.awayTeam)
        }
        XText(
            text = stringResource(Res.string.today_group_label_template, match.group),
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.05).em),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                .padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun FlagTeamLabel(team: TeamDto) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        XText(team.code, style = MaterialTheme.typography.labelSmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Black))
        AsyncImage(
            url = team.flagUrl,
            loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
            contentDescription = team.name,
            modifier = Modifier.size(width = 24.dp, height = 16.dp).clip(RoundedCornerShape(2.dp))
        )
    }
}
```

---

### ExploreSection — QuickLinkCard grid

```kotlin
@Composable
private fun ExploreSection(onMatchesClick: () -> Unit, onGroupsClick: () -> Unit, onTeamsClick: () -> Unit, onBracketClick: () -> Unit) {
    Column(modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 32.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        XText(
            text = stringResource(Res.string.today_explore_title),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.heightIn(max = 200.dp)
        ) {
            item { QuickLinkCard(Res.drawable.sports_soccer_local, stringResource(Res.string.today_quicklink_matches), onMatchesClick) }
            item { QuickLinkCard(Res.drawable.grid_view, stringResource(Res.string.today_quicklink_groups), onGroupsClick) }
            item { QuickLinkCard(Res.drawable.groups, stringResource(Res.string.today_quicklink_teams), onTeamsClick) }
            item { QuickLinkCard(Res.drawable.account_tree, stringResource(Res.string.today_quicklink_bracket), onBracketClick) }
        }
    }
}

@Composable
private fun QuickLinkCard(icon: DrawableResource, label: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .clickable(onClick = onClick)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painter = painterResource(icon), contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        XText(label, style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Black))
    }
}
```

> **Note**: "Matches" quick-link reuses the chrome `sports_soccer` icon — implementer resolves to `DesignSystemResources.drawable.sports_soccer` (the `Res.drawable.sports_soccer_local` placeholder above is illustrative; use the manifest's actual reference).

---

## UiModel

```kotlin
data class TodayUiModel(
    val language: String = "EN",
    val dataState: UiState<TodayDto> = UiState.Uninitialized,
)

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

data class TeamDto(val code: String, val name: String, val flagUrl: String)

data class FollowingTeamDto(val team: TeamDto, val nextOpponentCode: String, val nextMatchDateLabel: String)
```

`uiModel.matches` (Today's Matches carousel) holds the live + upcoming-today entries; `uiModel.upcomingMatches` holds the Upcoming list rows.

---

## String Inventory (Rule 12)

| Key | Value (English) |
|-----|-----------------|
| `today_app_name` | KICKOFF 26 |
| `today_lang_en` | EN |
| `today_lang_fa` | FA |
| `cd_settings` | Settings |
| `today_matches_title` | Today's Matches |
| `today_view_all_label` | View All |
| `today_live_template` | LIVE %1$s |
| `today_group_label_template` | GROUP %1$s |
| `cd_location` | Location |
| `today_stadium_template` | %1$s, %2$s |
| `today_following_title` | Following |
| `today_following_empty` | Star teams to follow them here |
| `today_following_subtitle_template` | vs %1$s · %2$s |
| `today_upcoming_title` | Upcoming |
| `today_vs_label` | VS |
| `today_explore_title` | Explore |
| `today_quicklink_matches` | Matches |
| `today_quicklink_groups` | Groups |
| `today_quicklink_teams` | Teams |
| `today_quicklink_bracket` | Bracket |

---

## Motion

| Element | Family | Compose primitive | Params | Magnitude | Target file |
|---------|--------|-------------------|--------|-----------|-------------|
| LIVE dot pulse | Loading/Attention loop | `rememberInfiniteTransition` + `animateFloat` | 2000ms / ease-in-out / Forever / auto-start | alpha 1.0 ↔ 0.5 | `feature/today/.../presentation/ui/motion/TodayMotion.kt` |

**Reduced motion**: gated by `rememberReducedMotion()` — static alpha 1.0 when reduced.
**Dropped**: `hover:bg-surface-variant/50` + `active:scale-95`/`active:scale-90` (settings, quick-links, nav items), `hover:text-primary` (inactive nav), all `transition-*`/`duration-200`.

---

## Loading State

`UiState.Loading` → `AppLoadingState()` from `thisissadeghi.kickoff.designsystem.app`
Shared screen: `.claude/docs/_shared/designs/loading.png`

## Failed State

`UiState.Failed` → `AppErrorState(title, message, onRetry = viewModel::retry)` from `thisissadeghi.kickoff.designsystem.app`
Shared screen: `.claude/docs/_shared/designs/failed.png`

---

## Post-Implementation Checklist

- [ ] **Global font swap**: download Public Sans (regular/medium/bold) into `:core:designsystem`'s `composeResources/font/`, rewire `XFontFamily()` in `XTheme.kt` (replaces Outfit project-wide — re-verify `home` after swap)
- [ ] Run `download_assets.py` (full) for the 7 domain icons (`feature/today/.../drawable/`) + `sports_soccer` (already present from `home`, verify path)
- [ ] Wire `TeamDto.flagUrl` to data layer for all 13 teams (7 used at 40dp circle, 6 at 24×16 `rounded-sm`)
- [ ] Resolve **Navigation Update** (4-tab Today/Matches/Groups/Teams vs `home`'s 3-tab Home/Matches/Profile) — update `TopLevelDestination` + `XNavigationBar` in `App.kt`
- [ ] Verify LIVE pulse respects `Reduce Motion` OS setting
- [ ] Verify EN/FA toggle drives `LanguageController.setLanguage(...)` and RTL layout
- [ ] Verify Following empty state renders `today_following_empty` when `followingTeams` is empty
- [ ] Run `/verify-ui today` after implementation
