package thisissadeghi.kickoff.groups.data.repository

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.groups.data.datasource.GroupsRemoteDataSource
import thisissadeghi.kickoff.groups.data.model.FixtureDto
import thisissadeghi.kickoff.groups.data.model.FixtureStatus
import thisissadeghi.kickoff.groups.data.model.GameItem
import thisissadeghi.kickoff.groups.data.model.GroupsDto
import thisissadeghi.kickoff.groups.data.model.StandingRowDto
import thisissadeghi.kickoff.groups.data.model.TeamDto
import thisissadeghi.kickoff.groups.data.model.TeamItem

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

class GroupsRepositoryImpl(
    private val remoteDataSource: GroupsRemoteDataSource,
) : GroupsRepository {
    private var cachedGames: List<GameItem>? = null
    private var cachedTeams: List<TeamItem>? = null

    override suspend fun getGroups(selectedGroup: String): Either<GroupsDto> {
        if (cachedGames == null || cachedTeams == null) {
            val teamsResult = remoteDataSource.getTeams()
            if (teamsResult is Either.Failure) return Either.Failure(teamsResult.error)
            val teams = (teamsResult as Either.Success).data

            val gamesResult = remoteDataSource.getGames()
            if (gamesResult is Either.Failure) return Either.Failure(gamesResult.error)
            val games = (gamesResult as Either.Success).data

            cachedTeams = teams
            cachedGames = games
        }

        return Either.Success(buildGroupsDto(selectedGroup))
    }

    private fun buildGroupsDto(selectedGroup: String): GroupsDto {
        val games = cachedGames.orEmpty()
        val teams = cachedTeams.orEmpty()

        val teamsById = teams.associateBy { it.id }

        val groupStageGames = games.filter { it.type == "group" }

        val groups =
            groupStageGames
                .map { it.group }
                .distinct()
                .sorted()
                .toImmutableList()

        val selectedGroupGames = groupStageGames.filter { it.group == selectedGroup }

        val standings = buildStandings(selectedGroupGames, teamsById)
        val fixtures = buildFixtures(selectedGroupGames, teamsById)

        return GroupsDto(
            groups = groups,
            standings = standings,
            fixtures = fixtures,
        )
    }

    private fun buildStandings(
        selectedGroupGames: List<GameItem>,
        teamsById: Map<String, TeamItem>,
    ): ImmutableList<StandingRowDto> {
        val teamIds =
            (selectedGroupGames.map { it.homeTeamId } + selectedGroupGames.map { it.awayTeamId })
                .distinct()

        val totals = teamIds.associateWith { StandingTotals() }

        val finishedGames = selectedGroupGames.filter { it.finished == "TRUE" }

        for (game in finishedGames) {
            val homeGoals = game.homeScore.toIntOrNull() ?: 0
            val awayGoals = game.awayScore.toIntOrNull() ?: 0

            val home = totals.getValue(game.homeTeamId)
            val away = totals.getValue(game.awayTeamId)

            home.played += 1
            away.played += 1

            home.goalsFor += homeGoals
            home.goalsAgainst += awayGoals
            away.goalsFor += awayGoals
            away.goalsAgainst += homeGoals

            when {
                homeGoals > awayGoals -> {
                    home.won += 1
                    away.lost += 1
                }
                homeGoals < awayGoals -> {
                    away.won += 1
                    home.lost += 1
                }
                else -> {
                    home.drawn += 1
                    away.drawn += 1
                }
            }
        }

        return teamIds
            .map { teamId ->
                val totalsForTeam = totals.getValue(teamId)
                val team = toTeamDto(teamsById.getValue(teamId))
                val goalDifference = totalsForTeam.goalsFor - totalsForTeam.goalsAgainst
                val points = totalsForTeam.won * 3 + totalsForTeam.drawn

                StandingRowDto(
                    rank = 0,
                    team = team,
                    played = totalsForTeam.played,
                    won = totalsForTeam.won,
                    drawn = totalsForTeam.drawn,
                    lost = totalsForTeam.lost,
                    goalsFor = totalsForTeam.goalsFor,
                    goalsAgainst = totalsForTeam.goalsAgainst,
                    goalDifference = goalDifference,
                    points = points,
                )
            }.sortedWith(
                compareByDescending<StandingRowDto> { it.points }
                    .thenByDescending { it.goalDifference }
                    .thenByDescending { it.goalsFor }
                    .thenBy { it.team.code },
            ).mapIndexed { index, row -> row.copy(rank = index + 1) }
            .toImmutableList()
    }

    private fun buildFixtures(
        selectedGroupGames: List<GameItem>,
        teamsById: Map<String, TeamItem>,
    ): ImmutableList<FixtureDto> =
        selectedGroupGames
            .sortedWith(
                compareBy<GameItem> { statusPriority(it) }
                    .thenBy { fixtureDateSortKey(it) },
            ).map { toFixtureDto(it, teamsById) }
            .toImmutableList()

    private fun statusPriority(game: GameItem): Int =
        when {
            game.finished == "TRUE" -> 1
            game.timeElapsed == "playing" -> 0
            else -> 2
        }

    /**
     * Sort key for [fixtureDateSortKey]: FINISHED fixtures sort by date descending
     * (most recent first), LIVE/UPCOMING sort by date ascending (soonest first).
     * Negating the underlying "MM/dd/yyyy HH:mm" sortable value for FINISHED
     * achieves the descending order within [compareBy]'s ascending sort.
     */
    private fun fixtureDateSortKey(game: GameItem): Long {
        val (month, day, year) = parseMonthDayYear(game.localDate)
        val timePart = game.localDate.substringAfter(" ", "")
        val (hour, minute) = parseHourMinute(timePart)
        val sortableValue =
            (((year.toLong() * 100 + month) * 100 + day) * 100 + hour) * 100 + minute

        return if (game.finished == "TRUE") -sortableValue else sortableValue
    }

    private fun toFixtureDto(
        game: GameItem,
        teamsById: Map<String, TeamItem>,
    ): FixtureDto {
        val status =
            when {
                game.finished == "TRUE" -> FixtureStatus.FINISHED
                game.timeElapsed == "playing" -> FixtureStatus.LIVE
                else -> FixtureStatus.UPCOMING
            }

        return FixtureDto(
            id = game.id,
            homeTeam = toTeamDto(teamsById.getValue(game.homeTeamId)),
            awayTeam = toTeamDto(teamsById.getValue(game.awayTeamId)),
            homeScore = if (status == FixtureStatus.UPCOMING) null else game.homeScore.toIntOrNull(),
            awayScore = if (status == FixtureStatus.UPCOMING) null else game.awayScore.toIntOrNull(),
            status = status,
            liveMinuteLabel = null,
            dateLabel = if (status == FixtureStatus.UPCOMING) formatFixtureDateLabel(game.localDate) else null,
            kickoffTimeLabel = if (status == FixtureStatus.UPCOMING) formatKickoffTime(game.localDate) else null,
        )
    }
}

private class StandingTotals(
    var played: Int = 0,
    var won: Int = 0,
    var drawn: Int = 0,
    var lost: Int = 0,
    var goalsFor: Int = 0,
    var goalsAgainst: Int = 0,
)

private fun toTeamDto(item: TeamItem): TeamDto =
    TeamDto(
        code = item.fifaCode,
        name = item.nameEn,
        flagUrl = item.flag,
    )

/** "June 24" — month + day, no weekday/year, parsed from "MM/dd/yyyy HH:mm". */
private fun formatFixtureDateLabel(localDate: String): String {
    val (month, day, _) = parseMonthDayYear(localDate)
    return "${MONTH_NAMES[month - 1]} $day"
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

private fun parseHourMinute(timePart: String): Pair<Int, Int> {
    if (timePart.isEmpty()) return 0 to 0
    val parts = timePart.split(":")
    val hour = parts.getOrNull(0)?.toIntOrNull() ?: 0
    val minute = parts.getOrNull(1)?.toIntOrNull() ?: 0
    return hour to minute
}
