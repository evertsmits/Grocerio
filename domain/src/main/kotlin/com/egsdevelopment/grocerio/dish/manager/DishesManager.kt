package com.egsdevelopment.grocerio.dish.manager

import com.egsdevelopment.grocerio.dish.models.DishesGenerateOptions
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import kotlinx.coroutines.flow.Flow

interface DishesManager {
    suspend fun fetchDishesFromDB(): Result<Unit>

    fun setLockedStateDishEntry(
        dishId: Int,
        lockedState: Boolean,
    ): Result<Unit>

    fun observeCurrentDishes(): Flow<List<DishWithIngredients>>

    /**
     * Legacy
     */
    fun getCurrentDishes(): List<DishWithIngredients>

    fun generateDishes(options: DishesGenerateOptions)

    fun getSelectedDishCount(): Int
}
