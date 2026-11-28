package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.shutterPoseDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "shutterpose_prefs"
)

class FavoritesRepository(private val context: Context) {

    private object Keys {
        val SAVED_POSE_IDS = stringSetPreferencesKey("saved_pose_ids")
        val DARK_THEME_ENABLED = booleanPreferencesKey("dark_theme_enabled")
    }

    val savedPoseIds: Flow<Set<String>> = context.shutterPoseDataStore.data.map { prefs ->
        prefs[Keys.SAVED_POSE_IDS] ?: emptySet()
    }

    val isDarkTheme: Flow<Boolean> = context.shutterPoseDataStore.data.map { prefs ->
        prefs[Keys.DARK_THEME_ENABLED] ?: true
    }

    suspend fun toggleFavorite(poseId: String): Boolean {
        var added = false
        context.shutterPoseDataStore.edit { prefs ->
            val current = prefs[Keys.SAVED_POSE_IDS]?.toMutableSet() ?: mutableSetOf()
            if (current.contains(poseId)) {
                current.remove(poseId)
                added = false
            } else {
                current.add(poseId)
                added = true
            }
            prefs[Keys.SAVED_POSE_IDS] = current
        }
        return added
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.shutterPoseDataStore.edit { prefs ->
            prefs[Keys.DARK_THEME_ENABLED] = enabled
        }
    }
}
