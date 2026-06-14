package thisissadeghi.kickoff.common.favorites

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Holds the user's favorited team FIFA codes.
 *
 * Exposed as a Koin singleton (see `CommonModules.kt`). Features read
 * [favoriteTeamCodes] to render "followed" teams and call [toggleFavorite]
 * to favorite/unfavorite a team.
 */
class FavoriteTeamsRepository {
    private val _favoriteTeamCodes = MutableStateFlow<Set<String>>(emptySet())

    val favoriteTeamCodes: StateFlow<Set<String>> = _favoriteTeamCodes.asStateFlow()

    fun toggleFavorite(teamCode: String) {
        _favoriteTeamCodes.value =
            if (teamCode in _favoriteTeamCodes.value) {
                _favoriteTeamCodes.value - teamCode
            } else {
                _favoriteTeamCodes.value + teamCode
            }
    }
}
