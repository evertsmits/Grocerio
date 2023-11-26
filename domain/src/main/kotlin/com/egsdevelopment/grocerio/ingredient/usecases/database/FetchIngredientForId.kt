package com.egsdevelopment.grocerio.ingredient.usecases.database

import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.ingredient.models.Ingredient
import javax.inject.Inject

class FetchIngredientForId
    @Inject
    constructor(
        private val ingredientDatabaseManager: DatabaseManager<Ingredient>,
    ) {
        suspend operator fun invoke(id: Int): Result<Ingredient> {
            return ingredientDatabaseManager.fetchForId(id)
        }
    }
