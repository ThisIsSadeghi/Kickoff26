package thisissadeghi.kickoff.data.app.datasource.local.favorites

import kotlinx.coroutines.flow.first
import thisissadeghi.kickoff.data.local.pref.PreferencesManager

internal class FavoriteTeamsLocalDataSourceImpl(
    private val preferencesManager: PreferencesManager,
) : FavoriteTeamsLocalDataSource {
    override suspend fun getFavorites(): Set<String> =
        preferencesManager
            .getString(KEY)
            .first()
            ?.split(SEPARATOR)
            ?.filter { it.isNotBlank() }
            ?.toSet()
            .orEmpty()

    override suspend fun setFavorites(codes: Set<String>) {
        preferencesManager.putString(KEY, codes.joinToString(SEPARATOR))
    }

    private companion object {
        const val KEY = "favorite_team_codes"
        const val SEPARATOR = ","
    }
}
