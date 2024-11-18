package com.egsdevelopment.grocerio.dish.usecases.database

import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.dish.manager.DishesManager
import com.egsdevelopment.grocerio.dish.models.Dish
import javax.inject.Inject

class UpdateDish
    @Inject
    constructor(
        private val databaseManager: DatabaseManager<Dish>,
        private val dishesManager: DishesManager,
    ) {
        suspend operator fun invoke(dish: Dish): Result<Unit> {
            return databaseManager.updateWithId(dish.id, dish)
                .onSuccess { dishesManager.fetchDishesFromDB() }
        }
    }
