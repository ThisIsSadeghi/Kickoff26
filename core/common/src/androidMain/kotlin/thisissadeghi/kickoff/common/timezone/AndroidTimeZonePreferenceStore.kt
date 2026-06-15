package thisissadeghi.kickoff.common.timezone

import android.content.Context
import androidx.core.content.edit

internal class AndroidTimeZonePreferenceStore(
    context: Context,
) : TimeZonePreferenceStore {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun getTimeZoneId(): String? = prefs.getString(KEY, null)

    override fun setTimeZoneId(id: String?) {
        prefs.edit {
            if (id == null) remove(KEY) else putString(KEY, id)
        }
    }

    private companion object {
        const val PREFS_NAME = "app_timezone"
        const val KEY = "timezone_id"
    }
}
