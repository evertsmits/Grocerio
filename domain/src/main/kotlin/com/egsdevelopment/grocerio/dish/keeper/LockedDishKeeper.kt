package com.egsdevelopment.grocerio.dish.keeper

import com.egsdevelopment.grocerio.dish.models.LockedDishEntry

interface LockedDishKeeper {

    suspend fun addDishEntry(dishId: Int, index: Int) : Result<Unit>

    suspend fun removeDish(dishId: Int): Result<Unit>

    fun getCurrentLockedDishes(): MutableList<LockedDishEntry>

    fun offsetPositions(offset: Int)
}