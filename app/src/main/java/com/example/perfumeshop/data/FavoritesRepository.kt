package com.example.perfumeshop.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Own DataStore file, separate from the dark-mode settings
private val Context.favoritesDataStore by preferencesDataStore(name = "favorites")

class FavoritesRepository(private val context: Context) {

    private val idsKey = stringSetPreferencesKey("favorite_ids")

    val favoriteIds: Flow<Set<Int>> = context.favoritesDataStore.data.map { prefs ->
        prefs[idsKey].orEmpty().mapNotNull { it.toIntOrNull() }.toSet()
    }

    suspend fun toggle(perfumeId: Int) {
        context.favoritesDataStore.edit { prefs ->
            val current = prefs[idsKey].orEmpty().toMutableSet()
            val id = perfumeId.toString()
            if (!current.add(id)) current.remove(id)
            prefs[idsKey] = current
        }
    }
}