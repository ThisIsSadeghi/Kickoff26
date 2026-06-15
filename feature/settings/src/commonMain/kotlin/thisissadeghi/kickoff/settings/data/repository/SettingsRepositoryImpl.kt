package thisissadeghi.kickoff.settings.data.repository

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.data.repository.theme.AppThemeMode
import thisissadeghi.kickoff.settings.data.datasource.SettingsLocalDataSource
import thisissadeghi.kickoff.settings.data.model.AppLanguage
import thisissadeghi.kickoff.settings.data.model.SettingsDto

class SettingsRepositoryImpl(
    private val dataSource: SettingsLocalDataSource,
) : SettingsRepository {
    override suspend fun getSettings(): Either<SettingsDto> = Either.Success(dataSource.getSettings())

    override fun setLanguage(language: AppLanguage) = dataSource.setLanguage(language)

    override fun setThemeMode(mode: AppThemeMode) = dataSource.setThemeMode(mode)

    override fun setTimeZone(id: String) = dataSource.setTimeZone(id)
}
