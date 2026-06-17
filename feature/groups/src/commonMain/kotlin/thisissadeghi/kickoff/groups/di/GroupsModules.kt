package thisissadeghi.kickoff.groups.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import thisissadeghi.kickoff.groups.data.repository.GroupsRepository
import thisissadeghi.kickoff.groups.data.repository.GroupsRepositoryImpl
import thisissadeghi.kickoff.groups.presentation.GroupsViewModel

val groupsModule: Module =
    module {
        singleOf(::GroupsRepositoryImpl).bind<GroupsRepository>()
        viewModelOf(::GroupsViewModel)
    }
