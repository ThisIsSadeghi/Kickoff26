package thisissadeghi.kickoff.common.timezone

import java.util.prefs.Preferences

internal class DesktopTimeZonePreferenceStore : TimeZonePreferenceStore {
    private val prefs = Preferences.userRoot().node("common/timezone")

    override fun getTimeZoneId(): String? = prefs.get(KEY, null)

    override fun setTimeZoneId(id: String?) {
        if (id == null) prefs.remove(KEY) else prefs.put(KEY, id)
    }

    private companion object {
        const val KEY = "timezone_id"
    }
}
