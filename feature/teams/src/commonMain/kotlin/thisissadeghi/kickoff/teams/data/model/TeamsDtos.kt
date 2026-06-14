package thisissadeghi.kickoff.teams.data.model

import kotlinx.collections.immutable.ImmutableList

data class TeamsDto(
    val groups: ImmutableList<TeamGroupDto>,
)

data class TeamGroupDto(
    val letter: String,
    val teams: ImmutableList<TeamDto>,
)

data class TeamDto(
    val code: String,
    val name: String,
    val flagUrl: String,
    val isFavorite: Boolean = false,
)
