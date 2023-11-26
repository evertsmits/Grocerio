package com.egsdevelopment.grocerio.ingredient.usecases.database

import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.ingredient.models.Ingredient
import javax.inject.Inject

class FetchAllIngredients
    @Inject
    constructor(
        private val ingredientsDatabaseManager: DatabaseManager<Ingredient>,
    ) {
        suspend operator fun invoke(): Result<List<Ingredient>> {
            return ingredientsDatabaseManager.fetchAllData()
        }
    }
