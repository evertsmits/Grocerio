package com.egsdevelopment.grocerio.dish.usecases.dishes

import com.egsdevelopment.grocerio.dish.manager.DishesManager
import javax.inject.Inject

class FetchDishesFromDB
    @Inject
    constructor(
        private val dishesManager: DishesManager,
    ) {
        suspend operator fun invoke(): Result<Unit> {
            return dishesManager.fetchDishesFromDB()
        }
    }
