package thisissadeghi.kickoff.common.timezone

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.datetime.TimeZone

/**
 * Holds the currently selected [TimeZone] and persists changes.
 *
 * Exposed as a Koin singleton (see `initKoin.kt`). Defaults to Asia/Tehran, not the
 * device default. The settings screen calls [setTimeZone]; features that display
 * kickoff times collect [timeZone] to localize them.
 */
class TimeZoneController(
    private val store: TimeZonePreferenceStore,
) {
    private val _timeZone =
        MutableStateFlow(
            store.getTimeZoneId()?.let { runCatching { TimeZone.of(it) }.getOrNull() }
                ?: TimeZone.of("Asia/Tehran"),
        )

    val timeZone: StateFlow<TimeZone> = _timeZone.asStateFlow()

    fun setTimeZone(timeZone: TimeZone) {
        store.setTimeZoneId(timeZone.id)
        _timeZone.value = timeZone
    }
}
