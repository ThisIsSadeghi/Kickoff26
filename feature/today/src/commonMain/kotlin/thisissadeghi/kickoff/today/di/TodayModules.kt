package thisissadeghi.kickoff.today.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import thisissadeghi.kickoff.today.data.datasource.TodayRemoteDataSource
import thisissadeghi.kickoff.today.data.datasource.TodayRemoteDataSourceImpl
import thisissadeghi.kickoff.today.data.repository.TodayRepository
import thisissadeghi.kickoff.today.data.repository.TodayRepositoryImpl
import thisissadeghi.kickoff.today.presentation.TodayViewModel

val todayModule: Module =
    module {
        singleOf(::TodayRemoteDataSourceImpl).bind<TodayRemoteDataSource>()
        singleOf(::TodayRepositoryImpl).bind<TodayRepository>()
        viewModelOf(::TodayViewModel)
    }
