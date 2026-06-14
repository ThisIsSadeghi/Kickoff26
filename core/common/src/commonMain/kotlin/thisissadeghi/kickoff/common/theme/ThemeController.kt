package thisissadeghi.kickoff.common.theme

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Holds the currently selected [AppThemeMode] and persists changes.
 *
 * Exposed as a Koin singleton (see `initKoin.kt`). The app root collects
 * [themeMode] and feeds it to `XTheme`; the settings screen calls [setThemeMode].
 */
class ThemeController(
    private val store: ThemePreferenceStore,
) {
    private val _themeMode = MutableStateFlow(store.getThemeMode() ?: AppThemeMode.SYSTEM)

    val themeMode: StateFlow<AppThemeMode> = _themeMode.asStateFlow()

    fun setThemeMode(mode: AppThemeMode) {
        store.setThemeMode(mode)
        _themeMode.value = mode
    }
}
