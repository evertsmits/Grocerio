package com.egsdevelopment.grocerio.ingredient.usecases.database

import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.ingredient.models.Ingredient
import javax.inject.Inject

class MultiInsertIngredients
    @Inject
    constructor(
        private val ingredientsDatabaseManager: DatabaseManager<Ingredient>,
    ) {
        suspend operator fun invoke(list: List<Ingredient>): Result<Unit> {
            return ingredientsDatabaseManager.storeAllData(list)
        }
    }
