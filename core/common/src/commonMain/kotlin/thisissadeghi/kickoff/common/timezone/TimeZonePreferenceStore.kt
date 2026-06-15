package thisissadeghi.kickoff.common.timezone

/**
 * Persists the user's selected time zone ID across launches.
 *
 * `null` means no preference stored yet ([TimeZoneController] defaults to Asia/Tehran).
 * Platform implementations are bound in `commonPlatformModule` (see `CommonModules`).
 */
interface TimeZonePreferenceStore {
    fun getTimeZoneId(): String?

    fun setTimeZoneId(id: String?)
}
