package thisissadeghi.kickoff.teams.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import thisissadeghi.kickoff.teams.data.datasource.TeamsRemoteDataSource
import thisissadeghi.kickoff.teams.data.datasource.TeamsRemoteDataSourceImpl
import thisissadeghi.kickoff.teams.data.repository.TeamsRepository
import thisissadeghi.kickoff.teams.data.repository.TeamsRepositoryImpl
import thisissadeghi.kickoff.teams.presentation.TeamsViewModel

val teamsModule: Module =
    module {
        singleOf(::TeamsRemoteDataSourceImpl).bind<TeamsRemoteDataSource>()
        singleOf(::TeamsRepositoryImpl).bind<TeamsRepository>()
        viewModelOf(::TeamsViewModel)
    }
