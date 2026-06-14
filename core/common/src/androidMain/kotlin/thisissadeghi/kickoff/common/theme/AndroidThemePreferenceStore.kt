package thisissadeghi.kickoff.common.theme

import android.content.Context
import androidx.core.content.edit

internal class AndroidThemePreferenceStore(
    context: Context,
) : ThemePreferenceStore {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun getThemeMode(): AppThemeMode? =
        prefs.getString(KEY, null)?.let { name ->
            AppThemeMode.entries.firstOrNull { it.name == name }
        }

    override fun setThemeMode(mode: AppThemeMode?) {
        prefs.edit {
            if (mode == null) remove(KEY) else putString(KEY, mode.name)
        }
    }

    private companion object {
        const val PREFS_NAME = "app_theme"
        const val KEY = "theme_mode"
    }
}
