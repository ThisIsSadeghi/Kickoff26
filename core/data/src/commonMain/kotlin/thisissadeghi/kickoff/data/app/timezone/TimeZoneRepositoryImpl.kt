package thisissadeghi.kickoff.data.app.timezone

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone

/**
 * Seeds the time zone from [TimeZoneLocalDataSource] on creation and writes back on every
 * [setTimeZone]; the in-memory [StateFlow] is the synchronous read source for callers.
 * Defaults to Asia/Tehran.
 */
internal class TimeZoneRepositoryImpl(
    private val localDataSource: TimeZoneLocalDataSource,
) : TimeZoneRepository {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _timeZone = MutableStateFlow(DEFAULT_TIME_ZONE)
    override val timeZone: StateFlow<TimeZone> = _timeZone.asStateFlow()

    init {
        scope.launch {
            localDataSource
                .getTimeZoneId()
                ?.let { id -> runCatching { TimeZone.of(id) }.getOrNull() }
                ?.let { _timeZone.value = it }
        }
    }

    override fun setTimeZone(timeZone: TimeZone) {
        _timeZone.value = timeZone
        scope.launch { localDataSource.setTimeZoneId(timeZone.id) }
    }

    private companion object {
        val DEFAULT_TIME_ZONE: TimeZone = TimeZone.of("Asia/Tehran")
    }
}
