package thisissadeghi.kickoff.teams.data.repository

import kickoff26.feature.teams.generated.resources.Res
import kickoff26.feature.teams.generated.resources.error_message
import kotlinx.collections.immutable.toImmutableList
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.common.ErrorModel
import thisissadeghi.kickoff.data.app.model.GameItem
import thisissadeghi.kickoff.data.app.model.TeamItem
import thisissadeghi.kickoff.data.app.remote.datasource.TournamentRemoteDataSource
import thisissadeghi.kickoff.data.app.repository.favorites.FavoriteTeamsRepository
import thisissadeghi.kickoff.teams.data.model.TeamDto
import thisissadeghi.kickoff.teams.data.model.TeamGroupDto
import thisissadeghi.kickoff.teams.data.model.TeamsDto

class TeamsRepositoryImpl(
    private val remoteDataSource: TournamentRemoteDataSource,
    private val favoriteTeamsRepository: FavoriteTeamsRepository,
) : TeamsRepository {
    private var cachedGames: List<GameItem>? = null
    private var cachedTeams: List<TeamItem>? = null

    override suspend fun getTeams(): Either<TeamsDto> {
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

        return Either.Success(buildTeamsDto())
    }

    override fun toggleFavorite(teamCode: String): Either<TeamsDto> {
        favoriteTeamsRepository.toggleFavorite(teamCode)

        if (cachedGames == null || cachedTeams == null) {
            return Either.Failure(ErrorModel.Resource(Res.string.error_message))
        }

        return Either.Success(buildTeamsDto())
    }

    private fun buildTeamsDto(): TeamsDto {
        val games = cachedGames.orEmpty()
        val teams = cachedTeams.orEmpty()

        val teamsById = teams.associateBy { it.id }
        val favoriteCodes = favoriteTeamsRepository.favoriteTeamCodes.value

        val groupStageGames = games.filter { it.type == "group" }

        val groupLetters =
            groupStageGames
                .map { it.group }
                .distinct()
                .sorted()

        val groups =
            groupLetters
                .map { letter ->
                    val groupGames = groupStageGames.filter { it.group == letter }

                    val teamIds =
                        groupGames
                            .flatMap { listOf(it.homeTeamId, it.awayTeamId) }
                            .distinct()

                    val teamDtos =
                        teamIds
                            .mapNotNull { teamId ->
                                teamsById[teamId]?.let { toTeamDto(it, favoriteCodes) }
                            }.toImmutableList()

                    TeamGroupDto(letter = letter, teams = teamDtos)
                }.toImmutableList()

        return TeamsDto(groups = groups)
    }

    private fun toTeamDto(
        item: TeamItem,
        favoriteCodes: Set<String>,
    ): TeamDto =
        TeamDto(
            code = item.fifaCode,
            nameEn = item.nameEn,
            nameFa = item.nameFa,
            flagUrl = item.flag,
            isFavorite = item.fifaCode in favoriteCodes,
        )
}
