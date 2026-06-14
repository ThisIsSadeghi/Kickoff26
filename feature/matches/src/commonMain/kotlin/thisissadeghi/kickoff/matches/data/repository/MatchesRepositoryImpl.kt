package thisissadeghi.kickoff.matches.data.repository

import kickoff26.feature.matches.generated.resources.Res
import kickoff26.feature.matches.generated.resources.knockout_quarter_finals
import kickoff26.feature.matches.generated.resources.knockout_round_of_16
import kickoff26.feature.matches.generated.resources.knockout_round_of_32
import kickoff26.feature.matches.generated.resources.knockout_semi_finals
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.datetime.LocalDate
import org.jetbrains.compose.resources.getString
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.matches.data.datasource.MatchesRemoteDataSource
import thisissadeghi.kickoff.matches.data.model.GameItem
import thisissadeghi.kickoff.matches.data.model.KnockoutFinalDto
import thisissadeghi.kickoff.matches.data.model.KnockoutRoundDto
import thisissadeghi.kickoff.matches.data.model.KnockoutSide
import thisissadeghi.kickoff.matches.data.model.KnockoutTieDto
import thisissadeghi.kickoff.matches.data.model.MatchDateSectionDto
import thisissadeghi.kickoff.matches.data.model.MatchDto
import thisissadeghi.kickoff.matches.data.model.MatchStatus
import thisissadeghi.kickoff.matches.data.model.MatchesDto
import thisissadeghi.kickoff.matches.data.model.StadiumItem
import thisissadeghi.kickoff.matches.data.model.TeamDto
import thisissadeghi.kickoff.matches.data.model.TeamItem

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
    private val remoteDataSource: MatchesRemoteDataSource,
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
            )

        val knockoutRounds = buildKnockoutRounds(games, teamsById)
        val final = buildFinal(games, stadiumsById)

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
    ): ImmutableList<MatchDateSectionDto> {
        val filteredGames =
            groupGames.filter {
                it.matchday.toInt() == matchday && it.group == group
            }

        val matches = filteredGames.map { toMatchDto(it, teamsById, stadiumsById) }

        val gamesByMatch = filteredGames.associateBy { it.id }

        return matches
            .groupBy { formatDateHeaderLabel(gamesByMatch.getValue(it.id).localDate) }
            .entries
            .sortedBy { (_, sectionMatches) -> sectionMatches.minOf { gamesByMatch.getValue(it.id).localDate } }
            .map { (dateLabel, sectionMatches) ->
                val sortedMatches =
                    sectionMatches.sortedBy { gamesByMatch.getValue(it.id).localDate }
                MatchDateSectionDto(dateLabel = dateLabel, matches = sortedMatches.toImmutableList())
            }.toImmutableList()
    }

    private fun toMatchDto(
        game: GameItem,
        teamsById: Map<String, TeamItem>,
        stadiumsById: Map<String, StadiumItem>,
    ): MatchDto {
        val status =
            when {
                game.finished == "TRUE" -> MatchStatus.FINISHED
                game.timeElapsed == "playing" -> MatchStatus.LIVE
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
            kickoffTimeLabel = if (status == MatchStatus.UPCOMING) formatKickoffTime(game.localDate) else null,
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
    ): KnockoutFinalDto {
        val finalGame = games.first { it.type == "final" }
        val stadium = stadiumsById[finalGame.stadiumId]

        return KnockoutFinalDto(
            dateLabel = formatFinalDateLabel(finalGame.localDate),
            stadiumName = stadium?.nameEn.orEmpty(),
            stadiumLocation = stadium?.cityEn.orEmpty(),
        )
    }

    private fun toTeamDto(item: TeamItem): TeamDto =
        TeamDto(
            code = item.fifaCode,
            name = item.nameEn,
            flagUrl = item.flag,
        )
}

/** "Friday, June 12" — weekday + month + day, parsed from "MM/dd/yyyy HH:mm". */
private fun formatDateHeaderLabel(localDate: String): String {
    val (month, day, year) = parseMonthDayYear(localDate)
    val date = LocalDate(year, month, day)
    val dayName = DAY_NAMES[date.dayOfWeek.ordinal]
    val monthName = MONTH_NAMES[date.month.ordinal]
    return "$dayName, $monthName $day"
}

/** "July 19, 2026" — month + day + year, no weekday. */
private fun formatFinalDateLabel(localDate: String): String {
    val (month, day, year) = parseMonthDayYear(localDate)
    val monthName = MONTH_NAMES[month - 1]
    return "$monthName $day, $year"
}

/** "HH:mm" from the time portion of "MM/dd/yyyy HH:mm". */
private fun formatKickoffTime(localDate: String): String = localDate.substringAfter(" ")

private fun parseMonthDayYear(localDate: String): Triple<Int, Int, Int> {
    val datePart = localDate.substringBefore(" ")
    val parts = datePart.split("/")
    val month = parts[0].toIntOrNull() ?: 1
    val day = parts[1].toIntOrNull() ?: 1
    val year = parts[2].toIntOrNull() ?: 2026
    return Triple(month, day, year)
}
