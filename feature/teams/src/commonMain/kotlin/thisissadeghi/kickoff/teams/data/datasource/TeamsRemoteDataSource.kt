package thisissadeghi.kickoff.teams.data.datasource

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.teams.data.model.GameItem
import thisissadeghi.kickoff.teams.data.model.TeamItem

interface TeamsRemoteDataSource {
    suspend fun getGames(): Either<List<GameItem>>

    suspend fun getTeams(): Either<List<TeamItem>>
}
