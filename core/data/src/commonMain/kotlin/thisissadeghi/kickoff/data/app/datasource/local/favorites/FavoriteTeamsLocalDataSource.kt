package thisissadeghi.kickoff.data.app.datasource.local.favorites

/** Reads/writes the persisted set of favorited team FIFA codes. */
internal interface FavoriteTeamsLocalDataSource {
    suspend fun getFavorites(): Set<String>

    suspend fun setFavorites(codes: Set<String>)
}
