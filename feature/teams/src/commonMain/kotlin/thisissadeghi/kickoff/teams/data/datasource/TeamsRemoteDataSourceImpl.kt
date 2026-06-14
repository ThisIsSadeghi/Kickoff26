package thisissadeghi.kickoff.teams.data.datasource

import kotlinx.serialization.Serializable
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.data.remote.network.ktor.ApiClient
import thisissadeghi.kickoff.teams.data.model.GameItem
import thisissadeghi.kickoff.teams.data.model.TeamItem
import thisissadeghi.kickoff.teams.data.remote.GamesResource
import thisissadeghi.kickoff.teams.data.remote.TeamsResource

@Serializable private data class GamesEnvelope(
    val games: List<GameItem>,
)

@Serializable private data class TeamsEnvelope(
    val teams: List<TeamItem>,
)

class TeamsRemoteDataSourceImpl(
    private val apiClient: ApiClient,
) : TeamsRemoteDataSource {
    override suspend fun getGames(): Either<List<GameItem>> =
        when (val r: Either<GamesEnvelope> = apiClient.get(GamesResource())) {
            is Either.Success -> Either.Success(r.data.games)
            is Either.Failure -> Either.Failure(r.error)
        }

    override suspend fun getTeams(): Either<List<TeamItem>> =
        when (val r: Either<TeamsEnvelope> = apiClient.get(TeamsResource())) {
            is Either.Success -> Either.Success(r.data.teams)
            is Either.Failure -> Either.Failure(r.error)
        }
}
