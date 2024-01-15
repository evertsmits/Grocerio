package com.egsdevelopment.grocerio.dish.usecases.dishes

import com.egsdevelopment.grocerio.dish.manager.DishesManager
import javax.inject.Inject

class UnlockDish
    @Inject
    constructor(
        private val dishesManager: DishesManager,
    ) {
        operator fun invoke(dishId: Int): Result<Unit> {
            return dishesManager.setLockedStateDishEntry(dishId, lockedState = false)
        }
    }
