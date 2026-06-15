package thisissadeghi.kickoff.common.timezone

import platform.Foundation.NSUserDefaults

internal class IosTimeZonePreferenceStore : TimeZonePreferenceStore {
    private val defaults = NSUserDefaults.standardUserDefaults

    override fun getTimeZoneId(): String? = defaults.stringForKey(KEY)

    override fun setTimeZoneId(id: String?) {
        if (id == null) defaults.removeObjectForKey(KEY) else defaults.setObject(id, KEY)
    }

    private companion object {
        const val KEY = "app_timezone_id"
    }
}
