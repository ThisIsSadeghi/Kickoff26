package thisissadeghi.kickoff.settings.data.datasource

import kotlinx.datetime.TimeZone
import thisissadeghi.kickoff.data.app.timezone.TimeZoneRepository
import thisissadeghi.kickoff.data.app.timezone.toDisplayLabel
import thisissadeghi.kickoff.data.repository.locale.LanguageRepository
import thisissadeghi.kickoff.data.repository.theme.AppThemeMode
import thisissadeghi.kickoff.data.repository.theme.ThemeRepository
import thisissadeghi.kickoff.settings.data.model.AppLanguage
import thisissadeghi.kickoff.settings.data.model.SettingsDto

private const val APP_VERSION = "1.0.0"

private const val PERSIAN_LANGUAGE_TAG = "fa"

class SettingsLocalDataSourceImpl(
    private val languageRepository: LanguageRepository,
    private val themeRepository: ThemeRepository,
    private val timeZoneRepository: TimeZoneRepository,
) : SettingsLocalDataSource {
    override fun getSettings(): SettingsDto =
        SettingsDto(
            language = currentLanguage(),
            themeMode = themeRepository.themeMode.value,
            timeZoneId = timeZoneRepository.timeZone.value.id,
            timeZoneLabel = timeZoneRepository.timeZone.value.toDisplayLabel(),
            appVersion = APP_VERSION,
        )

    override fun setLanguage(language: AppLanguage) {
        languageRepository.setLanguage(if (language == AppLanguage.PERSIAN) PERSIAN_LANGUAGE_TAG else "en")
    }

    override fun setThemeMode(mode: AppThemeMode) {
        themeRepository.setThemeMode(mode)
    }

    override fun setTimeZone(id: String) {
        timeZoneRepository.setTimeZone(TimeZone.of(id))
    }

    private fun currentLanguage(): AppLanguage =
        if (languageRepository.language.value == PERSIAN_LANGUAGE_TAG) AppLanguage.PERSIAN else AppLanguage.ENGLISH
}
