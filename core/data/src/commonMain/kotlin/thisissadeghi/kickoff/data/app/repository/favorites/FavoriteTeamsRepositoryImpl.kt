package thisissadeghi.kickoff.data.app.repository.favorites

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import thisissadeghi.kickoff.data.app.datasource.local.favorites.FavoriteTeamsLocalDataSource

/**
 * Seeds favorites from [FavoriteTeamsLocalDataSource] on creation and writes back on every
 * [toggleFavorite]; the in-memory [StateFlow] is the synchronous read source for callers.
 */
internal class FavoriteTeamsRepositoryImpl(
    private val localDataSource: FavoriteTeamsLocalDataSource,
) : FavoriteTeamsRepository {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _favoriteTeamCodes = MutableStateFlow<Set<String>>(emptySet())
    override val favoriteTeamCodes: StateFlow<Set<String>> = _favoriteTeamCodes.asStateFlow()

    init {
        scope.launch {
            val stored = localDataSource.getFavorites()
            if (stored.isNotEmpty()) _favoriteTeamCodes.value = stored
        }
    }

    override fun toggleFavorite(teamCode: String) {
        val updated =
            _favoriteTeamCodes.value.let { current ->
                if (teamCode in current) current - teamCode else current + teamCode
            }
        _favoriteTeamCodes.value = updated
        scope.launch { localDataSource.setFavorites(updated) }
    }
}
