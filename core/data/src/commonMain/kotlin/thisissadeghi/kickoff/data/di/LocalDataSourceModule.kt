package thisissadeghi.kickoff.data.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.qualifier.Qualifier
import org.koin.core.qualifier.QualifierValue
import org.koin.dsl.bind
import org.koin.dsl.module
import thisissadeghi.kickoff.data.datasource.local.locale.LanguageLocalDataSource
import thisissadeghi.kickoff.data.datasource.local.locale.LanguageLocalDataSourceImpl
import thisissadeghi.kickoff.data.datasource.local.theme.ThemeLocalDataSource
import thisissadeghi.kickoff.data.datasource.local.theme.ThemeLocalDataSourceImpl
import thisissadeghi.kickoff.data.datasource.local.token.TokenLocalDataSource
import thisissadeghi.kickoff.data.datasource.local.token.TokenLocalDataSourceImpl
import thisissadeghi.kickoff.data.local.pref.PreferencesManager
import thisissadeghi.kickoff.data.repository.locale.LanguageRepository
import thisissadeghi.kickoff.data.repository.locale.LanguageRepositoryImpl
import thisissadeghi.kickoff.data.repository.theme.ThemeRepository
import thisissadeghi.kickoff.data.repository.theme.ThemeRepositoryImpl
import thisissadeghi.kickoff.data.repository.token.TokenRepository
import thisissadeghi.kickoff.data.repository.token.TokenRepositoryImpl

internal const val DATA_STORE_FILE_NAME = "prefs.preferences_pb"

object DataStorePathStringQualifier : Qualifier {
    override val value: QualifierValue
        get() = DataStorePathStringQualifier::class.simpleName.toString()
}

internal expect val platformLocalDataSourceModule: Module

internal val localDataSourceModule =
    module {
        single { PreferencesManager(get()) }

        single<DataStore<Preferences>> {
            PreferenceDataStoreFactory.createWithPath(
                produceFile = { get<String>(qualifier = DataStorePathStringQualifier).toPath() },
            )
        }

        // Local data sources
        singleOf(::TokenLocalDataSourceImpl).bind<TokenLocalDataSource>()
        singleOf(::ThemeLocalDataSourceImpl).bind<ThemeLocalDataSource>()
        singleOf(::LanguageLocalDataSourceImpl).bind<LanguageLocalDataSource>()

        // Repositories
        singleOf(::TokenRepositoryImpl).bind<TokenRepository>()
        singleOf(::ThemeRepositoryImpl).bind<ThemeRepository>()
        singleOf(::LanguageRepositoryImpl).bind<LanguageRepository>()
    }

/*
    fun provideAppDatabase(
        @ApplicationContext context: Context,
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "X-db",
        ).build()
    }*/
