package thisissadeghi.kickoff.matches.data.datasource

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.matches.data.model.GameItem
import thisissadeghi.kickoff.matches.data.model.StadiumItem
import thisissadeghi.kickoff.matches.data.model.TeamItem

interface MatchesRemoteDataSource {
    suspend fun getGames(): Either<List<GameItem>>

    suspend fun getTeams(): Either<List<TeamItem>>

    suspend fun getStadiums(): Either<List<StadiumItem>>
}
