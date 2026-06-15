package thisissadeghi.kickoff.data.local.pref

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Generic string key-value store over DataStore. The single local-persistence entry point
 * shared by every `*LocalDataSource`.
 */
class PreferencesManager(
    private val dataStorePreference: DataStore<Preferences>,
) {
    suspend fun putString(
        key: String,
        value: String,
    ) {
        dataStorePreference.edit { preferences ->
            preferences[stringPreferencesKey(key)] = value
        }
    }

    fun getString(key: String): Flow<String?> =
        dataStorePreference.data.map { preferences ->
            preferences[stringPreferencesKey(key)]
        }

    suspend fun clear() {
        dataStorePreference.edit { preference ->
            preference.clear()
        }
    }
}
