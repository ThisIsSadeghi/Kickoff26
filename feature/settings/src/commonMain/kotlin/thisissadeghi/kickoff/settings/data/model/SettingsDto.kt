package thisissadeghi.kickoff.settings.data.model

import thisissadeghi.kickoff.data.repository.theme.AppThemeMode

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
 * @property timeZoneId Currently selected IANA time zone id (e.g. `"Asia/Tehran"`).
 * @property timeZoneLabel Selected time zone, formatted as `"GMT{±H[:mm]} ({City})"` (e.g. `"GMT+3:30 (Tehran)"`).
 * @property appVersion Human-readable app version (e.g. `"1.0.0"`).
 */
data class SettingsDto(
    val language: AppLanguage,
    val themeMode: AppThemeMode,
    val timeZoneId: String,
    val timeZoneLabel: String,
    val appVersion: String,
)
