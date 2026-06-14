package thisissadeghi.kickoff.settings.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import thisissadeghi.kickoff.settings.data.datasource.SettingsLocalDataSource
import thisissadeghi.kickoff.settings.data.datasource.SettingsLocalDataSourceImpl
import thisissadeghi.kickoff.settings.data.repository.SettingsRepository
import thisissadeghi.kickoff.settings.data.repository.SettingsRepositoryImpl
import thisissadeghi.kickoff.settings.presentation.SettingsViewModel

val settingsModule: Module =
    module {
        singleOf(::SettingsLocalDataSourceImpl).bind<SettingsLocalDataSource>()
        singleOf(::SettingsRepositoryImpl).bind<SettingsRepository>()
        viewModelOf(::SettingsViewModel)
    }
