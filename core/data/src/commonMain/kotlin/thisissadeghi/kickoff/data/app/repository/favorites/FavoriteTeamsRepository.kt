package thisissadeghi.kickoff.data.app.repository.favorites

import kotlinx.coroutines.flow.StateFlow

/**
 * Holds the user's favorited team FIFA codes and persists them across launches.
 *
 * Exposed as a Koin singleton (see `PreferencesModule.kt`). Features read
 * [favoriteTeamCodes] to render "followed" teams and call [toggleFavorite]
 * to favorite/unfavorite a team.
 */
interface FavoriteTeamsRepository {
    val favoriteTeamCodes: StateFlow<Set<String>>

    fun toggleFavorite(teamCode: String)
}
