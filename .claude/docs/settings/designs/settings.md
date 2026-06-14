# Settings

**Approved**: 2026-06-14

## Design Description

Detail-screen chrome: fixed top app bar (64dp) with a back arrow (left) and uppercase "SETTINGS" title in primary green, on the app background. Below, a scrollable column of sections:

- **LANGUAGE** — section header label, then a rounded card containing two tappable rows separated by a hairline divider: "English" (selected, filled radio) and "فارسی" (unselected radio, RTL).
- **THEME** — section header label, then a 3-segment control (System / Light / Dark) with the active segment ("System") filled in primary green with dark text; inactive segments are transparent with muted text.
- **TIME ZONE** (new) — section header label, then a rounded card with a single tappable row: left side stacks "Time Zone" (bold) over a helper line "Affects match dates & times" (muted, small); right side shows the current value "GMT-5 (New York)" (muted) followed by a chevron-right icon, indicating a picker opens on tap.
- **ABOUT** — section header label, then a rounded card centered content: a circular icon badge (soccer ball, primary-tinted) above "Kickoff 26" (bold headline) and "World Cup 2026" (muted subtitle), a hairline divider, then a "Version" / "1.0.0" row.
- Below the cards: a decorative stadium-crowd image (rounded, faded gradient overlay) and a row of legal links (Privacy Policy / Terms of Service / Licenses).

## Visual Specifications
- Colors: background `#0A1209`, surface/card `#141E12`, card border `outline-variant @ 30%` (`#2E4A2C`), primary `#86E8AB` (title, selected radio fill, selected segment bg), `on-primary` `#003919` (selected segment text), `on-surface` `#E2EEDF` (primary text), `on-surface-variant` `#A5C0A0` (section headers, muted text, helper text), `outline` `#5C7A5A` (unselected radio border, chevron icon), `surface-variant` `#1E3020` (segmented-control track, icon badge bg)
- Typography: section headers — uppercase, bold, tracked-out, small (label role); row/card titles — bold body; helper/secondary text — small muted; screen title — extrabold uppercase headline; "Kickoff 26" — bold headline
- Layout: single scrollable column, 16dp horizontal padding, 24dp vertical gaps between sections, rounded-2xl (24dp) cards
- Components: XTopAppBar (back + title), card containers (XSurface-like rounded containers), radio rows, segmented control, icon-badge + text block, divider, tappable value row with chevron, image + legal link row

## Screenshots
- Success: `settings.png`

<!-- COLOR_AUDIT:BEGIN -->
## Color Audit

Default theme for design: dark

### Defined M3 Roles (already in active scheme — XLightColors or XDarkColors)
| Role | Hex (inventory) | Usage in Design |
|------|-----------------|-----------------|
| background | #0A1209 | screen background, top app bar background, decorative-image gradient overlay start |
| onBackground / onSurface | #E2EEDF | back-arrow icon, "English"/"فارسی" labels, "Time Zone" title, "Kickoff 26", "1.0.0" |
| onSurfaceVariant | #A5C0A0 | section headers (LANGUAGE/THEME/TIME ZONE/ABOUT), inactive segment text, "Affects match dates & times", "GMT-5 (New York)", "World Cup 2026", "Version", legal links |
| outline | #5C7A5A | unselected radio border, chevron_right icon |
| outlineVariant | #2E4A2C | card borders (@30%), section dividers (@20%), top app bar bottom border |
| surface / surfaceContainerLow | #141E12 | LANGUAGE / TIME ZONE / ABOUT card backgrounds |
| surfaceVariant | #1E3020 | THEME segmented-control track background, ABOUT icon-badge background |
| primary | #86E8AB | "SETTINGS" title, selected-radio fill, selected segment ("System") background, sports_soccer icon |
| onPrimary | #003919 | selected segment ("System") text |
| primaryContainer | #005227 | selected-radio outer ring fill |

### Missing M3 Roles (must add to BOTH XLightColors and XDarkColors before implementation)
| Role | Active Scheme Hex | Counterpart Scheme Hex | Usage in Design |
|------|-------------------|----------------------|-----------------|
| (none) | | | |

### Custom Colors (XTheme.Colors.* — justified exceptions only)
| Name | Hex | Justification |
|------|-----|---------------|
| (none) | | |
<!-- COLOR_AUDIT:END -->

<!-- TYPOGRAPHY_AUDIT:BEGIN -->
## Typography Audit

**Design typeface**: Public Sans (css2-static; weights 400, 500, 700)
**Theme font**: Public Sans (`XFontFamily()`) — **matches current**

### Text node → M3 role
| Node (usage) | M3 Role | Measured (size/weight) | Override needed? |
|--------------|---------|------------------------|------------------|
| "SETTINGS" (top app bar title) | titleLarge | 20sp / 800 | yes — `.copy(fontWeight = FontWeight.ExtraBold)` |
| Section headers (LANGUAGE/THEME/TIME ZONE/ABOUT) | labelSmall | 12sp / 700, tracking 0.15em, uppercase | yes — `.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.15.em)` |
| "English" / "فارسی" | bodyLarge | 16sp / 700 | yes — `.copy(fontWeight = FontWeight.Bold)` |
| Segmented control labels (System/Light/Dark) | labelLarge | 14sp / 500 (System: 700) | yes for "System" — `.copy(fontWeight = FontWeight.Bold)` |
| "Time Zone" | bodyLarge | 16sp / 700 | yes — `.copy(fontWeight = FontWeight.Bold)` |
| "Affects match dates & times" | bodySmall | 12sp / 500 | yes — `.copy(fontWeight = FontWeight.Medium)` |
| "GMT-5 (New York)" | bodyMedium | 14sp / 500 | yes — `.copy(fontWeight = FontWeight.Medium)` |
| "Kickoff 26" | titleLarge | 20sp / 700 | yes — `.copy(fontWeight = FontWeight.Bold)` |
| "World Cup 2026" | bodyMedium | 14sp / 500 | yes — `.copy(fontWeight = FontWeight.Medium)` |
| "Version" / "1.0.0" | bodyMedium | 14sp / 500 (value: 700) | yes for value — `.copy(fontWeight = FontWeight.Bold)` |
| Legal links (Privacy Policy/Terms of Service/Licenses) | bodySmall | 12sp / 500 | yes — `.copy(fontWeight = FontWeight.Medium)` |
<!-- TYPOGRAPHY_AUDIT:END -->

<!-- MOTION_AUDIT:BEGIN -->
## Motion Audit

**Motion present**: no — static design

### Kept motion → Compose
| Element | Family | Compose primitive | Params (dur/easing/repeat/trigger) | Magnitude | Target file |
|---------|--------|-------------------|------------------------------------|-----------|-------------|
| (none) | | | | | |

**Reduced motion**: n/a — no motion kept.

**Dropped (interaction + web-only)**: `active:scale-95` (back button), `active:bg-white/5` + `cursor-pointer` (English row, فارسی row, Time Zone row), `group-hover:scale-110` (decorative stadium image), `hover:text-[#86E8AB]` (Privacy Policy, Terms of Service, Licenses), `transition-*`/`duration-*` utility classes (no accompanying keyframes)
<!-- MOTION_AUDIT:END -->
