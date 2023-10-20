package com.egsdevelopment.grocerio.dish.usecases.lockeddishes

import com.egsdevelopment.grocerio.dish.keeper.LockedDishKeeper
import javax.inject.Inject

class LockDish @Inject constructor(
    private val lockedDishesKeeper: LockedDishKeeper
) {

    suspend operator fun invoke(dishId: Int, index: Int): Result<Unit> {
        return lockedDishesKeeper.addDishEntry(dishId, index)
    }
}