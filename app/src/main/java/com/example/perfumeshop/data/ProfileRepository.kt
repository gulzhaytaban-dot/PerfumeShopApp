package com.example.perfumeshop.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

data class Profile(
    val name: String = "",
    val email: String = ""
)

// Own DataStore file, separate from settings and favourites
private val Context.profileDataStore by preferencesDataStore(name = "profile")

class ProfileRepository(private val context: Context) {

    private val nameKey = stringPreferencesKey("name")
    private val emailKey = stringPreferencesKey("email")

    val profile: Flow<Profile> = context.profileDataStore.data.map { prefs ->
        Profile(
            name = prefs[nameKey].orEmpty(),
            email = prefs[emailKey].orEmpty()
        )
    }

    suspend fun save(name: String, email: String) {
        context.profileDataStore.edit { prefs ->
            prefs[nameKey] = name.trim()
            prefs[emailKey] = email.trim()
        }
    }

    suspend fun clear() {
        context.profileDataStore.edit { prefs -> prefs.clear() }
    }
}