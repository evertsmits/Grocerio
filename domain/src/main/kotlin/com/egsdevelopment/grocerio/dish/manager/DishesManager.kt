package com.egsdevelopment.grocerio.dish.manager

import com.egsdevelopment.grocerio.dish.models.DishEntry
import com.egsdevelopment.grocerio.dish.models.DishesGenerateOptions
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients

interface DishesManager {

    suspend fun fetchDishesFromDB() : Result<Unit>

    fun setLockedStateDishEntry(dishId: Int, lockedState: Boolean): Result<Unit>

    fun getCurrentDishes(): List<DishWithIngredients>

    fun generateDishes(
        options: DishesGenerateOptions
    )
}