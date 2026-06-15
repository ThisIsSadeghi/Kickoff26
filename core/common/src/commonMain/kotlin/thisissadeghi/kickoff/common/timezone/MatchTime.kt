package thisissadeghi.kickoff.common.timezone

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime

/** Timezone the worldcup26.ir API expresses `local_date` fields in (Washington, DC / EDT). */
val API_TIME_ZONE: TimeZone = TimeZone.of("America/New_York")

/**
 * Parses an API "MM/dd/yyyy HH:mm" timestamp (expressed in Washington, DC time [API_TIME_ZONE]) and converts it to
 * the equivalent date & time in [targetTimeZone].
 */
fun convertApiDateTime(
    localDate: String,
    targetTimeZone: TimeZone,
): LocalDateTime {
    val (datePart, timePart) = localDate.split(" ")
    val (month, day, year) = datePart.split("/").map { it.toInt() }
    val (hour, minute) = timePart.split(":").map { it.toInt() }
    return LocalDateTime(year, month, day, hour, minute)
        .toInstant(API_TIME_ZONE)
        .toLocalDateTime(targetTimeZone)
}

/** "HH:mm", zero-padded. */
fun LocalDateTime.toKickoffTimeLabel(): String = "${hour.toString().padStart(2, '0')}:${minute.toString().padStart(2, '0')}"
