package thisissadeghi.kickoff.common.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import thisissadeghi.kickoff.common.favorites.FavoriteTeamsRepository
import thisissadeghi.kickoff.common.locale.LanguageController
import thisissadeghi.kickoff.common.theme.ThemeController

/**
 * Created by Ali Sadeghi
 * on 07,May,2025
 */

internal expect val commonPlatformModule: Module

internal val localeModule: Module =
    module {
        singleOf(::LanguageController)
    }

internal val themeModule: Module =
    module {
        singleOf(::ThemeController)
    }

internal val favoritesModule: Module =
    module {
        singleOf(::FavoriteTeamsRepository)
    }

val commonModule: Module =
    module {
        includes(commonPlatformModule, localeModule, themeModule, favoritesModule)
    }
