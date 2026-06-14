# Teams Screen

**Approved**: 2026-06-14

## Design Description

WC2026 "Teams" tab. Dark stadium-night theme, chrome matches `today`/`matches`/`groups` exactly:
- Top app bar: soccer-ball icon + "KICKOFF26" wordmark (primary, uppercase, black/900, tight tracking), trailing search icon + star_outline icon (favorites toggle)
- Filter row: horizontal-scroll chip row — **All** (active, filled-primary pill, bold) + group letters **A–L** (12 chips, inactive `surface-variant` pill w/ `outline-variant` border, medium weight)
- Team grid grouped into **GROUP A / GROUP B / GROUP C** sections (uppercase, black/900, `on-surface-variant`, wide tracking), each a `grid-cols-2 gap-4` of team cards:
  - Card: `surfaceContainer` bg, 24dp corners, 16dp padding, centered column
    - top-left: group-letter badge (24dp circle, `secondary-container` bg, `on-secondary-container` text, bold 10sp)
    - top-right: star icon (favorite toggle) — **Canada** is favorited (filled/gold `secondary`, FILL:1); the other 5 cards are unfavorited (outline, `on-surface-variant` @40%)
    - team flag image (full width, 64dp tall, 16dp corners, shadow)
    - team name (`on-surface`, bold 14sp) + country code (`on-surface-variant`, medium 12sp, uppercase, widest tracking)
  - 6 cards across the 3 groups: Group A — Canada/CAN, United States/USA; Group B — Mexico/MEX, England/ENG; Group C — Argentina/ARG, France/FRA
- **Empty state** (favorites view, simplified chrome — top bar only, no filter row / groups): centered layout — large outline star icon (60sp, `on-surface-variant` @40%), "No favorite teams yet" (bold, `on-surface-variant`), "Tap the star on a team to add it to your favorites" (small, `on-surface-variant` @40%)
- Bottom nav: Today / Matches / Groups / **Teams (active)** — `groups` icon FILL:1 in a `primary-container` pill, pixel-identical to the other features' nav (app-shell chrome, see blueprint)

## Visual Specifications

- Colors: all M3 roles already defined in `XDarkColors` (background, surface, surfaceContainer, surfaceVariant, onSurface, onSurfaceVariant, primary, onPrimary, primaryContainer, onPrimaryContainer, secondary, secondaryContainer, onSecondaryContainer, outlineVariant) — see Color Audit
- Typography: Public Sans, app-global type scale already in place (see Typography Audit) — no swap needed
- Layout: 16dp horizontal margins (`px-4`); top app bar 64dp; filter chips = `CircleShape` pill, 20dp/8dp padding, 8dp gap, horizontal-scroll row; group section header 12sp/900 uppercase with 0.2em tracking and 16dp bottom margin; team cards = 2-col grid, 16dp gap, `surfaceContainer` bg, 24dp corners, 16dp padding; flag image 64dp tall, 16dp corners, full width, ~4dp shadow; group-letter badge + star icon both `absolute` top corners (8dp inset)
- Components: `XTopAppBar` (chrome-shared), horizontal-scroll filter chip row (`XChip`-style pills), per-group section header + 2-col team-card grid (`LazyVerticalGrid` or grouped `Row`s), team card (badge overlay + star toggle overlay + `AsyncImage` flag + name/code column), empty state (icon + title + subtitle), bottom nav (app-shell, Integration Point 5 — see blueprint)

## Screenshots
- Success: `teams.png`
- Loading: `.claude/docs/_shared/designs/loading.png` (shared)
- Failed: `.claude/docs/_shared/designs/failed.png` (shared)
- Empty: `teams_empty.png`

<!-- COLOR_AUDIT:BEGIN -->
## Color Audit

Default theme for design: dark

### Defined M3 Roles (already in XDarkColors)
| Role | Hex (inventory) | Usage in Design |
|------|-----------------|-----------------|
| background | #0A1209 | screen background, top bar bg |
| surface | #141E12 | bottom nav bg |
| surfaceContainer | #192317 | team card backgrounds (all 6 cards) |
| surfaceVariant | #1E3020 | inactive filter chips (A–L) bg |
| onSurface | #E2EEDF | team name text |
| onSurfaceVariant | #A5C0A0 | "GROUP A/B/C" headers, country-code text, inactive filter-chip text, unfavorited star icons @40%, top-bar search/star_outline icons, empty-state icon + texts, inactive bottom-nav labels |
| primary | #86E8AB | wordmark icon + "KICKOFF26" title, "All" chip bg |
| onPrimary | #003919 | "All" chip text |
| primaryContainer | #005227 | active bottom-nav tab bg |
| onPrimaryContainer | #C8FFD7 | active bottom-nav tab icon + label |
| secondaryContainer | #4C4700 | group-letter badge bg (A/B/C) |
| onSecondaryContainer | #FFE264 | group-letter badge text |
| secondary | #FFD700 | favorited (Canada) star icon |
| outlineVariant | #2E4A2C | top-bar border, filter-chip borders, bottom-nav border |

> `outline`, `error`, `errorContainer`, `onError`, `onErrorContainer`, `tertiary` appear in the Tailwind color config (shared design-system palette) but have no visual usage in the selected teams states.

### Missing M3 Roles (must add to BOTH XLightColors and XDarkColors before implementation)
| Role | Active Scheme Hex | Counterpart Scheme Hex | Usage in Design |
|------|-------------------|------------------------|-----------------|
| (none — all roles already defined) | | | |

### Custom Colors (XTheme.Colors.* — justified exceptions only)
| Name | Hex | Justification |
|------|-----|---------------|
| (none) | | The card background `bg-[#192317]` maps directly to the already-defined `surfaceContainer` role (#192317 exact match) — no custom color needed. |
<!-- COLOR_AUDIT:END -->

<!-- TYPOGRAPHY_AUDIT:BEGIN -->
## Typography Audit

**Design typeface**: Public Sans (body/display/headline/label, per Tailwind `fontFamily` config — single family)
**Theme font**: Public Sans (`XFontFamily()` → `public_sans_regular/medium/bold`) — **matches current**

> No font swap needed. Same precedent as `today`/`matches`/`home`/`groups` — one project-wide Public Sans family across all M3 roles, weight/size differences handled via per-node `.copy(...)` overrides below.

### Text node → M3 role
| Node (usage) | M3 Role | Measured (size/weight) | Override needed? |
|--------------|---------|------------------------|------------------|
| "KICKOFF26" wordmark | titleLarge | 20sp / 900 Black, uppercase, tracking -0.05em | yes — `.copy(fontWeight = FontWeight.Black, letterSpacing = (-1).sp)` |
| "All" filter chip (active) | labelLarge | 14sp / 700 Bold, tracking 0.025em | yes — `.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.35.sp)` |
| "A"–"L" filter chips (inactive) | labelLarge | 14sp / 500 Medium, tracking 0.025em | yes — `.copy(letterSpacing = 0.35.sp)` |
| Group header ("GROUP A/B/C") | labelSmall | 12sp / 900 Black, uppercase, tracking 0.2em | yes — `.copy(fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 2.4.sp)` |
| Group-letter badge ("A"/"B"/"C") | labelSmall | 10sp / 700 Bold | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Team name ("Canada"/"United States"/…) | bodyMedium | 14sp / 700 Bold | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Team code ("CAN"/"USA"/…) | labelMedium | 12sp / 500 Medium, uppercase, tracking 0.1em | yes — `.copy(letterSpacing = 1.2.sp)` |
| "No favorite teams yet" (empty) | titleMedium | 18sp / 700 Bold | yes — `.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold)` |
| Empty subtitle ("Tap the star on a team…") | bodyMedium | 14sp / 400 Normal | no |
| Bottom nav label (inactive) | labelSmall | 10sp / 500 Medium, tracking 0.025em | yes — `.copy(fontSize = 10.sp, letterSpacing = 0.25.sp)` (chrome-inherited) |
| Bottom nav label (active "Teams") | labelSmall | 10sp / 700 Bold, tracking 0.025em | yes — `.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.25.sp)` (chrome-inherited) |
<!-- TYPOGRAPHY_AUDIT:END -->

<!-- MOTION_AUDIT:BEGIN -->
## Motion Audit

**Motion present**: no — static design

### Kept motion → Compose
| Element | Family | Compose primitive | Params (dur/easing/repeat/trigger) | Magnitude | Target file |
|---------|--------|-------------------|------------------------------------|-----------|-------------|
| (none) | | | | | |

**Reduced motion**: n/a — no motion to gate.

**Dropped (interaction + web-only)**: `hover:opacity-80` + `transition-opacity` + `active:scale-95` (top-bar search/star_outline buttons); `hover:bg-surface-variant/50` + `transition-all` + `active:scale-95` (bottom-nav items, incl. active "Teams" tab).
<!-- MOTION_AUDIT:END -->
