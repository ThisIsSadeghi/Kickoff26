package thisissadeghi.kickoff.matches.data.repository

import kickoff26.feature.matches.generated.resources.Res
import kickoff26.feature.matches.generated.resources.knockout_quarter_finals
import kickoff26.feature.matches.generated.resources.knockout_round_of_16
import kickoff26.feature.matches.generated.resources.knockout_round_of_32
import kickoff26.feature.matches.generated.resources.knockout_semi_finals
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import org.jetbrains.compose.resources.getString
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.data.app.model.GameItem
import thisissadeghi.kickoff.data.app.model.StadiumItem
import thisissadeghi.kickoff.data.app.model.TeamItem
import thisissadeghi.kickoff.data.app.remote.datasource.TournamentRemoteDataSource
import thisissadeghi.kickoff.data.app.timezone.TimeZoneRepository
import thisissadeghi.kickoff.data.app.timezone.convertApiDateTime
import thisissadeghi.kickoff.data.app.timezone.toKickoffTimeLabel
import thisissadeghi.kickoff.data.app.timezone.venueTimeZone
import thisissadeghi.kickoff.matches.data.model.KnockoutFinalDto
import thisissadeghi.kickoff.matches.data.model.KnockoutRoundDto
import thisissadeghi.kickoff.matches.data.model.KnockoutSide
import thisissadeghi.kickoff.matches.data.model.KnockoutTieDto
import thisissadeghi.kickoff.matches.data.model.MatchDateSectionDto
import thisissadeghi.kickoff.matches.data.model.MatchDto
import thisissadeghi.kickoff.matches.data.model.MatchStatus
import thisissadeghi.kickoff.matches.data.model.MatchesDto
import thisissadeghi.kickoff.matches.data.model.TeamDto

private val MONTH_NAMES =
    arrayOf(
        "January",
        "February",
        "March",
        "April",
        "May",
        "June",
        "July",
        "August",
        "September",
        "October",
        "November",
        "December",
    )

private val DAY_NAMES =
    arrayOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")

private val KNOCKOUT_ROUND_TYPES = listOf("r32", "r16", "qf", "sf")

class MatchesRepositoryImpl(
    private val remoteDataSource: TournamentRemoteDataSource,
    private val timeZoneRepository: TimeZoneRepository,
) : MatchesRepository {
    private var cachedGames: List<GameItem>? = null
    private var cachedTeams: List<TeamItem>? = null
    private var cachedStadiums: List<StadiumItem>? = null

    override suspend fun getMatches(
        matchday: Int,
        group: String,
    ): Either<MatchesDto> {
        if (cachedGames == null || cachedTeams == null || cachedStadiums == null) {
            val teamsResult = remoteDataSource.getTeams()
            if (teamsResult is Either.Failure) return Either.Failure(teamsResult.error)
            val teams = (teamsResult as Either.Success).data

            val stadiumsResult = remoteDataSource.getStadiums()
            if (stadiumsResult is Either.Failure) return Either.Failure(stadiumsResult.error)
            val stadiums = (stadiumsResult as Either.Success).data

            val gamesResult = remoteDataSource.getGames()
            if (gamesResult is Either.Failure) return Either.Failure(gamesResult.error)
            val games = (gamesResult as Either.Success).data

            cachedTeams = teams
            cachedStadiums = stadiums
            cachedGames = games
        }

        return Either.Success(buildMatchesDto(matchday, group))
    }

    private suspend fun buildMatchesDto(
        matchday: Int,
        group: String,
    ): MatchesDto {
        val games = cachedGames.orEmpty()
        val teams = cachedTeams.orEmpty()
        val stadiums = cachedStadiums.orEmpty()

        val teamsById = teams.associateBy { it.id }
        val stadiumsById = stadiums.associateBy { it.id }

        val groupGames = games.filter { it.type == "group" }

        val timeZone = timeZoneRepository.timeZone.value

        val matchdays =
            groupGames
                .map { it.matchday.toInt() }
                .distinct()
                .sorted()
                .toImmutableList()

        val groups =
            groupGames
                .map { it.group }
                .distinct()
                .sorted()
                .toImmutableList()

        val dateSections =
            buildDateSections(
                groupGames = groupGames,
                teamsById = teamsById,
                stadiumsById = stadiumsById,
                matchday = matchday,
                group = group,
                timeZone = timeZone,
            )

        val knockoutRounds = buildKnockoutRounds(games, teamsById)
        val final = buildFinal(games, stadiumsById, timeZone)

        return MatchesDto(
            matchdays = matchdays,
            groups = groups,
            dateSections = dateSections,
            knockoutRounds = knockoutRounds,
            final = final,
        )
    }

    private fun buildDateSections(
        groupGames: List<GameItem>,
        teamsById: Map<String, TeamItem>,
        stadiumsById: Map<String, StadiumItem>,
        matchday: Int,
        group: String,
        timeZone: TimeZone,
    ): ImmutableList<MatchDateSectionDto> {
        val filteredGames =
            groupGames.filter {
                it.matchday.toInt() == matchday && it.group == group
            }

        val matches = filteredGames.map { toMatchDto(it, teamsById, stadiumsById, timeZone) }

        val dateTimeByMatchId =
            filteredGames.associate { it.id to convertApiDateTime(it.localDate, venueTimeZone(it.stadiumId), timeZone) }

        return matches
            .groupBy { formatDateHeaderLabel(dateTimeByMatchId.getValue(it.id)) }
            .entries
            .sortedBy { (_, sectionMatches) -> sectionMatches.minOf { dateTimeByMatchId.getValue(it.id) } }
            .map { (dateLabel, sectionMatches) ->
                val sortedMatches =
                    sectionMatches.sortedBy { dateTimeByMatchId.getValue(it.id) }
                MatchDateSectionDto(dateLabel = dateLabel, matches = sortedMatches.toImmutableList())
            }.toImmutableList()
    }

    private fun toMatchDto(
        game: GameItem,
        teamsById: Map<String, TeamItem>,
        stadiumsById: Map<String, StadiumItem>,
        timeZone: TimeZone,
    ): MatchDto {
        val status =
            when {
                game.finished == "TRUE" -> MatchStatus.FINISHED
                game.timeElapsed == "live" -> MatchStatus.LIVE
                else -> MatchStatus.UPCOMING
            }

        val stadium = stadiumsById[game.stadiumId]

        return MatchDto(
            id = game.id,
            group = game.group,
            homeTeam = toTeamDto(teamsById.getValue(game.homeTeamId)),
            awayTeam = toTeamDto(teamsById.getValue(game.awayTeamId)),
            homeScore = if (status == MatchStatus.UPCOMING) null else game.homeScore.toIntOrNull(),
            awayScore = if (status == MatchStatus.UPCOMING) null else game.awayScore.toIntOrNull(),
            status = status,
            liveMinuteLabel = null,
            kickoffTimeLabel =
                if (status == MatchStatus.UPCOMING) {
                    convertApiDateTime(game.localDate, venueTimeZone(game.stadiumId), timeZone).toKickoffTimeLabel()
                } else {
                    null
                },
            stadiumName = stadium?.nameEn.orEmpty(),
            stadiumLocation = stadium?.cityEn.orEmpty(),
        )
    }

    private suspend fun buildKnockoutRounds(
        games: List<GameItem>,
        teamsById: Map<String, TeamItem>,
    ): ImmutableList<KnockoutRoundDto> =
        KNOCKOUT_ROUND_TYPES
            .map { type ->
                val ties =
                    games
                        .filter { it.type == type }
                        .sortedBy { it.id.toIntOrNull() ?: 0 }
                        .map { toKnockoutTieDto(it, teamsById) }
                        .toImmutableList()

                KnockoutRoundDto(roundLabel = roundLabelFor(type), ties = ties)
            }.toImmutableList()

    private suspend fun roundLabelFor(type: String): String =
        when (type) {
            "r32" -> getString(Res.string.knockout_round_of_32)
            "r16" -> getString(Res.string.knockout_round_of_16)
            "qf" -> getString(Res.string.knockout_quarter_finals)
            "sf" -> getString(Res.string.knockout_semi_finals)
            else -> ""
        }

    private fun toKnockoutTieDto(
        game: GameItem,
        teamsById: Map<String, TeamItem>,
    ): KnockoutTieDto {
        val isFinished = game.finished == "TRUE"

        val homeTeam = if (game.homeTeamId == "0") null else teamsById[game.homeTeamId]?.let(::toTeamDto)
        val awayTeam = if (game.awayTeamId == "0") null else teamsById[game.awayTeamId]?.let(::toTeamDto)

        val homeScore = if (isFinished) game.homeScore else null
        val awayScore = if (isFinished) game.awayScore else null

        val winner =
            if (isFinished) {
                val home = game.homeScore.toIntOrNull() ?: 0
                val away = game.awayScore.toIntOrNull() ?: 0
                if (home > away) KnockoutSide.HOME else KnockoutSide.AWAY
            } else {
                null
            }

        return KnockoutTieDto(
            homeTeam = homeTeam,
            awayTeam = awayTeam,
            homeScore = homeScore,
            awayScore = awayScore,
            winner = winner,
        )
    }

    private fun buildFinal(
        games: List<GameItem>,
        stadiumsById: Map<String, StadiumItem>,
        timeZone: TimeZone,
    ): KnockoutFinalDto {
        val finalGame = games.first { it.type == "final" }
        val stadium = stadiumsById[finalGame.stadiumId]

        return KnockoutFinalDto(
            dateLabel = formatFinalDateLabel(convertApiDateTime(finalGame.localDate, venueTimeZone(finalGame.stadiumId), timeZone)),
            stadiumName = stadium?.nameEn.orEmpty(),
            stadiumLocation = stadium?.cityEn.orEmpty(),
        )
    }

    private fun toTeamDto(item: TeamItem): TeamDto =
        TeamDto(
            code = item.fifaCode,
            nameEn = item.nameEn,
            nameFa = item.nameFa,
            flagUrl = item.flag,
        )
}

/** "Friday, June 12" — weekday + month + day, in the user's selected time zone. */
private fun formatDateHeaderLabel(dateTime: LocalDateTime): String {
    val dayName = DAY_NAMES[dateTime.dayOfWeek.ordinal]
    val monthName = MONTH_NAMES[dateTime.month.ordinal]
    return "$dayName, $monthName ${dateTime.day}"
}

/** "July 19, 2026" — month + day + year, no weekday, in the user's selected time zone. */
private fun formatFinalDateLabel(dateTime: LocalDateTime): String {
    val monthName = MONTH_NAMES[dateTime.month.ordinal]
    return "$monthName ${dateTime.day}, ${dateTime.year}"
}
