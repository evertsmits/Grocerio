package com.egsdevelopment.grocerio.database.usecases

import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import javax.inject.Inject

/**
 * @author e.smits
 * @version 1
 * @since 01-03-2023
 */
class FetchAllDishes @Inject constructor(
    private val databaseManager: DatabaseManager
) {

    operator fun invoke(): Result<String> {
        return databaseManager.fetchAllData()
    }
}