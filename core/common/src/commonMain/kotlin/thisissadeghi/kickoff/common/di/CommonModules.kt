package thisissadeghi.kickoff.common.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import thisissadeghi.kickoff.common.favorites.FavoriteTeamsRepository
import thisissadeghi.kickoff.common.locale.LanguageController
import thisissadeghi.kickoff.common.theme.ThemeController
import thisissadeghi.kickoff.common.timezone.TimeZoneController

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

internal val timezoneModule: Module =
    module {
        singleOf(::TimeZoneController)
    }

internal val favoritesModule: Module =
    module {
        singleOf(::FavoriteTeamsRepository)
    }

val commonModule: Module =
    module {
        includes(commonPlatformModule, localeModule, themeModule, timezoneModule, favoritesModule)
    }
