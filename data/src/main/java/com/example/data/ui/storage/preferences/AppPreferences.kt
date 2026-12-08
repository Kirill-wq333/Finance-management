package com.example.data.ui.storage.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

data class AppPreferences(
    val isOnboardingCompleted: Boolean = false,
    val isLoggedIn: Boolean = false,
    val userToken: String? = null,
    val userId: Int? = null
)

class AppPreferencesImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    private companion object {
        val IS_ONBOARDING_COMPLETED = booleanPreferencesKey("is_onboarding_completed")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val USER_TOKEN = stringPreferencesKey("user_token")
        val USER_ID = intPreferencesKey("user_id")
        val CART_ITEMS = stringSetPreferencesKey("cart_items")

        val AUTH_DESTINATION = stringPreferencesKey("auth_destination")
    }

    val appPreferences: Flow<AppPreferences> = dataStore.data
        .map { preferences ->
            AppPreferences(
                isOnboardingCompleted = preferences[IS_ONBOARDING_COMPLETED] ?: false,
                isLoggedIn = preferences[IS_LOGGED_IN] ?: false,
                userToken = preferences[USER_TOKEN],
                userId = preferences[USER_ID]
            )
        }


    suspend fun saveAuthDestination(destination: String) {
        dataStore.edit { preferences ->
            preferences[AUTH_DESTINATION] = destination
        }
    }

    fun getAuthDestination(): String? = runBlocking {
        dataStore.data.first()[AUTH_DESTINATION]
    }

    suspend fun getAppPreferences(): AppPreferences {
        val prefs = dataStore.data.first()
        return AppPreferences(
            isOnboardingCompleted = prefs[IS_ONBOARDING_COMPLETED] ?: false,
            isLoggedIn = prefs[IS_LOGGED_IN] ?: false,
            userToken = prefs[USER_TOKEN],
            userId = prefs[USER_ID]
        )
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        dataStore.edit { preferences ->
            preferences[IS_ONBOARDING_COMPLETED] = completed
        }
    }

    suspend fun setUserLoggedIn(loggedIn: Boolean) {
        dataStore.edit { preferences ->
            preferences[IS_LOGGED_IN] = loggedIn
        }
    }

    fun getUserToken(): String? = runBlocking {
        dataStore.data.first()[USER_TOKEN]
    }

    suspend fun setUserToken(token: String?) {
        dataStore.edit { preferences ->
            if (token != null) {
                preferences[USER_TOKEN] = token
            } else {
                preferences.remove(USER_TOKEN)
            }
        }
    }

    suspend fun clearAllUserData() {
        dataStore.edit { preferences ->
            preferences[IS_LOGGED_IN] = false
            preferences.remove(USER_TOKEN)
            preferences.remove(USER_ID)
            preferences.remove(CART_ITEMS)
            preferences.remove(AUTH_DESTINATION)  // ← чистим и выбор тоже
        }
    }
}