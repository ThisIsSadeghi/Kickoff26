package thisissadeghi.kickoff.matches.data.repository

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.matches.data.model.MatchesDto

interface MatchesRepository {
    suspend fun getMatches(
        matchday: Int,
        group: String,
    ): Either<MatchesDto>
}
