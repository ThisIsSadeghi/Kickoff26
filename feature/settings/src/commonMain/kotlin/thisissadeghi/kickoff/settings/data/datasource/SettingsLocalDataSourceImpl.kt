package thisissadeghi.kickoff.settings.data.datasource

import kotlinx.datetime.TimeZone
import kotlinx.datetime.offsetAt
import thisissadeghi.kickoff.common.locale.LanguageController
import thisissadeghi.kickoff.common.theme.AppThemeMode
import thisissadeghi.kickoff.common.theme.ThemeController
import thisissadeghi.kickoff.settings.data.model.AppLanguage
import thisissadeghi.kickoff.settings.data.model.SettingsDto
import kotlin.time.Clock

private const val APP_VERSION = "1.0.0"

private const val PERSIAN_LANGUAGE_TAG = "fa"

class SettingsLocalDataSourceImpl(
    private val languageController: LanguageController,
    private val themeController: ThemeController,
) : SettingsLocalDataSource {
    override fun getSettings(): SettingsDto =
        SettingsDto(
            language = currentLanguage(),
            themeMode = themeController.themeMode.value,
            timeZoneLabel = currentTimeZoneLabel(),
            appVersion = APP_VERSION,
        )

    override fun setLanguage(language: AppLanguage) {
        languageController.setLanguage(if (language == AppLanguage.PERSIAN) PERSIAN_LANGUAGE_TAG else "en")
    }

    override fun setThemeMode(mode: AppThemeMode) {
        themeController.setThemeMode(mode)
    }

    private fun currentLanguage(): AppLanguage =
        if (languageController.language.value == PERSIAN_LANGUAGE_TAG) AppLanguage.PERSIAN else AppLanguage.ENGLISH
}

/**
 * Formats the device's current time zone as `"GMT{±H} ({City})"`, e.g. `"GMT-5 (New York)"`.
 *
 * `{H}` is the UTC offset in whole hours (no leading zero, sign always present) at the current
 * instant; `{City}` is the zone id's last `/`-segment with `_` replaced by spaces
 * (e.g. `"America/New_York"` → `"New York"`).
 */
private fun currentTimeZoneLabel(): String {
    val timeZone = TimeZone.currentSystemDefault()
    val offsetHours = timeZone.offsetAt(Clock.System.now()).totalSeconds / 3600
    val sign = if (offsetHours < 0) "-" else "+"
    val city = timeZone.id.substringAfterLast('/').replace('_', ' ')
    return "GMT$sign${kotlin.math.abs(offsetHours)} ($city)"
}
