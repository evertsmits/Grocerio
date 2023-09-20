package com.egsdevelopment.grocerio.dish.keeper

import com.egsdevelopment.grocerio.dish.mapper.LockedDishMapper
import com.egsdevelopment.grocerio.dish.models.LockedDishEntry
import javax.inject.Inject

class LockedDishesKeeper @Inject constructor(
    private val lockedDishMapper: LockedDishMapper
) : LockedDishKeeper {

    private val currentLockedDishes: MutableList<LockedDishEntry> = mutableListOf()

    override suspend fun addDishEntry(dishId: Int, position: Int): Result<Unit> {
        if (currentLockedDishes.find { it.dishId == dishId } == null) {
            currentLockedDishes.add(
                lockedDishMapper.map(
                    dishId = dishId,
                    position = position
                )
            )
        }
        return Result.success(Unit)
    }

    override suspend fun removeDish(dishId: Int): Result<Unit> {
        if (currentLockedDishes.find { it.dishId == dishId } != null) {
            currentLockedDishes.removeIf { it.dishId == dishId }
        }
        return Result.success(Unit)
    }

    override fun getCurrentLockedDishes(): MutableList<LockedDishEntry> {
        return currentLockedDishes
    }
}