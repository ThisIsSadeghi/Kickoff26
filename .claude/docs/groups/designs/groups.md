# Groups - Streamlined View

**Approved**: 2026-06-14

## Design Description

WC2026 "Groups" tab — group standings + fixtures, streamlined per review feedback (removed top-bar avatar, "Best 3rd advance line" callout, "LIVE TABLE" badge, "MATCHDAY 3" badge; standings shown as one continuous table; all group fixtures shown, live/newest first):
- Top app bar: grid icon (leading), "GROUPS" title, search icon (trailing) — no avatar
- Group selector: horizontal Group A/B/C/D tab pills (Group A selected)
- "Standings: Group A" header + continuous 4-row table (Team, P, W, D, L, GD, Pts): MEX 3-2-1-0 +3 7pts, BRA 3-1-1-1 +1 4pts, CRO 3-1-1-1 0 4pts, GHA 3-0-1-2 -6 1pt
- "Group fixtures" header + vertical list of 3 fixture cards, newest/live first:
  1. CRO 1-1 GHA — LIVE, 54' badge + TV icon
  2. MEX 2-1 BRA — FT, with chevron (tappable → match detail)
  3. MEX vs GHA — upcoming, "JUNE 24" / "18:00" pill + calendar icon
- Shared bottom navigation (Today / Matches / Groups active / Teams)

## Visual Specifications
- Colors: dark-theme M3 roles (background, surface, surfaceVariant, onSurface, onSurfaceVariant, primary, primaryContainer, onPrimaryContainer, outlineVariant) — see Color Audit below
- Typography: Public Sans (matches `today`/`matches` — see Typography Audit)
- Layout: 16dp horizontal margins, group-pill row scrolls horizontally, standings rendered as one full-width table card (no divider/badge), fixture cards stacked vertically with consistent spacing
- Components: top app bar (grid icon + title + search icon), group tab pills, standings table, fixture cards (live / finished / upcoming variants), shared bottom nav

## Screenshots
- Success: `groups.png`
- Loading: `.claude/docs/_shared/designs/loading.png` (shared)
- Failed: `.claude/docs/_shared/designs/failed.png` (shared)

<!-- COLOR_AUDIT:BEGIN -->
## Color Audit

Default theme for design: dark

### Defined M3 Roles (already in XDarkColors)
| Role | Hex (inventory) | Usage in Design |
|------|-----------------|-----------------|
| background | #0A1209 | screen background, top app bar bg, sticky group-selector bg @95%, upcoming-fixture time pill bg @50%/80% |
| surface | #141E12 | standings table card, fixture cards, bottom nav bg |
| surfaceVariant | #1E3020 | inactive group tab pills (B–H), standings table header row bg @30% |
| onSurface | #E2EEDF | "Standings: Group A" / "Group fixtures" headers, CRO/GHA Pts cells, live/finished score digits, "18:00" time text |
| onSurfaceVariant | #A5C0A0 | search icon, table header labels, "FT" badge, "June 24" label, calendar icon, bottom-nav inactive icons/labels |
| primary | #86E8AB | grid icon, "GROUPS" title, MEX/BRA leading row-accent stripes, PTS column header + MEX Pts value, finished-match MEX score digit, stadium icon |
| onPrimary | #003919 | active "Group A" pill text |
| primaryContainer | #005227 | active "Group A" pill bg, MEX/BRA table-row tint (@10–20%), LIVE-fixture score pill bg @30%, active bottom-nav tab bg |
| onPrimaryContainer | #C8FFD7 | active bottom-nav tab icon + label |
| outlineVariant | #2E4A2C | card/table/fixture borders, row dividers, group-selector divider, score-pill borders, flag-square borders |
| error | #FFB4AB | LIVE badge bg, GHA GD value ("-6") |
| onError | #690005 | LIVE badge text + pulsing dot |
| tertiary | #4FC3F7 | live-fixture score separator "-" |

### Missing M3 Roles (must add to BOTH XLightColors and XDarkColors before implementation)
| Role | Active Scheme Hex | Counterpart Scheme Hex | Usage in Design |
|------|-------------------|------------------------|-----------------|
| (none) | | | |

### Custom Colors (XTheme.Colors.* — justified exceptions only)
| Name | Hex | Justification |
|------|-----|---------------|
| (none) | | LIVE badge uses `error`/`onError` directly (already-defined M3 roles), matching `matches`' precedent — not `today`'s custom `Danger`. The small flag-square placeholders (bg-green-900/yellow-600/red-800/yellow-900) are decorative AsyncImage placeholders, replaced at runtime by the flag image — no role mapping needed. |
<!-- COLOR_AUDIT:END -->

<!-- TYPOGRAPHY_AUDIT:BEGIN -->
## Typography Audit

**Design typeface**: Public Sans (route: css2-static; weights 400/700)
**Theme font**: Public Sans (XFontFamily) — **matches current**

### Text node → M3 role
| Node (usage) | M3 Role | Measured (size/weight) | Override needed? |
|--------------|---------|------------------------|------------------|
| "GROUPS" title | titleLarge | 22sp / 700 Bold, uppercase, tracking-tight | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Group tab pill (active "Group A") | labelLarge | 14sp / 700 Bold | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Group tab pill (inactive B–H) | labelLarge | 14sp / 600 SemiBold | yes — `.copy(fontWeight = FontWeight.SemiBold)` |
| "Standings: Group A" header | titleMedium | 16sp / 700 Bold, tracking-wide | yes — `.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.025.em)` |
| Standings table header row (#/Team/MP/W/D/L/GF/GA/GD/PTS) | labelSmall | 10sp / 700 Bold, uppercase, tracking-tighter | yes — `.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.05).em)` |
| Standings table team code (MEX/BRA/CRO/GHA) | bodyMedium | 14sp / 700 Bold | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Standings table numeric cell (MP/W/D/L/GF/GA/GD) | bodyMedium | 14sp / 500 Medium | no |
| Standings table PTS cell | bodyMedium | 14sp / 700 Bold, primary or onSurface | yes — `.copy(fontWeight = FontWeight.Bold)` |
| "Group fixtures" header | titleLarge | 20sp / 700 Bold | yes — `.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold)` |
| Fixture card team code (CRO/GHA/MEX/BRA) | titleMedium | 18sp / 700 Bold | yes — `.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold)` |
| LIVE badge text ("Live 54'") | labelSmall | 8sp / 900 Black, uppercase | yes — `.copy(fontSize = 8.sp, fontWeight = FontWeight.Black)` |
| Score digit (live/finished, "1"/"2") | headlineSmall | 24sp / 800 ExtraBold | yes — `.copy(fontWeight = FontWeight.ExtraBold)` |
| Live score separator "-" | labelLarge | 12sp / 700 Bold, tertiary, tracking-widest | yes — `.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.1.em)` |
| "FT" label | labelLarge | 12sp / 700 Bold, onSurfaceVariant | yes — `.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold)` |
| "June 24" date label | labelLarge | 12sp / 700 Bold, uppercase, onSurfaceVariant | yes — `.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold)` |
| "18:00" kickoff-time pill | titleLarge | 20sp / 900 Black, tracking-tighter | yes — `.copy(fontSize = 20.sp, fontWeight = FontWeight.Black, letterSpacing = (-0.05).em)` |
| Bottom nav label | labelSmall | 10sp / 700 Bold, uppercase, tracking-tighter | yes — `.copy(fontSize = 10.sp, letterSpacing = (-0.05).em)` |
<!-- TYPOGRAPHY_AUDIT:END -->

<!-- MOTION_AUDIT:BEGIN -->
## Motion Audit

**Motion present**: yes

### Kept motion → Compose
| Element | Family | Compose primitive | Params (dur/easing/repeat/trigger) | Magnitude | Target file |
|---------|--------|-------------------|------------------------------------|-----------|-------------|
| LIVE badge pulse (`animate-pulse-soft`, CRO 1-1 GHA fixture card) | Loading/Attention loop | `rememberInfiniteTransition` + `animateFloat` (alpha) | dur: 2000ms / ease-in-out (cubic-bezier 0.4,0,0.6,1) / Forever / auto-start | opacity 1.0↔0.5 | feature `motion/GroupsMotion.kt` |

**Reduced motion**: gated by `rememberReducedMotion()` (DS `XMotion.kt` — `expect/actual`, reads OS setting). Durations/easings via `XMotion` tokens, not ad-hoc `tween(<literal>)`.

**Dropped (interaction + web-only)**: `hover:opacity-80` + `cursor-pointer` (grid icon), `hover:bg-outline-variant` (inactive group pills B–H), `active:scale-95` (active group pill, all 3 fixture cards), `group-hover:opacity-100` (chevron on finished-match card), `hover:text-primary` (inactive bottom-nav items), `active:scale-90` (bottom-nav buttons), `transition-all`/`transition-opacity`/`transition-transform`/`transition-colors`/`duration-150` (all interaction transitions).
<!-- MOTION_AUDIT:END -->
