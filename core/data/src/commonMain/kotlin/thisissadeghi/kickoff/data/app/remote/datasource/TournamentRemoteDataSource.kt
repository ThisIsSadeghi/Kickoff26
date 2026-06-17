package thisissadeghi.kickoff.data.app.remote.datasource

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.data.app.model.GameItem
import thisissadeghi.kickoff.data.app.model.StadiumItem
import thisissadeghi.kickoff.data.app.model.TeamItem

/**
 * Single shared remote source for the tournament reference dataset. Replaces the four identical
 * per-feature `{Feature}RemoteDataSource`s that each redeclared these endpoints + wire models.
 */
interface TournamentRemoteDataSource {
    suspend fun getGames(): Either<List<GameItem>>

    suspend fun getTeams(): Either<List<TeamItem>>

    suspend fun getStadiums(): Either<List<StadiumItem>>
}
