package thisissadeghi.kickoff.data.timezone

import kotlinx.coroutines.flow.first
import thisissadeghi.kickoff.data.local.pref.PreferencesManager

internal class TimeZoneLocalDataSourceImpl(
    private val preferencesManager: PreferencesManager,
) : TimeZoneLocalDataSource {
    override suspend fun getTimeZoneId(): String? = preferencesManager.getString(KEY).first()?.takeIf { it.isNotEmpty() }

    override suspend fun setTimeZoneId(id: String) {
        preferencesManager.putString(KEY, id)
    }

    private companion object {
        const val KEY = "timezone_id"
    }
}
