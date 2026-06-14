package thisissadeghi.kickoff.today.data.datasource

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.today.data.model.GameItem
import thisissadeghi.kickoff.today.data.model.StadiumItem
import thisissadeghi.kickoff.today.data.model.TeamItem

interface TodayRemoteDataSource {
    suspend fun getGames(): Either<List<GameItem>>

    suspend fun getTeams(): Either<List<TeamItem>>

    suspend fun getStadiums(): Either<List<StadiumItem>>
}
