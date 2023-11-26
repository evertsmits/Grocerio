package com.egsdevelopment.grocerio.dish.usecases.database

import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.dish.models.Dish
import javax.inject.Inject

class MultiInsertDishes
    @Inject
    constructor(
        private val databaseManager: DatabaseManager<Dish>,
    ) {
        suspend operator fun invoke(dishes: List<Dish>): Result<Unit> {
            return databaseManager.storeAllData(dishes)
        }
    }
