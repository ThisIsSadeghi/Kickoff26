package thisissadeghi.kickoff.matches.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GameItem(
    val id: String,
    @SerialName("home_team_id") val homeTeamId: String,
    @SerialName("away_team_id") val awayTeamId: String,
    @SerialName("home_score") val homeScore: String = "",
    @SerialName("away_score") val awayScore: String = "",
    val group: String,
    val matchday: String,
    val type: String,
    @SerialName("local_date") val localDate: String,
    @SerialName("time_elapsed") val timeElapsed: String,
    val finished: String,
    @SerialName("stadium_id") val stadiumId: String,
    @SerialName("home_team_label") val homeTeamLabel: String? = null,
    @SerialName("away_team_label") val awayTeamLabel: String? = null,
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
