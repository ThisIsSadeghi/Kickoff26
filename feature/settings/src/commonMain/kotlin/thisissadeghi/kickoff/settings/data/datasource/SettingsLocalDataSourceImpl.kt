package thisissadeghi.kickoff.settings.data.datasource

import kotlinx.datetime.TimeZone
import thisissadeghi.kickoff.common.locale.LanguageController
import thisissadeghi.kickoff.common.theme.AppThemeMode
import thisissadeghi.kickoff.common.theme.ThemeController
import thisissadeghi.kickoff.common.timezone.TimeZoneController
import thisissadeghi.kickoff.common.timezone.toDisplayLabel
import thisissadeghi.kickoff.settings.data.model.AppLanguage
import thisissadeghi.kickoff.settings.data.model.SettingsDto

private const val APP_VERSION = "1.0.0"

private const val PERSIAN_LANGUAGE_TAG = "fa"

class SettingsLocalDataSourceImpl(
    private val languageController: LanguageController,
    private val themeController: ThemeController,
    private val timeZoneController: TimeZoneController,
) : SettingsLocalDataSource {
    override fun getSettings(): SettingsDto =
        SettingsDto(
            language = currentLanguage(),
            themeMode = themeController.themeMode.value,
            timeZoneId = timeZoneController.timeZone.value.id,
            timeZoneLabel = timeZoneController.timeZone.value.toDisplayLabel(),
            appVersion = APP_VERSION,
        )

    override fun setLanguage(language: AppLanguage) {
        languageController.setLanguage(if (language == AppLanguage.PERSIAN) PERSIAN_LANGUAGE_TAG else "en")
    }

    override fun setThemeMode(mode: AppThemeMode) {
        themeController.setThemeMode(mode)
    }

    override fun setTimeZone(id: String) {
        timeZoneController.setTimeZone(TimeZone.of(id))
    }

    private fun currentLanguage(): AppLanguage =
        if (languageController.language.value == PERSIAN_LANGUAGE_TAG) AppLanguage.PERSIAN else AppLanguage.ENGLISH
}
