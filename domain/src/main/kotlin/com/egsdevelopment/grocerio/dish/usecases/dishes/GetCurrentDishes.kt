package com.egsdevelopment.grocerio.dish.usecases.dishes

import com.egsdevelopment.grocerio.dish.manager.DishesManager
import com.egsdevelopment.grocerio.dish.models.DishEntry
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import javax.inject.Inject

class GetCurrentDishes @Inject constructor(
    private val dishesManager: DishesManager
) {

    operator fun invoke(): List<DishWithIngredients> {
        return dishesManager.getCurrentDishes()
    }
}