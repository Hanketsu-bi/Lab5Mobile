package com.yourlastname.lab5mobile.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "search_preferences")

class SearchPreferences(
    private val context: Context
) {
    private val searchQueryKey = stringPreferencesKey("search_query")

    val savedSearchQuery: Flow<String> =
        context.dataStore.data.map { preferences ->
            preferences[searchQueryKey] ?: ""
        }

    suspend fun saveSearchQuery(query: String) {
        context.dataStore.edit { preferences ->
            preferences[searchQueryKey] = query
        }
    }
}