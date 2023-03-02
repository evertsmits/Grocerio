package com.egsdevelopment.grocerio.database.managers

/**
 * @author e.smits
 * @version 1
 * @since 01-03-2023
 * This contract is used for defining a database manager.
 * A database manager should provide the means to store/fetch data from a database
 */
interface DatabaseManager {

    suspend fun preload(): Result<Unit>

    suspend fun <T> fetchAllData(): Result<T>

    suspend fun <T> storeAllData(): Result<Unit>
}