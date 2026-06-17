package thisissadeghi.kickoff.data.app.timezone

/** Reads/writes the persisted IANA time zone id. `null` ⇒ nothing stored yet. */
internal interface TimeZoneLocalDataSource {
    suspend fun getTimeZoneId(): String?

    suspend fun setTimeZoneId(id: String)
}
