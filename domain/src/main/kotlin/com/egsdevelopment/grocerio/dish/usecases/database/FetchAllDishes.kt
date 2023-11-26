package com.egsdevelopment.grocerio.dish.usecases.database

import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.dish.models.Dish
import javax.inject.Inject

/**
 * @author e.smits
 * @version 1
 * @since 01-03-2023
 */
class FetchAllDishes
    @Inject
    constructor(
        private val databaseManager: DatabaseManager<Dish>,
    ) {
        suspend operator fun invoke(): Result<List<Dish>> {
            return databaseManager.fetchAllData()
        }
    }
