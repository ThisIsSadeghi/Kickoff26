package thisissadeghi.kickoff.common.theme

/**
 * Persists the user's selected [AppThemeMode] across launches.
 *
 * `null` means no preference stored yet ([ThemeController] defaults to [AppThemeMode.SYSTEM]).
 * Platform implementations are bound in `commonPlatformModule` (see `CommonModules`).
 */
interface ThemePreferenceStore {
    fun getThemeMode(): AppThemeMode?

    fun setThemeMode(mode: AppThemeMode?)
}
