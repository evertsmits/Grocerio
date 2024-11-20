package com.egsdevelopment.grocerio.dish.usecases.dishes

import com.egsdevelopment.grocerio.dish.manager.DishesManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveChangeSelectedStateDish
    @Inject
    constructor(
        private val dishesManager: DishesManager,
    ) {
        operator fun invoke(): Flow<Unit> {
            return dishesManager.observeChangeSelectedStateDish()
        }
    }
