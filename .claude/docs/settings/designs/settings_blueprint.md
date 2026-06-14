# Settings Screen — Compose Implementation Blueprint

**Stitch Project**: 18114147449396774731
**Screen ID (success)**: bf412e3bc27c4026990537ea66e7b065
**Feature**: `settings`
**Package prefix**: `thisissadeghi.kickoff`
**Generated**: 2026-06-14

---

## Pre-Implementation Contract

> Architecture rules, color rules, and X-component defaults are project-wide and live in their canonical sources — not restated here: [`_shared/patterns.md`](../../_shared/patterns.md), [`m3-colors.md`](../../ui-designer/references/m3-colors.md), [`_shared/X_COMPONENTS_CATALOG.md`](../../_shared/X_COMPONENTS_CATALOG.md).

### XTheme Updates Required

None — all 10 M3 roles used by this design already exist in `XDarkColors`/`XLightColors` with matching hex values. Full audit: `settings.md` Color Audit.

### Typography Updates Required

No font swap — Public Sans is already the app-global theme font (`XFontFamily()` in `XTheme.kt` ships `public_sans_regular/medium/bold`).

**Type-scale role overrides** (per-node `.copy(...)`, full detail in `settings.md` Typography Audit):

| Node | Chosen Role | Override |
|------|-------------|----------|
| "SETTINGS" (top bar title) | titleLarge | `.copy(fontWeight = FontWeight.ExtraBold)` |
| Section headers (LANGUAGE/THEME/TIME ZONE/ABOUT) | labelSmall | `.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.15.em)` |
| "English" / "فارسی" | bodyLarge | `.copy(fontWeight = FontWeight.Bold)` |
| Segment label "System" (selected) | labelLarge | `.copy(fontWeight = FontWeight.Bold)` |
| Segment labels "Light"/"Dark" (unselected) | labelLarge | `.copy(fontWeight = FontWeight.Medium)` |
| "Time Zone" | bodyLarge | `.copy(fontWeight = FontWeight.Bold)` |
| "Affects match dates & times" | bodySmall | `.copy(fontWeight = FontWeight.Medium)` |
| "GMT-5 (New York)" value | bodyMedium | `.copy(fontWeight = FontWeight.Medium)` |
| "Kickoff 26" | titleLarge | `.copy(fontWeight = FontWeight.Bold)` |
| "World Cup 2026" | bodyMedium | `.copy(fontWeight = FontWeight.Medium)` |
| "Version" label | bodyMedium | none |
| "1.0.0" value | bodyMedium | `.copy(fontWeight = FontWeight.Bold)` |
| Legal links (Privacy Policy/Terms of Service/Licenses) | bodySmall | `.copy(fontWeight = FontWeight.Medium)` |

### Color Audit

#### Defined Roles
| Role | Hex | Usage |
|------|-----|-------|
| background | #0A1209 | screen bg, top bar bg, decorative-image gradient |
| onBackground / onSurface | #E2EEDF | back icon, "English"/"فارسی", "Time Zone", "Kickoff 26", "1.0.0" |
| onSurfaceVariant | #A5C0A0 | section headers, inactive segment text, helper text, "GMT-5 (New York)", "World Cup 2026", "Version", legal links |
| outline | #5C7A5A | unselected radio border, chevron_right icon |
| outlineVariant | #2E4A2C | card borders @30%, section dividers @20%, top bar bottom border |
| surface / surfaceContainerLow | #141E12 | LANGUAGE / TIME ZONE / ABOUT card backgrounds |
| surfaceVariant | #1E3020 | THEME segmented-control track, ABOUT icon-badge bg |
| primary | #86E8AB | "SETTINGS" title, selected-radio dot, selected segment bg, sports_soccer icon |
| onPrimary | #003919 | selected segment ("System") text |
| primaryContainer | #005227 | selected-radio outer ring fill |

#### Missing Roles (must add before implementation)
| Role | Active Scheme Hex | Counterpart Scheme Hex | Usage |
|------|-------------------|----------------------|-------|
| (none) | | | |

#### Custom Colors (justified exceptions only)
| Name | Hex | Justification |
|------|-----|---------------|
| (none) | | |

#### Component Overrides (divergences from X-component defaults)

> `/verify-ui` reads this table directly. Every row is a CRITICAL check at audit time.

| Component | Property | HTML Value | X-component Default | Override Required |
|-----------|----------|-----------|----------------------|--------------------|
| `XTopAppBar` (top bar) | `alignment` + `backgroundColor` | left-aligned title, bg `background` (#0A1209) | `alignment = Center`, `backgroundColor = colorScheme.surface` | `alignment = XTopAppBarAlignment.Start`, `backgroundColor = MaterialTheme.colorScheme.background` |
| `XIconButton` (back arrow) | `colors.containerColor` | no `bg-*` class — transparent over header bg | `containerColor = colorScheme.surface` (visible circle) | `colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = MaterialTheme.colorScheme.onBackground)` |
| `XCard` (LANGUAGE / TIME ZONE / ABOUT cards) | `shape` + `colors.containerColor` + `border` | `rounded-2xl` (24dp), bg `#141E12` (surface), `border border-[#2E4A2C]/30` | `shape = RoundedCornerShape(12.dp)`, `colors = CardDefaults.cardColors()` (surfaceVariant bg), no border | `shape = RoundedCornerShape(24.dp)`, `colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)`, `border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))` |
| `XRadioButton` (LANGUAGE rows) | `colors.unselectedColor` | unselected ring = `outline` (#5C7A5A) | `RadioButtonDefaults.colors(selectedColor = primary, unselectedColor = primary)` (both primary) | `colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary, unselectedColor = MaterialTheme.colorScheme.outline)` |
| `XRadioButton` (LANGUAGE selected row) | background ring | selected indicator sits in a 24dp circle filled `primaryContainer` (#005227) behind the `primary`-bordered dot | no background — plain dot+ring | wrap in `Modifier.size(24.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer)` when `selected == true` (transparent when unselected) |
| `XSelectionButtonContainer` (THEME track) | container bg + shape | `surfaceVariant` (#1E3020), `rounded-2xl` (24dp), `h-14` (56dp), `p-1` (4dp) | hardcodes `.background(colorScheme.surface, CircleShape)` **applied after** the caller's `modifier` (cannot be overridden — would paint `surface` over a custom bg) | do **not** use `XSelectionButtonContainer`; build the track as a plain `Row(Modifier.fillMaxWidth().height(56.dp).clip(RoundedCornerShape(24.dp)).background(MaterialTheme.colorScheme.surfaceVariant).padding(4.dp))`, populate with `XSelectionButton` per segment |
| `XSelectionButton` (THEME segments, shape) | `shape` | selected segment = `rounded-lg` (16dp) | internal `XButton`/`XTextButton` calls hardcode `shape = CircleShape`; `XSelectionButton` exposes no `shape` param | apply `Modifier.clip(RoundedCornerShape(16.dp))` on each segment's `modifier` (clips the rendered bg+content to 16dp corners) |
| `XSelectionButton` (THEME segments, unselected text color) | text color | inactive segments ("Light"/"Dark") text = `onSurfaceVariant` (#A5C0A0) | unselected branch is `XTextButton` with hardcoded `contentColor = primary` (`XButtonDefaults.TextButtonColors`); `XSelectionButton` exposes no `colors` param | pass an explicit `color = MaterialTheme.colorScheme.onSurfaceVariant` on the inner `XText` for unselected segments (overrides inherited `LocalContentColor`); selected segment's `onPrimary` already correct via `XText`'s own explicit color |

### Icons Required

**Chrome icon** (cross-feature, `core/designsystem/src/commonMain/composeResources/drawable/`, `DesignSystemResources.drawable.*`):

| `name` | `res_reference` | Usage | Status |
|--------|-----------------|-------|--------|
| `chevron_right` | `DesignSystemResources.drawable.chevron_right` | TIME ZONE row trailing icon | needs download (promoted to chrome — also used by `groups`) |

**Domain icons** (feature-local, `feature/settings/src/commonMain/composeResources/drawable/`, `Res.drawable.*`):

| `name` | `res_reference` | Usage | Status |
|--------|-----------------|-------|--------|
| `arrow_back` | `Res.drawable.arrow_back` | top bar leading icon | needs download |
| `sports_soccer` (filled) | `Res.drawable.sports_soccer_fill` | ABOUT icon badge | needs download |

### Images Required

1 **bundled** static image (`delivery_locked: true`):

| `drawable_name` | `res_reference` | Usage | Dimensions / Modifiers |
|------------------|------------------|-------|-------------------------|
| `success_background` | `Res.drawable.success_background` | decorative stadium-crowd hero, below ABOUT card | `Modifier.fillMaxWidth().height(128.dp).clip(RoundedCornerShape(24.dp))`, `ContentScale.Crop`, top gradient overlay (`background` → transparent, top-to-bottom), whole image `Modifier.alpha(0.4f)` |

`Image(painter = painterResource(Res.drawable.success_background), ...)` — no `AsyncImage`, no Stitch CDN URL in code.

---

## Design Tokens

| Hex | M3 Role | Usage |
|-----|---------|-------|
| #0A1209 | background | Screen bg, top bar bg, gradient overlay end |
| #E2EEDF | onBackground / onSurface | Back icon, primary text |
| #A5C0A0 | onSurfaceVariant | Section headers, muted/helper text |
| #5C7A5A | outline | Unselected radio border, chevron icon |
| #2E4A2C | outlineVariant | Card borders @30%, dividers @20%, top bar bottom border |
| #141E12 | surface | Card backgrounds (LANGUAGE/TIME ZONE/ABOUT) |
| #1E3020 | surfaceVariant | Segmented-control track, icon-badge bg |
| #86E8AB | primary | "SETTINGS" title, selected radio dot, selected segment bg, soccer icon |
| #003919 | onPrimary | Selected segment text |
| #005227 | primaryContainer | Selected-radio outer ring fill |

## Typography Scale

> See *Typography Updates Required* above for the full per-node role + override table.

| Usage | M3 Role | Size (sp) | Weight | Letter Spacing | Text Transform | Color Role |
|-------|---------|-----------|--------|----------------|-----------------|------------|
| "SETTINGS" title | titleLarge | 20 | ExtraBold (800) | -0.025em | uppercase | primary |
| Section headers | labelSmall | 12 | Bold (700) | 0.15em | uppercase | onSurfaceVariant |
| "English" / "فارسی" | bodyLarge | 16 | Bold (700) | 0 | none | onSurface |
| Segment label (selected) | labelLarge | 14 | Bold (700) | 0 | none | onPrimary |
| Segment label (unselected) | labelLarge | 14 | Medium (500) | 0 | none | onSurfaceVariant |
| "Time Zone" | bodyLarge | 16 | Bold (700) | 0 | none | onSurface |
| Helper text | bodySmall | 12 | Medium (500) | 0 | none | onSurfaceVariant |
| "GMT-5 (New York)" | bodyMedium | 14 | Medium (500) | 0 | none | onSurfaceVariant |
| "Kickoff 26" | titleLarge | 20 | Bold (700) | 0 | none | onSurface |
| "World Cup 2026" | bodyMedium | 14 | Medium (500) | 0 | none | onSurfaceVariant |
| "Version" / value | bodyMedium | 14 | Normal / Bold (value) | 0 | none | onSurfaceVariant / onSurface |
| Legal links | bodySmall | 12 | Medium (500) | 0 | none | onSurfaceVariant |

## Spacing Grid

| Context | Property | Value (dp) |
|---------|----------|------------|
| Top bar | height | 64 |
| Top bar | horizontal padding | 16 |
| Content | horizontal padding | 16 |
| Content | top padding | 24 |
| Content | bottom padding | 96 |
| Content | section gap (`space-y-6`) | 24 |
| Section | header → card gap (`space-y-3`) | 12 |
| Section header | horizontal padding | 4 |
| LANGUAGE/TIME ZONE card | row padding (`p-4`) | 16 |
| LANGUAGE row divider | full bleed, height 1 | — |
| Radio indicator | size | 24 |
| THEME track | height (`h-14`) / padding (`p-1`) | 56 / 4 |
| THEME segment | shape | 16 (`RoundedCornerShape`) |
| TIME ZONE value→chevron gap | 4 | |
| ABOUT card | padding (`p-6`) | 24 |
| ABOUT icon badge | size / bottom margin | 56 / 16 |
| ABOUT icon glyph | size | 30 |
| ABOUT title → subtitle gap | 4 | |
| ABOUT subtitle → divider gap | 24 | |
| ABOUT divider → version row gap | 24 | |
| Decorative image | height / top margin / corner radius / opacity | 128 / 32 / 24 / 0.4 |
| Legal links row | gap / top padding | 24 / 16 |

---

## Component Tree

### Shared Screen container (all states)
```
SettingsScreenRoot
└── XScreen(topBar = { SettingsTopBar(onBackClick) })
    └── when (uiModel.dataState) {
          Uninitialized, Loading -> AppLoadingState()
          Failed(error)          -> AppErrorState(title, message, onRetry)
          Success(data)          -> SettingsContent(data, callbacks...)
        }
```

No `bottomBar` — full-bleed scroll content owns its own bottom inset (Rule 13 Case A, `Modifier.navigationBarsPadding()`).

### Success State

```
SettingsContent (Column, verticalScroll, spacedBy 24.dp)
├── LanguageSection
├── ThemeSection
├── TimeZoneSection
├── AboutSection
└── SettingsFooter
```

### Loading State

**Skipped** (user opted out). `UiState.Loading` → `AppLoadingState()` from `thisissadeghi.kickoff.designsystem.app`.

### Failed State

**Skipped** (user opted out). `UiState.Failed` → `AppErrorState(title = stringResource(Res.string.error_title), message = stringResource(Res.string.error_message), onRetry = viewModel::retry)` from `thisissadeghi.kickoff.designsystem.app`.

---

## SettingsTopBar

`// → components/SettingsTopBar.kt`

```kotlin
@Composable
fun SettingsTopBar(onBackClick: () -> Unit) {
    Column {
        XTopAppBar(
            title = {
                XText(
                    text = stringResource(Res.string.settings_title),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = MaterialTheme.colorScheme.primary,
                )
            },
            navigationIcon = {
                XIconButton(
                    onClick = onBackClick,
                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = MaterialTheme.colorScheme.onBackground,
                        ),
                ) {
                    XIcon(
                        painter = painterResource(Res.drawable.arrow_back),
                        contentDescription = stringResource(Res.string.cd_back),
                    )
                }
            },
            backgroundColor = MaterialTheme.colorScheme.background,
            alignment = XTopAppBarAlignment.Start,
        )
        XHorizontalDivider()
    }
}
```

---

## SectionHeader

`// → components/SectionHeader.kt` — reused by all 4 sections.

```kotlin
@Composable
fun SectionHeader(text: String, modifier: Modifier = Modifier) {
    XText(
        text = text,
        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.15.em),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(horizontal = 4.dp),
    )
}
```

---

## LanguageSection / LanguageRow

`// → components/LanguageSection.kt`

```kotlin
@Composable
fun LanguageSection(
    selectedLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(stringResource(Res.string.section_language))
        XCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
        ) {
            LanguageRow(
                label = stringResource(Res.string.language_english),
                selected = selectedLanguage == AppLanguage.ENGLISH,
                onClick = { onLanguageSelected(AppLanguage.ENGLISH) },
            )
            XHorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f))
            LanguageRow(
                label = stringResource(Res.string.language_persian),
                selected = selectedLanguage == AppLanguage.PERSIAN,
                onClick = { onLanguageSelected(AppLanguage.PERSIAN) },
            )
        }
    }
}

@Composable
private fun LanguageRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        XText(
            text = label,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
        )
        XRadioButton(
            selected = selected,
            onClick = null,
            colors =
                RadioButtonDefaults.colors(
                    selectedColor = MaterialTheme.colorScheme.primary,
                    unselectedColor = MaterialTheme.colorScheme.outline,
                ),
            modifier =
                Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .then(
                        if (selected) {
                            Modifier.background(MaterialTheme.colorScheme.primaryContainer)
                        } else {
                            Modifier
                        },
                    ),
        )
    }
}
```

`AppLanguage` enum: `ENGLISH, PERSIAN` (see UiModel below).

---

## ThemeSection / ThemeSegment

`// → components/ThemeSection.kt`

```kotlin
@Composable
fun ThemeSection(
    selectedTheme: AppThemeMode,
    onThemeSelected: (AppThemeMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(stringResource(Res.string.section_theme))
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(4.dp),
        ) {
            ThemeSegment(
                label = stringResource(Res.string.theme_system),
                selected = selectedTheme == AppThemeMode.SYSTEM,
                onClick = { onThemeSelected(AppThemeMode.SYSTEM) },
                modifier = Modifier.weight(1f).fillMaxHeight(),
            )
            ThemeSegment(
                label = stringResource(Res.string.theme_light),
                selected = selectedTheme == AppThemeMode.LIGHT,
                onClick = { onThemeSelected(AppThemeMode.LIGHT) },
                modifier = Modifier.weight(1f).fillMaxHeight(),
            )
            ThemeSegment(
                label = stringResource(Res.string.theme_dark),
                selected = selectedTheme == AppThemeMode.DARK,
                onClick = { onThemeSelected(AppThemeMode.DARK) },
                modifier = Modifier.weight(1f).fillMaxHeight(),
            )
        }
    }
}

@Composable
private fun ThemeSegment(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    XSelectionButton(
        selected = selected,
        onClick = onClick,
        modifier = modifier.clip(RoundedCornerShape(16.dp)),
    ) {
        XText(
            text = label,
            style =
                MaterialTheme.typography.labelLarge.copy(
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                ),
            color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
```

`AppThemeMode` enum: `SYSTEM, LIGHT, DARK` (see UiModel below).

---

## TimeZoneSection

`// → components/TimeZoneSection.kt`

```kotlin
@Composable
fun TimeZoneSection(
    timeZoneLabel: String,
    onTimeZoneClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(stringResource(Res.string.section_time_zone))
        XCard(
            onClick = onTimeZoneClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    XText(
                        text = stringResource(Res.string.time_zone_title),
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    XText(
                        text = stringResource(Res.string.time_zone_helper),
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    XText(
                        text = timeZoneLabel,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    XIcon(
                        painter = painterResource(DesignSystemResources.drawable.chevron_right),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.outline,
                    )
                }
            }
        }
    }
}
```

`timeZoneLabel` (e.g. "GMT-5 (New York)") is repository/data-layer supplied — not a string resource (Rule 12 "Not strings" — data).

---

## AboutSection

`// → components/AboutSection.kt`

```kotlin
@Composable
fun AboutSection(appVersion: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(stringResource(Res.string.section_about))
        XCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    modifier =
                        Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center,
                ) {
                    XIcon(
                        painter = painterResource(Res.drawable.sports_soccer_fill),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(30.dp),
                    )
                }
                Spacer(Modifier.height(16.dp))
                XText(
                    text = stringResource(Res.string.about_app_name),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 4.dp),
                )
                XText(
                    text = stringResource(Res.string.about_subtitle),
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 24.dp),
                )
                XHorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f),
                    modifier = Modifier.padding(bottom = 24.dp),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    XText(
                        text = stringResource(Res.string.about_version_label),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    XText(
                        text = appVersion,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
        }
    }
}
```

`appVersion` (e.g. "1.0.0") is a data-layer/build-config value — not a string resource.

---

## SettingsFooter

`// → components/SettingsFooter.kt`

```kotlin
@Composable
fun SettingsFooter(
    onPrivacyPolicyClick: () -> Unit,
    onTermsOfServiceClick: () -> Unit,
    onLicensesClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(128.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .alpha(0.4f),
        ) {
            Image(
                painter = painterResource(Res.drawable.success_background),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
            Box(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, MaterialTheme.colorScheme.background),
                            ),
                        ),
            )
        }
        FlowRow(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally),
        ) {
            XText(
                text = stringResource(Res.string.legal_privacy_policy),
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.clickable(onClick = onPrivacyPolicyClick),
            )
            XText(
                text = stringResource(Res.string.legal_terms_of_service),
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.clickable(onClick = onTermsOfServiceClick),
            )
            XText(
                text = stringResource(Res.string.legal_licenses),
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.clickable(onClick = onLicensesClick),
            )
        }
    }
}
```

`FlowRow` is `androidx.compose.foundation.layout.FlowRow` (stable, commonMain).

---

## SettingsContent

`// → components/SettingsContent.kt` — success-state composable (Shape A).

```kotlin
@Composable
fun SettingsContent(
    data: SettingsDto,
    onLanguageSelected: (AppLanguage) -> Unit,
    onThemeSelected: (AppThemeMode) -> Unit,
    onTimeZoneClick: () -> Unit,
    onPrivacyPolicyClick: () -> Unit,
    onTermsOfServiceClick: () -> Unit,
    onLicensesClick: () -> Unit,
) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 16.dp)
                .padding(top = 24.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        LanguageSection(data.language, onLanguageSelected)
        ThemeSection(data.themeMode, onThemeSelected)
        TimeZoneSection(data.timeZoneLabel, onTimeZoneClick)
        AboutSection(data.appVersion)
        SettingsFooter(onPrivacyPolicyClick, onTermsOfServiceClick, onLicensesClick)
    }
}
```

---

## SettingsScreen.kt (allowlist)

`// → SettingsScreen.kt` — `SettingsScreen` + `SettingsScreenRoot` only.

```kotlin
@Composable
fun SettingsScreenRoot(
    uiModel: SettingsUiModel,
    onBackClick: () -> Unit,
    onRetry: () -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    onThemeSelected: (AppThemeMode) -> Unit,
    onTimeZoneClick: () -> Unit,
    onPrivacyPolicyClick: () -> Unit,
    onTermsOfServiceClick: () -> Unit,
    onLicensesClick: () -> Unit,
) {
    XScreen(topBar = { SettingsTopBar(onBackClick) }) {
        when (val state = uiModel.dataState) {
            is UiState.Uninitialized, is UiState.Loading -> AppLoadingState()
            is UiState.Failed ->
                AppErrorState(
                    title = stringResource(Res.string.error_title),
                    message = stringResource(Res.string.error_message),
                    onRetry = onRetry,
                )
            is UiState.Success ->
                SettingsContent(
                    data = state.data,
                    onLanguageSelected = onLanguageSelected,
                    onThemeSelected = onThemeSelected,
                    onTimeZoneClick = onTimeZoneClick,
                    onPrivacyPolicyClick = onPrivacyPolicyClick,
                    onTermsOfServiceClick = onTermsOfServiceClick,
                    onLicensesClick = onLicensesClick,
                )
        }
    }
}

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBackClick: () -> Unit,
) {
    val uiModel by viewModel.uiModel.collectAsStateWithLifecycle()
    SettingsScreenRoot(
        uiModel = uiModel,
        onBackClick = onBackClick,
        onRetry = viewModel::retry,
        onLanguageSelected = viewModel::onLanguageSelected,
        onThemeSelected = viewModel::onThemeSelected,
        onTimeZoneClick = viewModel::onTimeZoneClick,
        onPrivacyPolicyClick = viewModel::onPrivacyPolicyClick,
        onTermsOfServiceClick = viewModel::onTermsOfServiceClick,
        onLicensesClick = viewModel::onLicensesClick,
    )
}
```

---

## UiModel

```kotlin
enum class AppLanguage { ENGLISH, PERSIAN }
enum class AppThemeMode { SYSTEM, LIGHT, DARK }

data class SettingsUiModel(
    val dataState: UiState<SettingsDto> = UiState.Uninitialized,
)

data class SettingsDto(
    val language: AppLanguage,
    val themeMode: AppThemeMode,
    val timeZoneLabel: String, // e.g. "GMT-5 (New York)" — repository-supplied
    val appVersion: String,    // e.g. "1.0.0" — build-config value
)
```

`SettingsViewModel.onLanguageSelected`/`onThemeSelected` persist the choice (repository) and `_uiModel.setState { copy(dataState = UiState.Success(state.data.copy(language = ...))) }`. `onTimeZoneClick`/`onPrivacyPolicyClick`/`onTermsOfServiceClick`/`onLicensesClick` are navigation/external-link callbacks — destinations are out of scope for this blueprint (wire as no-op or `onBackClick`-style callbacks; implementer decides per Integration Point 4).

---

## String Inventory (Rule 12)

| Key | Value (English) |
|-----|-----------------|
| `settings_title` | SETTINGS |
| `cd_back` | Back |
| `section_language` | LANGUAGE |
| `section_theme` | THEME |
| `section_time_zone` | TIME ZONE |
| `section_about` | ABOUT |
| `language_english` | English |
| `language_persian` | فارسی |
| `theme_system` | System |
| `theme_light` | Light |
| `theme_dark` | Dark |
| `time_zone_title` | Time Zone |
| `time_zone_helper` | Affects match dates & times |
| `about_app_name` | Kickoff 26 |
| `about_subtitle` | World Cup 2026 |
| `about_version_label` | Version |
| `legal_privacy_policy` | Privacy Policy |
| `legal_terms_of_service` | Terms of Service |
| `legal_licenses` | Licenses |
| `error_title` | Couldn't load settings |
| `error_message` | Check your connection and try again |

"GMT-5 (New York)" (`timeZoneLabel`) and "1.0.0" (`appVersion`) are repository/build-config data — not string resources (Rule 12 exception).

---

## Motion

No `## Motion` section — static design (`settings.md` Motion Audit: "Motion present: no").

**Dropped** (interaction + web-only, per `settings.md` Motion Audit): `active:scale-95` (back button), `active:bg-white/5` + `cursor-pointer` (English/فارسی/Time Zone rows), `group-hover:scale-110` (decorative image), `hover:text-[#86E8AB]` (3 legal links), `transition-*`/`duration-*` utility classes.

---

## Post-Implementation Checklist

- [ ] No font swap needed — Public Sans already in `XTheme.kt`
- [ ] Every text node uses `style = MaterialTheme.typography.{role}` with the recorded *Type-scale role overrides* — no raw `fontSize`/`fontWeight` elsewhere
- [ ] No XTheme missing roles (none recorded)
- [ ] Every component in the Component Tree exists: `SettingsTopBar`, `SectionHeader`, `LanguageSection`/`LanguageRow`, `ThemeSection`/`ThemeSegment`, `TimeZoneSection`, `AboutSection`, `SettingsFooter`, `SettingsContent`, `SettingsScreenRoot`, `SettingsScreen`
- [ ] Every Modifier in blueprint (border, shape, alpha, padding, size) present in code
- [ ] Download icons: chrome `chevron_right` (verify `DesignSystemResources.drawable.chevron_right` added — promoted to chrome, shared with `groups`), domain `arrow_back` + `sports_soccer_fill` into `feature/settings/.../drawable/`
- [ ] `success_background` downloaded + bundled: `Image(painterResource(Res.drawable.success_background))`, no Stitch CDN URL in code
- [ ] All colors use `MaterialTheme.colorScheme.{role}` — no raw `Color()` hex
- [ ] All 8 Component Overrides applied (top bar alignment/bg, back-button transparency, card shape/bg/border ×3, radio unselected color + selected ring, THEME track built manually (no `XSelectionButtonContainer`), THEME segment shape clip, THEME unselected text color)
- [ ] Every String Inventory key exists in `feature/settings/.../composeResources/values/strings.xml`, referenced via `stringResource` — no hardcoded literals (Rule 12)
- [ ] `SettingsUiModel`/`SettingsDto`/`AppLanguage`/`AppThemeMode` match the UiModel section (Rule 11)
- [ ] Build passes: `./gradlew :feature:settings:assembleAndroidMain`
- [ ] Code formatted: `./gradlew :feature:settings:ktlintFormat`
- [ ] Run `/verify-ui settings` after implementation
