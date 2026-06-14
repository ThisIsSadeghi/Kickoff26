package thisissadeghi.kickoff.groups.data.datasource

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.groups.data.model.GameItem
import thisissadeghi.kickoff.groups.data.model.TeamItem

interface GroupsRemoteDataSource {
    suspend fun getGames(): Either<List<GameItem>>

    suspend fun getTeams(): Either<List<TeamItem>>
}
