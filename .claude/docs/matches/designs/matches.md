# Matches Screen

**Approved**: 2026-06-11

## Design Description

WC2026 "Matches" (fixtures) tab. Dark stadium-night theme, chrome matches `today`/`home` exactly:
- Top app bar: soccer-ball icon + "MATCHES" wordmark (primary, uppercase, extrabold), trailing search icon + star (favorites filter toggle)
- Segmented control directly under the bar: **Group Stage** (default, filled-primary pill) | **Knockout**
- **Group Stage view**:
  - Sticky horizontal matchday chips (Matchday 1–4; active = primary-container pill)
  - Sticky horizontal group filter chips (A–F; active "A" = filled primary, inactive = surface + outline-variant border)
  - Vertical fixtures list grouped under date headers ("Friday, June 12" / "Saturday, June 13")
  - Match card: home flag+code+name, center score/status, away flag+code+name, group badge (top-left), star favorite (top-right), stadium row (location_on icon + name)
    - **LIVE**: large score (primary), pulsing "● Live 67'" pill (error/error-container)
    - **FINISHED**: muted score (on-surface-variant), "FT" badge (surface-variant pill), filled gold star (favorited)
    - **UPCOMING**: large kickoff time (primary, e.g. "21:00"/"14:00"), "VS" separator
- **Knockout view** (second segment, same chrome): horizontal-scroll bracket, 5 columns (Round of 32 → Round of 16 → Quarter-Finals → Semi-Finals → Final), 48dp gaps, bracket-connector lines (border-only L-shapes) linking each tie to its next-round slot
  - Round of 32: 8 compact tie cards (64dp tall) — 2 real results (MEX 2–NED 1; USA 1(4)–ENG 1(2) penalties), 6 "TBD/TBD" placeholders
  - Round of 16 / Quarter-Finals / Semi-Finals: locked placeholder cards (dashed border, `lock` icon + "Decided after / group stage", opacity 0.3–0.6, sized to round)
  - Final: prominent column — primary-colored "FINAL" header, gold trophy icon (`emoji_events`), "July 19, 2026" date, "MetLife Stadium"
- **Empty state** (same chrome incl. filters): centered `event_busy` icon, "No matches found" / "Try a different matchday or group filter"
- Bottom nav: Today / **Matches (active)** / Groups / Teams — pixel-identical to `today`'s nav (app-shell chrome, see blueprint)

## Visual Specifications

- Colors: all M3 roles already defined in `XDarkColors` (background, surface, surfaceVariant, onSurface, onSurfaceVariant, primary, onPrimary, primaryContainer, onPrimaryContainer, outlineVariant, secondary, tertiary, error, errorContainer) — see Color Audit
- Typography: Public Sans, app-global type scale already in place (see Typography Audit) — no swap needed
- Layout: 16dp horizontal margins (`px-4`); top app bar 64dp; segmented control = 24dp-corner pill container (surface-variant) with two flex-1 buttons (8dp corner each); sticky filter row pinned below the bar; match cards = `rounded-medium` (12dp), `bg-surface`, `border outline-variant/30`; knockout columns = 192dp wide, 48dp gaps, tie cards 64dp tall, locked placeholders 96–128dp tall with dashed borders
- Components: `XTopAppBar` (chrome-shared), segmented control (2× `XButton`/pill in a `surfaceVariant` `Row`), sticky chip rows (`XChip`-style), date-grouped `LazyColumn` of match cards, horizontal-scroll knockout bracket (`LazyRow` + `Canvas` connectors), empty state (icon + title + subtitle), bottom nav (app-shell, Integration Point 5 — see blueprint)

## Screenshots
- Success (Group Stage): `matches.png`
- Success (Knockout, content variant): `matches_knockout.png`
- Loading: `.claude/docs/_shared/designs/loading.png` (shared)
- Failed: `.claude/docs/_shared/designs/failed.png` (shared)
- Empty: `matches_empty.png`

<!-- COLOR_AUDIT:BEGIN -->
## Color Audit

Default theme for design: dark

### Defined M3 Roles (already in XDarkColors)
| Role | Hex (inventory) | Usage in Design |
|------|-----------------|-----------------|
| background | #0A1209 | screen background, top bar bg |
| surface | #141E12 | match cards, knockout tie cards, group chips B–F, bottom nav |
| surfaceVariant | #1E3020 | segmented-control track, inactive matchday/group chips, "FT" badge bg, "TBD" placeholder avatar bg, locked-placeholder bg @10–30% |
| onSurface | #E2EEDF | body text, "No matches found" title, search/star icons |
| onSurfaceVariant | #A5C0A0 | muted text — date headers, team full names, "FT"/"VS" labels, stadium row, `lock` icon, "Decided after / group stage", inactive nav labels |
| primary | #86E8AB | wordmark + "MATCHES" title, active segment bg, live score digits, kickoff-time digits, "Group A" badge text, matchday-1 chip border, "FINAL" header + date, knockout winner score |
| onPrimary | #003919 | active-segment text, "A" group-chip text |
| primaryContainer | #005227 | matchday-1 chip bg, "Group A" badge bg @30%, active bottom-nav tab bg |
| onPrimaryContainer | #C8FFD7 | matchday-1 chip text, active bottom-nav tab icon + label |
| outlineVariant | #2E4A2C | card/chip borders, top-bar border, bracket-connector lines, score separator |
| secondary | #FFD700 | favorited star (filled, gold), "Group E" badge, Final trophy icon |
| tertiary | #4FC3F7 | "Group C" badge bg/text |
| error | #FFB4AB | LIVE badge dot + "Live 67'" text/border |
| errorContainer | #93000A | LIVE badge pill bg @20% |

> `outline`, `onError`, `onErrorContainer` appear in the Tailwind color config (shared design-system palette) but have no visual usage in the selected matches states.

### Missing M3 Roles (must add to BOTH XLightColors and XDarkColors before implementation)
| Role | Active Scheme Hex | Counterpart Scheme Hex | Usage in Design |
|------|-------------------|------------------------|-----------------|
| (none — all roles already defined) | | | |

### Custom Colors (XTheme.Colors.* — justified exceptions only)
| Name | Hex | Justification |
|------|-----|---------------|
| (none) | | LIVE badge here uses `error`/`errorContainer` directly (already-defined M3 roles) — unlike `today`, which uses the custom `XTheme.Colors.Danger` for its LIVE badge. This is a cross-screen LIVE-badge color divergence (`error` vs `Danger`) the user may want to reconcile later; not a blocker for this feature. |
<!-- COLOR_AUDIT:END -->

<!-- TYPOGRAPHY_AUDIT:BEGIN -->
## Typography Audit

**Design typeface**: Public Sans (body/label) + Outfit (display/headline, per Tailwind `fontFamily` config)
**Theme font**: Public Sans (`XFontFamily()` → `public_sans_regular/medium/bold`) — **matches current**

> No font swap needed. The Public Sans swap (originally Outfit) was already completed project-wide during `today`/`home`. Per that same precedent, this design's `font-headline`/`font-display` (Outfit) nodes render in Public Sans too — one project-wide family across all M3 roles, weight/size differences handled via per-node `.copy(...)` overrides below.

### Text node → M3 role
| Node (usage) | M3 Role | Measured (size/weight) | Override needed? |
|--------------|---------|------------------------|------------------|
| "MATCHES" wordmark | titleLarge | 22sp / 800 ExtraBold, uppercase | yes — `.copy(fontWeight = FontWeight.ExtraBold)` |
| Segment label "Group Stage"/"Knockout" (inactive) | labelLarge | 14sp / 500 Medium | no |
| Segment label (active) | labelLarge | 14sp / 700 Bold | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Matchday chip ("Matchday 1") | labelMedium | 12sp / 700 Bold, uppercase, tracking 0.05em | yes — `.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.6.sp)` |
| Group chip letter ("A"–"F") | titleMedium | 16sp / 700 Bold | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Date header ("Friday, June 12") | labelSmall | 10sp / 700 Bold, uppercase, tracking 0.2em | yes — `.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)` |
| Group badge ("Group A/B/C/E") | labelSmall | 10sp / 700 Bold | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Team code ("MEX"/"NED"/…) | titleMedium | 18sp / 700 Bold | yes — `.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold)` |
| Team full name ("Mexico"/…) | labelSmall | 10sp / 500 Medium, uppercase | yes — `.copy(fontSize = 10.sp)` |
| Score digits ("2", "1") | displaySmall | 30sp / 900 Black | yes — `.copy(fontSize = 30.sp, fontWeight = FontWeight.Black)` |
| Score separator "-" | displaySmall | 30sp / 900 Black, primary @30% | yes — `.copy(fontSize = 30.sp, fontWeight = FontWeight.Black)` |
| "Live 67'" badge | labelSmall | 10sp / 900 Black, uppercase, tracking 0.1em | yes — `.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp)` |
| "FT" badge | labelSmall | 10sp / 900 Black, uppercase, tracking 0.1em | yes — `.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp)` |
| "VS" separator | labelSmall | 10sp / 700 Bold, uppercase, tracking 0.1em | yes — `.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp)` |
| Kickoff time ("21:00"/"14:00") | displaySmall | 30sp / 900 Black, primary | yes — `.copy(fontSize = 30.sp, fontWeight = FontWeight.Black)` |
| Stadium name + location row | bodySmall | 10sp / 500 Medium | yes — `.copy(fontSize = 10.sp, fontWeight = FontWeight.Medium)` |
| Knockout column header ("Round of 32"…"Semi-Finals") | labelSmall | 10sp / 700 Bold, uppercase, tracking 0.1em | yes — `.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp)` |
| "Final" column header | labelSmall | 10sp / 700 Bold, uppercase, tracking 0.1em, primary | yes — `.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp)` |
| Tie-card team code ("MEX"/"NED"/…) | labelSmall | 11sp / 700 Bold | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Tie-card score ("2"/"1 (4)") | labelSmall | 11sp / 900 Black (winner: primary) | yes — `.copy(fontWeight = FontWeight.Black)` |
| "TBD" placeholder | labelSmall | 10sp / 500 Medium | yes — `.copy(fontSize = 10.sp)` |
| "Decided after / group stage" | labelSmall | 8sp / 700 Bold, uppercase, leading-tight | yes — `.copy(fontSize = 8.sp, fontWeight = FontWeight.Bold)` |
| Final date ("July 19, 2026") | labelSmall | 10sp / 900 Black, uppercase, tracking 0.1em, primary | yes — `.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp)` |
| Final stadium ("MetLife Stadium") | bodySmall | 12sp / 400 Normal | no |
| "No matches found" (empty) | titleLarge | 20sp / 700 Bold | yes — `.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold)` |
| Empty subtitle ("Try a different…") | bodyMedium | 14sp / 400 Normal | no |
| Bottom nav label | labelSmall | 10sp / 700 Bold, uppercase, tracking 0.1em | yes — `.copy(fontSize = 10.sp, letterSpacing = 1.sp)` (chrome-inherited from `today`) |
<!-- TYPOGRAPHY_AUDIT:END -->

<!-- MOTION_AUDIT:BEGIN -->
## Motion Audit

**Motion present**: yes

### Kept motion → Compose
| Element | Family | Compose primitive | Params (dur/easing/repeat/trigger) | Magnitude | Target file |
|---------|--------|-------------------|------------------------------------|-----------|-------------|
| LIVE badge pulse (pill containing dot + "Live 67'", Group Stage match card) | Loading/Attention loop | `rememberInfiniteTransition` + `animateFloat` (alpha, applied to the whole badge `Box`) | dur: 2000ms / ease-in-out (cubic-bezier 0.4,0,0.6,1) / Forever / auto-start | opacity 1.0↔0.5 | feature `presentation/ui/motion/MatchesMotion.kt` |

**Reduced motion**: gated by `rememberReducedMotion()` (DS `XMotion.kt` — `expect/actual`, reads OS setting). Durations/easings via `XMotion` tokens, not ad-hoc `tween(<literal>)`.

> Same `pulse-red` keyframe as `today`'s LIVE dot, but here it wraps the **entire badge pill** (dot + text), not just the dot — apply the alpha animation to the pill `Box`'s `graphicsLayer { alpha = ... }`.

**Dropped (interaction + web-only)**: `hover:bg-surface-variant/50` + `active:scale-95` (top-bar icon buttons), `hover:text-on-surface`/`transition-all` (segment buttons), `active:scale-90`/`transition-transform`/`duration-200`/`hover:text-primary` (bottom-nav items), `transition-colors` (chips, segment).
<!-- MOTION_AUDIT:END -->
