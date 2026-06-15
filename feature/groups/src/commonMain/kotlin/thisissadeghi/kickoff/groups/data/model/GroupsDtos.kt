package thisissadeghi.kickoff.groups.data.model

import kotlinx.collections.immutable.ImmutableList

enum class FixtureStatus { LIVE, FINISHED, UPCOMING }

data class GroupsDto(
    val groups: ImmutableList<String>,
    val standings: ImmutableList<StandingRowDto>,
    val fixtures: ImmutableList<FixtureDto>,
)

data class TeamDto(
    val code: String,
    val nameEn: String,
    val nameFa: String? = null,
    val flagUrl: String,
)

data class StandingRowDto(
    val rank: Int,
    val team: TeamDto,
    val played: Int,
    val won: Int,
    val drawn: Int,
    val lost: Int,
    val goalsFor: Int,
    val goalsAgainst: Int,
    val goalDifference: Int,
    val points: Int,
)

data class FixtureDto(
    val id: String,
    val homeTeam: TeamDto,
    val awayTeam: TeamDto,
    val homeScore: Int? = null,
    val awayScore: Int? = null,
    val status: FixtureStatus,
    val liveMinuteLabel: String? = null,
    val dateLabel: String? = null,
    val kickoffTimeLabel: String? = null,
)
