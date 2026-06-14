package thisissadeghi.kickoff.today.data.repository

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.today.data.model.TodayDto

interface TodayRepository {
    suspend fun getToday(): Either<TodayDto>
}
