package thisissadeghi.kickoff.data.app.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Shared tournament wire models — the canonical DTOs for the `/get/games`, `/get/teams`,
 * and `/get/stadiums` endpoints. Consumed cross-feature (groups, matches, teams, today) via
 * [thisissadeghi.kickoff.data.app.remote.datasource.TournamentRemoteDataSource]; each feature
 * maps these into its own presentation DTOs. Fields are the union of every feature's needs.
 */
@Serializable
data class GameItem(
    val id: String,
    @SerialName("home_team_id") val homeTeamId: String,
    @SerialName("away_team_id") val awayTeamId: String,
    @SerialName("home_score") val homeScore: String = "",
    @SerialName("away_score") val awayScore: String = "",
    val group: String,
    @SerialName("local_date") val localDate: String,
    @SerialName("time_elapsed") val timeElapsed: String,
    // Defaulted: not declared by every consumer (e.g. `today` omits matchday/type/finished,
    // `teams` omits stadium_id) — defaults keep deserialization safe whichever subset a row carries.
    val matchday: String = "",
    val type: String = "",
    val finished: String = "",
    @SerialName("stadium_id") val stadiumId: String = "",
    @SerialName("home_team_label") val homeTeamLabel: String? = null,
    @SerialName("away_team_label") val awayTeamLabel: String? = null,
    @SerialName("home_team_name_en") val homeTeamNameEn: String? = null,
    @SerialName("away_team_name_en") val awayTeamNameEn: String? = null,
)

@Serializable
data class TeamItem(
    val id: String,
    @SerialName("name_en") val nameEn: String,
    @SerialName("name_fa") val nameFa: String? = null,
    val flag: String,
    @SerialName("fifa_code") val fifaCode: String,
)

@Serializable
data class StadiumItem(
    val id: String,
    @SerialName("name_en") val nameEn: String,
    @SerialName("city_en") val cityEn: String,
)
