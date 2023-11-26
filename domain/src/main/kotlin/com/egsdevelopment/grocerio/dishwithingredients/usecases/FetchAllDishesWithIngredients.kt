package com.egsdevelopment.grocerio.dishwithingredients.usecases

import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import javax.inject.Inject

class FetchAllDishesWithIngredients
    @Inject
    constructor(
        private val dishesWithIngredientsDatabaseManager: DatabaseManager<DishWithIngredients>,
    ) {
        suspend operator fun invoke(): Result<List<DishWithIngredients>> {
            return dishesWithIngredientsDatabaseManager.fetchAllData()
        }
    }
