package com.egsdevelopment.grocerio.database.manager

import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import javax.inject.Inject

/**
 * @author e.smits
 * @version 1
 * @since 01-03-2023
 */
class RoomDatabaseManager @Inject constructor(): DatabaseManager {
    override suspend fun preload(): Result<Unit> {
        TODO("Not yet implemented")
    }

    override suspend fun <T> fetchAllData(): Result<T> {
        TODO("Not yet implemented")
    }

    override suspend fun <T> storeAllData(): Result<Unit> {
        TODO("Not yet implemented")
    }
}