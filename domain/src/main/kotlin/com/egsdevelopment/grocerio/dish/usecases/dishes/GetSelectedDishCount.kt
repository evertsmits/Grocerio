package com.egsdevelopment.grocerio.dish.usecases.dishes

import com.egsdevelopment.grocerio.dish.manager.DishesManager
import javax.inject.Inject

class GetSelectedDishCount
    @Inject
    constructor(
        private val dishesManager: DishesManager,
    ) {
        operator fun invoke(): Int {
            return dishesManager.getSelectedDishCount()
        }
    }
