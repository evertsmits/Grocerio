package com.egsdevelopment.grocerio.dish.usecases.dishes

import com.egsdevelopment.grocerio.dish.manager.DishesManager
import com.egsdevelopment.grocerio.dish.models.DishesGenerateOptions
import javax.inject.Inject

class GenerateDishes
    @Inject
    constructor(
        private val dishesManager: DishesManager,
    ) {
        operator fun invoke(options: DishesGenerateOptions) {
            return dishesManager.generateDishes(options)
        }
    }
