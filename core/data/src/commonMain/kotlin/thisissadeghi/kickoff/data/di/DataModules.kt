package thisissadeghi.kickoff.data.di

import org.koin.core.module.Module
import org.koin.dsl.module
import thisissadeghi.kickoff.data.app.di.appDataModule

/**
 * Aggregates the data-layer Koin modules (binders, remote/local data sources,
 * and their platform-specific bindings) into a single module.
 *
 * [appDataModule] is the app-specific (`data.app`) tier — the single strip point for
 * downstream templates (drop the include + the `data.app` package). This is the one
 * sanctioned generic → `data.app` reference; the boundary check exempts this file.
 */
val dataModule: Module =
    module {
        includes(
            binder,
            RemoteDataSourceModule,
            platformRemoteDataSourceModule,
            localDataSourceModule,
            platformLocalDataSourceModule,
            appDataModule,
        )
    }
