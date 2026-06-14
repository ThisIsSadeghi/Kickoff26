package thisissadeghi.kickoff.groups.data.repository

import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.groups.data.model.GroupsDto

interface GroupsRepository {
    suspend fun getGroups(selectedGroup: String): Either<GroupsDto>
}
