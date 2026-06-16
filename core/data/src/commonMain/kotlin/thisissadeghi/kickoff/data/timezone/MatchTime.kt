package thisissadeghi.kickoff.data.timezone

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime

// API local_date is venue local time — each stadium has its own timezone.
private val STADIUM_TIMEZONES =
    mapOf(
        "1" to "America/Mexico_City",   // Mexico City (Azteca)
        "2" to "America/Mexico_City",   // Guadalajara
        "3" to "America/Monterrey",     // Monterrey
        "4" to "America/Chicago",       // Dallas
        "5" to "America/Chicago",       // Houston
        "6" to "America/Chicago",       // Kansas City
        "7" to "America/New_York",      // Atlanta
        "8" to "America/New_York",      // Miami
        "9" to "America/New_York",      // Boston
        "10" to "America/New_York",     // Philadelphia
        "11" to "America/New_York",     // New York / New Jersey
        "12" to "America/Toronto",      // Toronto
        "13" to "America/Vancouver",    // Vancouver
        "14" to "America/Los_Angeles",  // Seattle
        "15" to "America/Los_Angeles",  // San Francisco Bay Area
        "16" to "America/Los_Angeles",  // Los Angeles
    )

/** Returns the IANA timezone for the venue with the given stadium ID. Falls back to Eastern if unknown. */
fun venueTimeZone(stadiumId: String): TimeZone =
    TimeZone.of(STADIUM_TIMEZONES[stadiumId] ?: "America/New_York")

/**
 * Parses an API "MM/dd/yyyy HH:mm" timestamp (expressed in [venueTimeZone]) and converts it to
 * the equivalent date & time in [targetTimeZone].
 */
fun convertApiDateTime(
    localDate: String,
    venueTimeZone: TimeZone,
    targetTimeZone: TimeZone,
): LocalDateTime {
    val (datePart, timePart) = localDate.split(" ")
    val (month, day, year) = datePart.split("/").map { it.toInt() }
    val (hour, minute) = timePart.split(":").map { it.toInt() }
    return LocalDateTime(year, month, day, hour, minute)
        .toInstant(venueTimeZone)
        .toLocalDateTime(targetTimeZone)
}

/** "HH:mm", zero-padded. */
fun LocalDateTime.toKickoffTimeLabel(): String = "${hour.toString().padStart(2, '0')}:${minute.toString().padStart(2, '0')}"
