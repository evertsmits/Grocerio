package com.egsdevelopment.grocerio.dish.usecases.lockeddishes

import com.egsdevelopment.grocerio.dish.keeper.LockedDishKeeper
import javax.inject.Inject

class UnlockDish @Inject constructor(
    private val lockedDishKeeper: LockedDishKeeper
) {

    suspend operator fun invoke(dishId: Int): Result<Unit> {
        return lockedDishKeeper.removeDish(dishId)
    }
}