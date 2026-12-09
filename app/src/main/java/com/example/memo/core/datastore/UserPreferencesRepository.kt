package com.example.memo.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

interface UserPreferencesRepository {
    val isWelcomePagePassed: Flow<Boolean>
    suspend fun setWelcomePagePassed(passed: Boolean)
    suspend fun clearAllPreferences()
}

@Singleton
class UserPreferencesRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : UserPreferencesRepository {

    private object PreferencesKeys {
        val WELCOME_PAGE_PASSED = booleanPreferencesKey("welcome_page_passed")
    }

    override val isWelcomePagePassed: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[PreferencesKeys.WELCOME_PAGE_PASSED] ?: false
        }

    override suspend fun setWelcomePagePassed(passed: Boolean) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.WELCOME_PAGE_PASSED] = passed
        }
    }

    override suspend fun clearAllPreferences() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
