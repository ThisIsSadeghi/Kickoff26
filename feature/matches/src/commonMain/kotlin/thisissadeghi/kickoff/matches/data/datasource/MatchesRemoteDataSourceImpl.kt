package thisissadeghi.kickoff.matches.data.datasource

import kotlinx.serialization.Serializable
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.data.remote.network.ktor.ApiClient
import thisissadeghi.kickoff.matches.data.model.GameItem
import thisissadeghi.kickoff.matches.data.model.StadiumItem
import thisissadeghi.kickoff.matches.data.model.TeamItem
import thisissadeghi.kickoff.matches.data.remote.GamesResource
import thisissadeghi.kickoff.matches.data.remote.StadiumsResource
import thisissadeghi.kickoff.matches.data.remote.TeamsResource

@Serializable private data class GamesEnvelope(
    val games: List<GameItem>,
)

@Serializable private data class TeamsEnvelope(
    val teams: List<TeamItem>,
)

@Serializable private data class StadiumsEnvelope(
    val stadiums: List<StadiumItem>,
)

class MatchesRemoteDataSourceImpl(
    private val apiClient: ApiClient,
) : MatchesRemoteDataSource {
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

    override suspend fun getStadiums(): Either<List<StadiumItem>> =
        when (val r: Either<StadiumsEnvelope> = apiClient.get(StadiumsResource())) {
            is Either.Success -> Either.Success(r.data.stadiums)
            is Either.Failure -> Either.Failure(r.error)
        }
}
