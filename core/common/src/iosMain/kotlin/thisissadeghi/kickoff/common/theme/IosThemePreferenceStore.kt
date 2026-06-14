package thisissadeghi.kickoff.common.theme

import platform.Foundation.NSUserDefaults

internal class IosThemePreferenceStore : ThemePreferenceStore {
    private val defaults = NSUserDefaults.standardUserDefaults

    override fun getThemeMode(): AppThemeMode? =
        defaults.stringForKey(KEY)?.let { name ->
            AppThemeMode.entries.firstOrNull { it.name == name }
        }

    override fun setThemeMode(mode: AppThemeMode?) {
        if (mode == null) defaults.removeObjectForKey(KEY) else defaults.setObject(mode.name, KEY)
    }

    private companion object {
        const val KEY = "app_theme_mode"
    }
}
