package com.example.userpreferencesapp.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

class UserPreferencesRepository(private val context: Context) {

    private companion object {
        val SHOW_LESS_DESSERTS = booleanPreferencesKey("show_less_desserts")
    }

    val showLessDesserts: Flow<Boolean> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[SHOW_LESS_DESSERTS] ?: false
        }

    suspend fun saveShowLessDessertsPreference(showLessDesserts: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[SHOW_LESS_DESSERTS] = showLessDesserts
        }
    }
}
