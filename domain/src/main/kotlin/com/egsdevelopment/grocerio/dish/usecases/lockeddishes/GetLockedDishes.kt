package com.egsdevelopment.grocerio.dish.usecases.lockeddishes

import com.egsdevelopment.grocerio.dish.keeper.LockedDishKeeper
import com.egsdevelopment.grocerio.dish.models.LockedDishEntry
import javax.inject.Inject

class GetLockedDishes @Inject constructor(
    private val lockedDishKeeper: LockedDishKeeper
) {

    operator fun invoke(): MutableList<LockedDishEntry> {
        return lockedDishKeeper.getCurrentLockedDishes()
    }
}