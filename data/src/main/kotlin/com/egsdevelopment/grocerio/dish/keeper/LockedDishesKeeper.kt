package com.egsdevelopment.grocerio.dish.keeper

import com.egsdevelopment.grocerio.dish.mapper.LockedDishMapper
import com.egsdevelopment.grocerio.dish.models.LockedDishEntry
import javax.inject.Inject

class LockedDishesKeeper @Inject constructor(
    private val lockedDishMapper: LockedDishMapper
) : LockedDishKeeper {

    private val currentLockedDishes: MutableList<LockedDishEntry> = mutableListOf()

    override suspend fun addDishEntry(dishId: Int, index: Int): Result<Unit> {
        if (currentLockedDishes.find { it.dishId == dishId } == null) {
            currentLockedDishes.add(
                lockedDishMapper.map(
                    dishId = dishId,
                    position = index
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

    override fun offsetPositions(offset: Int) {
        val copiedList = currentLockedDishes.toMutableList()
        //todo make logic that only offsets locked dishes that are needed to be offset
        //that would be a dish that is at the end of the list and any locked dish before it.
        //create a list of locked dishes that can be used with the indexOf to set its offset like
        //copiedList[copiedList.indexOf(itemToOffset)] = item.copy(index = newIndex)
        currentLockedDishes.clear()
        currentLockedDishes.addAll(copiedList)
    }

    /**
     * requirement
     * laatste item locked en eventuele voorliggers daarvan
     *
     */
}