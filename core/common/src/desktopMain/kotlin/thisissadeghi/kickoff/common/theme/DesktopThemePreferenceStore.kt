package thisissadeghi.kickoff.common.theme

import java.util.prefs.Preferences

internal class DesktopThemePreferenceStore : ThemePreferenceStore {
    private val prefs = Preferences.userRoot().node("common/theme")

    override fun getThemeMode(): AppThemeMode? =
        prefs.get(KEY, null)?.let { name ->
            AppThemeMode.entries.firstOrNull { it.name == name }
        }

    override fun setThemeMode(mode: AppThemeMode?) {
        if (mode == null) prefs.remove(KEY) else prefs.put(KEY, mode.name)
    }

    private companion object {
        const val KEY = "theme_mode"
    }
}
