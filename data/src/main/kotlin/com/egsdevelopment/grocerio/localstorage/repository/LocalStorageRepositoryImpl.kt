package com.egsdevelopment.grocerio.localstorage.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LocalStorageRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : LocalStorageRepository {

    private companion object {
        const val DATA_STORE_PREFERENCES_NAME = "grocerio_datastore_preferences"
        const val DATA_STORE_PREFERENCES_KEY_HAS_COMPLETED_ONBOARDING = "has_completed_onboarding"
    }

    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = DATA_STORE_PREFERENCES_NAME)


    override suspend fun saveHasCompletedOnboarding(hasCompletedOnboarding: Boolean) {
        context.dataStore.updateData { preferences ->
            preferences.toMutablePreferences()
                .apply {
                    this[booleanPreferencesKey(DATA_STORE_PREFERENCES_KEY_HAS_COMPLETED_ONBOARDING)] = hasCompletedOnboarding
                }
        }
    }

    override suspend fun getHasCompletedOnboarding(): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[booleanPreferencesKey(DATA_STORE_PREFERENCES_KEY_HAS_COMPLETED_ONBOARDING)] ?: false
        }
    }
}