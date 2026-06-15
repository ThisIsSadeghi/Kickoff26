package thisissadeghi.kickoff.matches.data.model

import kotlinx.collections.immutable.ImmutableList

enum class MatchesTab { GROUP_STAGE, KNOCKOUT }

enum class MatchStatus { LIVE, FINISHED, UPCOMING }

enum class KnockoutSide { HOME, AWAY }

data class MatchesDto(
    val matchdays: ImmutableList<Int>,
    val groups: ImmutableList<String>,
    val dateSections: ImmutableList<MatchDateSectionDto>,
    val knockoutRounds: ImmutableList<KnockoutRoundDto>,
    val final: KnockoutFinalDto,
)

data class MatchDateSectionDto(
    val dateLabel: String,
    val matches: ImmutableList<MatchDto>,
)

data class MatchDto(
    val id: String,
    val group: String,
    val homeTeam: TeamDto,
    val awayTeam: TeamDto,
    val homeScore: Int? = null,
    val awayScore: Int? = null,
    val status: MatchStatus,
    val liveMinuteLabel: String? = null,
    val kickoffTimeLabel: String? = null,
    val stadiumName: String,
    val stadiumLocation: String,
)

data class TeamDto(
    val code: String,
    val nameEn: String,
    val nameFa: String? = null,
    val flagUrl: String,
)

data class KnockoutRoundDto(
    val roundLabel: String,
    val ties: ImmutableList<KnockoutTieDto>,
)

data class KnockoutTieDto(
    val homeTeam: TeamDto? = null,
    val awayTeam: TeamDto? = null,
    val homeScore: String? = null,
    val awayScore: String? = null,
    val winner: KnockoutSide? = null,
)

data class KnockoutFinalDto(
    val dateLabel: String,
    val stadiumName: String,
    val stadiumLocation: String,
)
