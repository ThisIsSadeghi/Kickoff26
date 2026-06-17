package thisissadeghi.kickoff.data.app.timezone

import kotlinx.coroutines.flow.StateFlow
import kotlinx.datetime.TimeZone

/**
 * Holds the selected [TimeZone] and persists it across launches.
 *
 * Exposed as a Koin singleton (see `PreferencesModule.kt`). Defaults to Asia/Tehran, not the
 * device default. The settings screen calls [setTimeZone]; features that display kickoff
 * times collect [timeZone] to localize them.
 */
interface TimeZoneRepository {
    val timeZone: StateFlow<TimeZone>

    fun setTimeZone(timeZone: TimeZone)
}
