package thisissadeghi.kickoff.settings.data.repository

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.data.repository.theme.AppThemeMode
import thisissadeghi.kickoff.settings.data.model.AppLanguage
import thisissadeghi.kickoff.settings.data.model.SettingsDto

interface SettingsRepository {
    suspend fun getSettings(): Either<SettingsDto>

    fun setLanguage(language: AppLanguage)

    fun setThemeMode(mode: AppThemeMode)

    fun setTimeZone(id: String)
}
