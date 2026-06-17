package thisissadeghi.kickoff.data.app.timezone

import kotlinx.datetime.TimeZone
import kotlinx.datetime.offsetAt
import kotlin.math.abs
import kotlin.time.Clock

/**
 * Formats this zone's current UTC offset as `"GMT{±H}"` or `"GMT{±H:mm}"` when the
 * offset includes minutes (e.g. Tehran's `+3:30`, India's `+5:30`).
 */
fun TimeZone.offsetLabel(): String {
    val totalMinutes = offsetAt(Clock.System.now()).totalSeconds / 60
    val sign = if (totalMinutes < 0) "-" else "+"
    val absMinutes = abs(totalMinutes)
    val hours = absMinutes / 60
    val minutes = absMinutes % 60
    return if (minutes == 0) "GMT$sign$hours" else "GMT$sign$hours:${minutes.toString().padStart(2, '0')}"
}

/** This zone id's last `/`-segment with `_` replaced by spaces, e.g. `"America/New_York"` → `"New York"`. */
fun TimeZone.cityLabel(): String = id.substringAfterLast('/').replace('_', ' ')

/** Formats this zone as `"GMT{±H[:mm]} ({City})"`, e.g. `"GMT+3:30 (Tehran)"`. */
fun TimeZone.toDisplayLabel(): String = "${offsetLabel()} (${cityLabel()})"
