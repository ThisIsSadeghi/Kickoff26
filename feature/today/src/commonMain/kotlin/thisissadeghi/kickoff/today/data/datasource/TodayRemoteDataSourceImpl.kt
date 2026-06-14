package thisissadeghi.kickoff.today.data.datasource

import kotlinx.serialization.Serializable
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.data.remote.network.ktor.ApiClient
import thisissadeghi.kickoff.today.data.model.GameItem
import thisissadeghi.kickoff.today.data.model.StadiumItem
import thisissadeghi.kickoff.today.data.model.TeamItem
import thisissadeghi.kickoff.today.data.remote.GamesResource
import thisissadeghi.kickoff.today.data.remote.StadiumsResource
import thisissadeghi.kickoff.today.data.remote.TeamsResource

@Serializable private data class GamesEnvelope(
    val games: List<GameItem>,
)

@Serializable private data class TeamsEnvelope(
    val teams: List<TeamItem>,
)

@Serializable private data class StadiumsEnvelope(
    val stadiums: List<StadiumItem>,
)

class TodayRemoteDataSourceImpl(
    private val apiClient: ApiClient,
) : TodayRemoteDataSource {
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
