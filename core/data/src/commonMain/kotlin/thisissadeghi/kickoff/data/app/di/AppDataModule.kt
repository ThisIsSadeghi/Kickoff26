package thisissadeghi.kickoff.data.app.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import thisissadeghi.kickoff.data.app.datasource.local.favorites.FavoriteTeamsLocalDataSource
import thisissadeghi.kickoff.data.app.datasource.local.favorites.FavoriteTeamsLocalDataSourceImpl
import thisissadeghi.kickoff.data.app.repository.favorites.FavoriteTeamsRepository
import thisissadeghi.kickoff.data.app.repository.favorites.FavoriteTeamsRepositoryImpl
import thisissadeghi.kickoff.data.app.timezone.TimeZoneLocalDataSource
import thisissadeghi.kickoff.data.app.timezone.TimeZoneLocalDataSourceImpl
import thisissadeghi.kickoff.data.app.timezone.TimeZoneRepository
import thisissadeghi.kickoff.data.app.timezone.TimeZoneRepositoryImpl

/**
 * App-specific (Kickoff domain) persisted-state DI: favorite teams + match timezone.
 *
 * This is the `data.app` tier's only DI module — the single strip point for downstream
 * templates. Removing the `data.app` package means dropping this module + its `includes(...)`
 * line in `dataModule`. The backends it relies on (`PreferencesManager`) stay in the
 * generic `localDataSourceModule`.
 */
internal val appDataModule: Module =
    module {
        // Local data sources
        singleOf(::TimeZoneLocalDataSourceImpl).bind<TimeZoneLocalDataSource>()
        singleOf(::FavoriteTeamsLocalDataSourceImpl).bind<FavoriteTeamsLocalDataSource>()

        // Repositories
        singleOf(::TimeZoneRepositoryImpl).bind<TimeZoneRepository>()
        singleOf(::FavoriteTeamsRepositoryImpl).bind<FavoriteTeamsRepository>()
    }
