package thisissadeghi.kickoff.settings.data.datasource

import thisissadeghi.kickoff.data.repository.theme.AppThemeMode
import thisissadeghi.kickoff.settings.data.model.AppLanguage
import thisissadeghi.kickoff.settings.data.model.SettingsDto

/**
 * Reads/writes the user's local app preferences (language, theme, time zone, app version).
 *
 * Backed by [thisissadeghi.kickoff.data.repository.locale.LanguageRepository] and
 * [thisissadeghi.kickoff.data.repository.theme.ThemeRepository] — both Koin singletons shared app-wide.
 */
interface SettingsLocalDataSource {
    fun getSettings(): SettingsDto

    fun setLanguage(language: AppLanguage)

    fun setThemeMode(mode: AppThemeMode)

    fun setTimeZone(id: String)
}
