package com.egsdevelopment.grocerio.dish.usecases.dishes

import com.egsdevelopment.grocerio.dish.manager.DishesManager
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveCurrentDishes
    @Inject
    constructor(
        private val dishesManager: DishesManager,
    ) {
        operator fun invoke(): Flow<List<DishWithIngredients>> {
            return dishesManager.observeCurrentDishes()
        }
    }
