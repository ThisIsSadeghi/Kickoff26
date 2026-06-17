package thisissadeghi.kickoff.groups.data.repository

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.data.app.model.GameItem
import thisissadeghi.kickoff.data.app.model.TeamItem
import thisissadeghi.kickoff.data.app.remote.datasource.TournamentRemoteDataSource
import thisissadeghi.kickoff.data.app.timezone.TimeZoneRepository
import thisissadeghi.kickoff.data.app.timezone.convertApiDateTime
import thisissadeghi.kickoff.data.app.timezone.toKickoffTimeLabel
import thisissadeghi.kickoff.data.app.timezone.venueTimeZone
import thisissadeghi.kickoff.groups.data.model.FixtureDto
import thisissadeghi.kickoff.groups.data.model.FixtureStatus
import thisissadeghi.kickoff.groups.data.model.GroupsDto
import thisissadeghi.kickoff.groups.data.model.StandingRowDto
import thisissadeghi.kickoff.groups.data.model.TeamDto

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
    private val remoteDataSource: TournamentRemoteDataSource,
    private val timeZoneRepository: TimeZoneRepository,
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

        val timeZone = timeZoneRepository.timeZone.value

        val standings = buildStandings(selectedGroupGames, teamsById)
        val fixtures = buildFixtures(selectedGroupGames, teamsById, timeZone)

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
        timeZone: TimeZone,
    ): ImmutableList<FixtureDto> =
        selectedGroupGames
            .sortedWith(
                compareBy<GameItem> { statusPriority(it) }
                    .thenBy { fixtureDateSortKey(it, timeZone) },
            ).map { toFixtureDto(it, teamsById, timeZone) }
            .toImmutableList()

    private fun statusPriority(game: GameItem): Int =
        when {
            game.finished == "TRUE" -> 1
            game.timeElapsed == "live" -> 0
            else -> 2
        }

    /**
     * Sort key for [fixtureDateSortKey]: FINISHED fixtures sort by date descending
     * (most recent first), LIVE/UPCOMING sort by date ascending (soonest first).
     * Negating the underlying epoch-seconds value for FINISHED achieves the
     * descending order within [compareBy]'s ascending sort.
     */
    private fun fixtureDateSortKey(
        game: GameItem,
        timeZone: TimeZone,
    ): Long {
        val epochSeconds = convertApiDateTime(game.localDate, venueTimeZone(game.stadiumId), timeZone).toInstant(timeZone).epochSeconds
        return if (game.finished == "TRUE") -epochSeconds else epochSeconds
    }

    private fun toFixtureDto(
        game: GameItem,
        teamsById: Map<String, TeamItem>,
        timeZone: TimeZone,
    ): FixtureDto {
        val status =
            when {
                game.finished == "TRUE" -> FixtureStatus.FINISHED
                game.timeElapsed == "live" -> FixtureStatus.LIVE
                else -> FixtureStatus.UPCOMING
            }

        val dateTime =
            if (status ==
                FixtureStatus.UPCOMING
            ) {
                convertApiDateTime(game.localDate, venueTimeZone(game.stadiumId), timeZone)
            } else {
                null
            }

        return FixtureDto(
            id = game.id,
            homeTeam = toTeamDto(teamsById.getValue(game.homeTeamId)),
            awayTeam = toTeamDto(teamsById.getValue(game.awayTeamId)),
            homeScore = if (status == FixtureStatus.UPCOMING) null else game.homeScore.toIntOrNull(),
            awayScore = if (status == FixtureStatus.UPCOMING) null else game.awayScore.toIntOrNull(),
            status = status,
            liveMinuteLabel = null,
            dateLabel = dateTime?.let(::formatFixtureDateLabel),
            kickoffTimeLabel = dateTime?.toKickoffTimeLabel(),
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
        nameEn = item.nameEn,
        nameFa = item.nameFa,
        flagUrl = item.flag,
    )

/** "June 24" — month + day, no weekday/year, in the user's selected time zone. */
private fun formatFixtureDateLabel(dateTime: LocalDateTime): String = "${MONTH_NAMES[dateTime.month.ordinal]} ${dateTime.day}"
