package thisissadeghi.kickoff.data.timezone

/** Reads/writes the persisted IANA time zone id. `null` ⇒ nothing stored yet. */
internal interface TimeZoneLocalDataSource {
    suspend fun getTimeZoneId(): String?

    suspend fun setTimeZoneId(id: String)
}
