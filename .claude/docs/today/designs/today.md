# Today Screen

**Approved**: 2026-06-10

## Design Description

WC2026 "Today" home tab — replaces the prior countdown-centric hero now that the tournament is underway. Dark stadium-night theme:
- Top app bar inherits home's chrome: "KICKOFF 26" wordmark + soccer-ball icon (primary), trailing EN/FA language-toggle pill + settings gear (added for this screen)
- "Today's Matches" promoted to the centerpiece — horizontal-scroll, ~300dp-wide cards: a LIVE match (group badge, pulsing LIVE dot + elapsed minute, large score, team flags/codes, stadium) and an upcoming-today match (kickoff-time badge, "VS", team flags/codes, stadium)
- "Following" strip — horizontal team chips (flag, code, next-match summary)
- "Upcoming" — vertical list of match rows (date/time, team flags/codes, "vs", group badge, stadium)
- "Explore" quick-links grid — Matches / Groups / Teams / Bracket
- Bottom navigation (Today active, Matches, Groups, Teams)

## Visual Specifications

- Colors: all XDarkColors M3 roles already defined (background, surface, surfaceVariant, onSurface, onSurfaceVariant, primary, primaryContainer, onPrimaryContainer, outlineVariant) + XTheme.Colors.Danger (#FF6B6B) for the LIVE badge
- Typography: Public Sans (one-time global font swap from Outfit — see Typography Audit)
- Layout: 16dp horizontal margins, 24dp section spacing, scrollable vertically; match/list cards use 24dp corner radius (override vs Shapes.large=20dp)
- Components: top app bar (inherited + EN/FA toggle + settings), horizontal-scroll match cards, team chips, vertical match-row list, quick-link grid, bottom nav

## Screenshots
- Success: `today.png`
- Loading: `.claude/docs/_shared/designs/loading.png` (shared)
- Failed: `.claude/docs/_shared/designs/failed.png` (shared)

<!-- COLOR_AUDIT:BEGIN -->
## Color Audit

Default theme for design: dark

### Defined M3 Roles (already in XDarkColors)
| Role | Hex (inventory) | Usage in Design |
|------|-----------------|-----------------|
| background | #0A1209 | screen background, top bar bg @ 40% |
| surface | #141E12 | match cards, team chips, upcoming rows, bottom nav |
| surfaceVariant | #1E3020 | EN/FA toggle bg, group/badge pills, quick-link chip bg |
| onSurface | #E2EEDF | section headers, score digits, settings icon |
| onSurfaceVariant | #A5C0A0 | muted labels, stadium text, team codes, time/group badges, "VS" |
| primary | #86E8AB | wordmark + icon, "EN" active toggle text, "View All" links, quick-link icons |
| primaryContainer | #005227 | "EN" toggle active bg, active bottom-nav tab bg |
| onPrimaryContainer | #C8FFD7 | active bottom-nav tab icon + label |
| outlineVariant | #2E4A2C | card borders (@ 20–50% alpha), top-bar border, score separator, dividers |

### Missing M3 Roles (must add to BOTH XLightColors and XDarkColors before implementation)
| Role | Active Scheme Hex | Counterpart Scheme Hex | Usage in Design |
|------|-------------------|------------------------|-----------------|
| (none — tertiary already added during `home`) | | | |

### Custom Colors (XTheme.Colors.* — justified exceptions only)
| Name | Hex | Justification |
|------|-----|---------------|
| Danger | #FF6B6B | LIVE badge dot/text/bg (inventory shows Tailwind red-400/red-500/red-900 — drift; Danger is the existing semantic match, already defined in XTheme.Colors). Note: `home`'s LIVE badge uses `tertiary` (#4FC3F7, sky-blue) — this is a cross-screen LIVE-badge color divergence the user may want to reconcile later. |
<!-- COLOR_AUDIT:END -->

<!-- TYPOGRAPHY_AUDIT:BEGIN -->
## Typography Audit

**Design typeface**: Public Sans (route: css2-static; weights 400/500/700 — same 3-weight static pattern as current Outfit)
**Theme font**: Outfit (XFontFamily) — **swap required**

> **Font swap**: design uses Public Sans, theme ships Outfit. Source: `.claude/docs/today/designs/extracted/fonts.json` (css2 `Public+Sans:wght@300;400;500;600;700;800;900`). User confirmed: accept as a one-time global font swap (affects all features, including `home`).

### Text node → M3 role
| Node (usage) | M3 Role | Measured (size/weight) | Override needed? |
|--------------|---------|------------------------|------------------|
| "KICKOFF 26" wordmark | titleLarge | 20sp / 900 Black (chrome-inherited from `home`) | yes — `.copy(fontWeight = FontWeight.Black)` |
| EN/FA toggle text | labelSmall | 10sp / 700 Bold | yes — `.copy(fontSize = 10.sp)` |
| Section headers ("Today's Matches", "Following", "Upcoming", "Explore") | titleMedium | 18sp / 700 Bold | yes — `.copy(fontWeight = FontWeight.Bold)` |
| "View All" link | labelLarge | 14sp / 700 Bold | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Group badge ("GROUP E/F/A/B/C") | labelSmall | 10sp / 900 Black | yes — `.copy(fontWeight = FontWeight.Black)` |
| "LIVE 67'" badge text | labelSmall | 10sp / 900 Black | yes — `.copy(fontWeight = FontWeight.Black)` |
| Team code (ARG/FRA, live+upcoming cards) | bodyMedium | 14sp / 900 Black | yes — `.copy(fontSize = 14.sp, fontWeight = FontWeight.Black)` |
| Score "2 — 1" digits | displaySmall | 36sp / 900 Black | yes — `.copy(fontSize = 36.sp, fontWeight = FontWeight.Black)` |
| Score separator "—" | displaySmall | 24sp / 300 Light, outlineVariant | yes — `.copy(fontSize = 24.sp, fontWeight = FontWeight.Light)` |
| "VS" (upcoming card, large) | headlineSmall | 24sp / 900 Black @ 40% alpha | yes — `.copy(fontWeight = FontWeight.Black)` |
| "18:00" kickoff-time badge | labelMedium | 12sp / 900 Black | yes — `.copy(fontWeight = FontWeight.Black)` |
| Stadium name + location row | bodySmall | 10sp / 500 Medium | yes — `.copy(fontSize = 10.sp, fontWeight = FontWeight.Medium)` |
| Following chip team code (GER/USA/KOR) | labelSmall | 12sp / 900 Black | yes — `.copy(fontWeight = FontWeight.Black)` |
| Following chip subtitle ("vs ARG · Jun 18") | labelSmall | 10sp / 400 Normal, onSurfaceVariant | no |
| Upcoming row date ("Tomorrow" / "Jun 14") | bodyMedium | 14sp / 900 Black | yes — `.copy(fontWeight = FontWeight.Black)` |
| Upcoming row time ("14:00") | labelSmall | 11sp / 700 Bold | yes — `.copy(fontSize = 11.sp)` |
| Upcoming row team code (CAN/ESP/NED/CHN/POR/AUS) | labelSmall | 12sp / 900 Black | yes — `.copy(fontWeight = FontWeight.Black)` |
| Upcoming row "VS" | labelSmall | 10sp / 700 Bold, outlineVariant | no |
| Upcoming row group badge | labelSmall | 9sp / 700 Bold | yes — `.copy(fontSize = 9.sp)` |
| Quick-link label (Matches/Groups/Teams/Bracket) | bodyMedium | 14sp / 900 Black | yes — `.copy(fontWeight = FontWeight.Black)` |
| Bottom nav label | labelSmall | 10sp / 700 Bold, uppercase, letter-spacing 0.1em | yes — `.copy(fontSize = 10.sp, letterSpacing = 1.sp)` |
<!-- TYPOGRAPHY_AUDIT:END -->

<!-- MOTION_AUDIT:BEGIN -->
## Motion Audit

**Motion present**: yes

### Kept motion → Compose
| Element | Family | Compose primitive | Params (dur/easing/repeat/trigger) | Magnitude | Target file |
|---------|--------|-------------------|------------------------------------|-----------|-------------|
| LIVE dot pulse (Today's Matches live card) | Loading/Attention loop | `rememberInfiniteTransition` + `animateFloat` (alpha) | dur: 2000ms / ease-in-out (cubic-bezier 0.4,0,0.6,1) / Forever / auto-start | opacity 1.0↔0.5 | feature `motion/TodayMotion.kt` |

**Reduced motion**: gated by `rememberReducedMotion()` (DS `XMotion.kt` — `expect/actual`, reads OS setting). Durations/easings via `XMotion` tokens, not ad-hoc `tween(<literal>)`.

**Dropped (interaction + web-only)**: `hover:bg-surface-variant/50` + `active:scale-95`/`active:scale-90` (settings button, quick-link chips, bottom-nav items), `hover:text-primary` (inactive nav items), `transition-colors`/`transition-transform`/`transition-all`/`duration-200` (all interaction transitions).
<!-- MOTION_AUDIT:END -->
