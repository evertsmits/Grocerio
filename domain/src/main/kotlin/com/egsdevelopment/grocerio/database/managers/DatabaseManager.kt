package com.egsdevelopment.grocerio.database.managers

/**
 * @author e.smits
 * @version 1
 * @since 01-03-2023
 * This contract is used for defining a database manager.
 * A database manager should provide the means to store/fetch data from a database
 */
interface DatabaseManager<T> {
    suspend fun fetchAllData(): Result<List<T>>

    suspend fun fetchForId(id: Int): Result<T>

    suspend fun storeAllData(list: List<T>): Result<Unit>

    suspend fun updateWithId(
        id: Int,
        data: T,
    ): Result<Unit>
}
