package thisissadeghi.kickoff.today.data.repository

import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.plus
import kotlinx.datetime.todayIn
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.data.app.model.GameItem
import thisissadeghi.kickoff.data.app.model.TeamItem
import thisissadeghi.kickoff.data.app.remote.datasource.TournamentRemoteDataSource
import thisissadeghi.kickoff.data.app.repository.favorites.FavoriteTeamsRepository
import thisissadeghi.kickoff.data.app.timezone.TimeZoneRepository
import thisissadeghi.kickoff.data.app.timezone.convertApiDateTime
import thisissadeghi.kickoff.data.app.timezone.toKickoffTimeLabel
import thisissadeghi.kickoff.data.app.timezone.venueTimeZone
import thisissadeghi.kickoff.today.data.model.FollowingTeamDto
import thisissadeghi.kickoff.today.data.model.MatchDto
import thisissadeghi.kickoff.today.data.model.TeamDto
import thisissadeghi.kickoff.today.data.model.TodayDto
import kotlin.time.Clock

private val MONTH_NAMES =
    arrayOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")

class TodayRepositoryImpl(
    private val dataSource: TournamentRemoteDataSource,
    private val favoriteTeamsRepository: FavoriteTeamsRepository,
    private val timeZoneRepository: TimeZoneRepository,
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

        val timeZone = timeZoneRepository.timeZone.value
        val dateTimeByGameId = games.associate { it.id to convertApiDateTime(it.localDate, venueTimeZone(it.stadiumId), timeZone) }

        val referenceDate = resolveReferenceDate(games, dateTimeByGameId, timeZone)
        val sortedGames = games.sortedBy { dateTimeByGameId.getValue(it.id) }
        val todayGames = sortedGames.filter { dateTimeByGameId.getValue(it.id).date == referenceDate }
        val futureGames = sortedGames.filter { dateTimeByGameId.getValue(it.id).date > referenceDate }

        fun toTeamDto(item: TeamItem?): TeamDto =
            TeamDto(
                code = item?.fifaCode ?: "",
                nameEn = item?.nameEn ?: "",
                nameFa = item?.nameFa,
                flagUrl = item?.flag ?: "",
            )

        fun mapMatch(game: GameItem): MatchDto {
            val dateTime = dateTimeByGameId.getValue(game.id)
            return MatchDto(
                group = game.group,
                homeTeam = toTeamDto(teamsMap[game.homeTeamId]),
                awayTeam = toTeamDto(teamsMap[game.awayTeamId]),
                homeScore = game.homeScore.toIntOrNull(),
                awayScore = game.awayScore.toIntOrNull(),
                kickoffTime = dateTime.toKickoffTimeLabel(),
                isLive = game.timeElapsed == "live",
                liveMinuteLabel = null,
                stadiumName = stadiumsMap[game.stadiumId]?.nameEn ?: "",
                stadiumLocation = stadiumsMap[game.stadiumId]?.cityEn ?: "",
                matchDateLabel = formatMatchDateLabel(dateTime.date, referenceDate),
            )
        }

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
                    nextMatchDateLabel =
                        formatMatchDateLabel(dateTimeByGameId.getValue(nextGame.id).date, referenceDate),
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
 * date on or after the current date in the user's selected time zone, falling back to
 * the tournament's last fixture date once that date has passed every fixture. This makes
 * both sections track tournament progress instead of being frozen on matchday 1.
 */
private fun resolveReferenceDate(
    games: List<GameItem>,
    dateTimeByGameId: Map<String, LocalDateTime>,
    timeZone: TimeZone,
): LocalDate {
    val today = Clock.System.todayIn(timeZone)
    val fixtureDates = games.map { dateTimeByGameId.getValue(it.id).date }.distinct().sorted()
    return fixtureDates.firstOrNull { it >= today } ?: fixtureDates.lastOrNull() ?: today
}

private fun formatMatchDateLabel(
    date: LocalDate,
    referenceDate: LocalDate,
): String {
    if (date == referenceDate.plus(1, DateTimeUnit.DAY)) return "Tomorrow"
    return "${MONTH_NAMES[date.month.ordinal]} ${date.day}"
}
