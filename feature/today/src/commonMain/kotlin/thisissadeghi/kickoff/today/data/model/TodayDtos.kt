package thisissadeghi.kickoff.today.data.model

data class TodayDto(
    val matches: List<MatchDto>,
    val followingTeams: List<FollowingTeamDto>,
    val upcomingMatches: List<MatchDto>,
)

data class MatchDto(
    val group: String,
    val homeTeam: TeamDto,
    val awayTeam: TeamDto,
    val homeScore: Int? = null,
    val awayScore: Int? = null,
    val kickoffTime: String,
    val isLive: Boolean = false,
    val liveMinuteLabel: String? = null,
    val stadiumName: String,
    val stadiumLocation: String,
    val matchDateLabel: String,
)

data class TeamDto(
    val code: String,
    val nameEn: String,
    val nameFa: String? = null,
    val flagUrl: String,
)

data class FollowingTeamDto(
    val team: TeamDto,
    val nextOpponentCode: String,
    val nextMatchDateLabel: String,
)
