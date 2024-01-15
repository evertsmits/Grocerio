package com.egsdevelopment.grocerio.dish.usecases.database

import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.dish.models.Dish
import javax.inject.Inject

class FetchDishForId
    @Inject
    constructor(
        private val dishDatabaseManager: DatabaseManager<Dish>,
    ) {
        suspend operator fun invoke(dishId: Int): Result<Dish> {
            return dishDatabaseManager.fetchForId(dishId)
        }
    }
