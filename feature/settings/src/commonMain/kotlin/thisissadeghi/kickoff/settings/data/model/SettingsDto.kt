package thisissadeghi.kickoff.settings.data.model

import thisissadeghi.kickoff.common.theme.AppThemeMode

/**
 * The two languages the Settings screen lets the user pick between.
 *
 * Mirrors the mapping already used by `TodayViewModel.onLanguageToggle`:
 * [PERSIAN] ↔ the `"fa"` language tag, [ENGLISH] ↔ everything else (incl. `null`/`"en"`).
 */
enum class AppLanguage {
    ENGLISH,
    PERSIAN,
}

/**
 * Snapshot of the user's app preferences shown on the Settings screen.
 *
 * @property language Currently selected app language.
 * @property themeMode Currently selected app color-scheme preference.
 * @property timeZoneLabel Device time zone, formatted as `"GMT{±H} ({City})"` (e.g. `"GMT-5 (New York)"`).
 * @property appVersion Human-readable app version (e.g. `"1.0.0"`).
 */
data class SettingsDto(
    val language: AppLanguage,
    val themeMode: AppThemeMode,
    val timeZoneLabel: String,
    val appVersion: String,
)
