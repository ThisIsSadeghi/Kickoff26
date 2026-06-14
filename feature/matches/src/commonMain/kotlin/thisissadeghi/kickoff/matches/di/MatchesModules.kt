package thisissadeghi.kickoff.matches.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import thisissadeghi.kickoff.matches.data.datasource.MatchesRemoteDataSource
import thisissadeghi.kickoff.matches.data.datasource.MatchesRemoteDataSourceImpl
import thisissadeghi.kickoff.matches.data.repository.MatchesRepository
import thisissadeghi.kickoff.matches.data.repository.MatchesRepositoryImpl
import thisissadeghi.kickoff.matches.presentation.MatchesViewModel

val matchesModule: Module =
    module {
        singleOf(::MatchesRemoteDataSourceImpl).bind<MatchesRemoteDataSource>()
        singleOf(::MatchesRepositoryImpl).bind<MatchesRepository>()
        viewModelOf(::MatchesViewModel)
    }
