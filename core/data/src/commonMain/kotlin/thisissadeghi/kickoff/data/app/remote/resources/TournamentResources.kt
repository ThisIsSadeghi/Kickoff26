package thisissadeghi.kickoff.data.app.remote.resources

import io.ktor.resources.Resource

/**
 * Shared tournament endpoints. Declared once here; every feature that needs games/teams/stadiums
 * goes through [thisissadeghi.kickoff.data.app.remote.datasource.TournamentRemoteDataSource]
 * instead of redeclaring these resources per feature.
 */
@Resource("/get/games")
class GamesResource

@Resource("/get/teams")
class TeamsResource

@Resource("/get/stadiums")
class StadiumsResource
