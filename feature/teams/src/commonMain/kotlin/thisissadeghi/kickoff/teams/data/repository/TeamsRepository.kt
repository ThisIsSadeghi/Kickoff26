package thisissadeghi.kickoff.teams.data.repository

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.teams.data.model.TeamsDto

interface TeamsRepository {
    suspend fun getTeams(): Either<TeamsDto>

    fun toggleFavorite(teamCode: String): Either<TeamsDto>
}
