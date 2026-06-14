package thisissadeghi.kickoff.today.data.repository

import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.common.favorites.FavoriteTeamsRepository
import thisissadeghi.kickoff.today.data.datasource.TodayRemoteDataSource
import thisissadeghi.kickoff.today.data.model.FollowingTeamDto
import thisissadeghi.kickoff.today.data.model.GameItem
import thisissadeghi.kickoff.today.data.model.MatchDto
import thisissadeghi.kickoff.today.data.model.TeamDto
import thisissadeghi.kickoff.today.data.model.TeamItem
import thisissadeghi.kickoff.today.data.model.TodayDto
import kotlin.time.Clock

private val MONTH_NAMES =
    arrayOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")

private val DAYS_IN_MONTH = arrayOf(31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)

class TodayRepositoryImpl(
    private val dataSource: TodayRemoteDataSource,
    private val favoriteTeamsRepository: FavoriteTeamsRepository,
) : TodayRepository {
    override suspend fun getToday(): Either<TodayDto> {
        val teamsResult = dataSource.getTeams()
        if (teamsResult is Either.Failure) return Either.Failure(teamsResult.error)
        val teams = (teamsResult as Either.Success).data
        val teamsMap = teams.associateBy { it.id }
        val teamsByCode = teams.associateBy { it.fifaCode }

        val stadiumsResult = dataSource.getStadiums()
        if (stadiumsResult is Either.Failure) return Either.Failure(stadiumsResult.error)
        val stadiumsMap = (stadiumsResult as Either.Success).data.associateBy { it.id }

        val gamesResult = dataSource.getGames()
        if (gamesResult is Either.Failure) return Either.Failure(gamesResult.error)
        val games = (gamesResult as Either.Success).data

        val referenceDate = resolveReferenceDate(games)
        val todayGames = games.filter { it.localDate.startsWith(referenceDate) }.sortedBy { it.localDate }
        val futureGames =
            games
                .filter { it.localDate.substringBefore(" ") > referenceDate }
                .sortedBy { it.localDate }

        fun toTeamDto(item: TeamItem?): TeamDto =
            TeamDto(
                code = item?.fifaCode ?: "",
                name = item?.nameEn ?: "",
                flagUrl = item?.flag ?: "",
            )

        fun mapMatch(game: GameItem): MatchDto =
            MatchDto(
                group = game.group,
                homeTeam = toTeamDto(teamsMap[game.homeTeamId]),
                awayTeam = toTeamDto(teamsMap[game.awayTeamId]),
                homeScore = game.homeScore.toIntOrNull(),
                awayScore = game.awayScore.toIntOrNull(),
                kickoffTime = game.localDate.substringAfter(" "),
                isLive = game.timeElapsed == "playing",
                liveMinuteLabel = null,
                stadiumName = stadiumsMap[game.stadiumId]?.nameEn ?: "",
                stadiumLocation = stadiumsMap[game.stadiumId]?.cityEn ?: "",
                matchDateLabel = formatMatchDateLabel(game.localDate, referenceDate),
            )

        val followingTeams =
            favoriteTeamsRepository.favoriteTeamCodes.value.mapNotNull { code ->
                val team = teamsByCode[code] ?: return@mapNotNull null
                val nextGame =
                    futureGames.firstOrNull { it.homeTeamId == team.id || it.awayTeamId == team.id }
                        ?: return@mapNotNull null
                val opponentId = if (nextGame.homeTeamId == team.id) nextGame.awayTeamId else nextGame.homeTeamId
                FollowingTeamDto(
                    team = toTeamDto(team),
                    nextOpponentCode = teamsMap[opponentId]?.fifaCode ?: "",
                    nextMatchDateLabel = formatMatchDateLabel(nextGame.localDate, referenceDate),
                )
            }

        return Either.Success(
            TodayDto(
                matches = todayGames.map(::mapMatch),
                followingTeams = followingTeams,
                upcomingMatches = futureGames.take(5).map(::mapMatch),
            ),
        )
    }
}

/**
 * The fixture date "Today's Matches"/"Upcoming" are anchored to: the earliest fixture
 * date on or after the device's current date, falling back to the tournament's last
 * fixture date once the device clock has passed every fixture. This makes both
 * sections track tournament progress instead of being frozen on matchday 1.
 */
private fun resolveReferenceDate(games: List<GameItem>): String {
    val now = Clock.System.todayIn(TimeZone.currentSystemDefault())
    val (year, month, day) = now.toString().split("-")
    val currentDate = "$month/$day/$year"

    val fixtureDates = games.map { it.localDate.substringBefore(" ") }.distinct().sorted()
    return fixtureDates.firstOrNull { it >= currentDate } ?: fixtureDates.lastOrNull() ?: currentDate
}

private fun formatMatchDateLabel(
    localDate: String,
    referenceDate: String,
): String {
    val datePart = localDate.substringBefore(" ")
    val tomorrow = addOneDay(referenceDate)
    if (datePart == tomorrow) return "Tomorrow"

    val (month, day) = parseMonthDay(datePart)
    return "${MONTH_NAMES[month - 1]} $day"
}

private fun addOneDay(date: String): String {
    val (month, day, year) = parseMonthDayYear(date)
    val daysInCurrentMonth = DAYS_IN_MONTH[month - 1]

    var newMonth = month
    var newDay = day + 1
    var newYear = year

    if (newDay > daysInCurrentMonth) {
        newDay = 1
        newMonth += 1
        if (newMonth > 12) {
            newMonth = 1
            newYear += 1
        }
    }

    return "${newMonth.pad()}/${newDay.pad()}/$newYear"
}

private fun parseMonthDay(date: String): Pair<Int, Int> {
    val parts = date.split("/")
    val month = parts[0].toIntOrNull() ?: 1
    val day = parts[1].toIntOrNull() ?: 1
    return month to day
}

private fun parseMonthDayYear(date: String): Triple<Int, Int, Int> {
    val parts = date.split("/")
    val month = parts[0].toIntOrNull() ?: 1
    val day = parts[1].toIntOrNull() ?: 1
    val year = parts[2].toIntOrNull() ?: 2026
    return Triple(month, day, year)
}

private fun Int.pad(): String = this.toString().padStart(2, '0')
