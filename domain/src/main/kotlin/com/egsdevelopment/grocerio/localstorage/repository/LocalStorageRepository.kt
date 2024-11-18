package com.egsdevelopment.grocerio.localstorage.repository

import kotlinx.coroutines.flow.Flow

interface LocalStorageRepository {
    suspend fun saveHasCompletedOnboarding(hasCompletedOnboarding: Boolean)

    suspend fun getHasCompletedOnboarding(): Flow<Boolean>
}
