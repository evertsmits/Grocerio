package com.egsdevelopment.grocerio.dish.mapper

import com.egsdevelopment.grocerio.dish.models.DishEntry
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import javax.inject.Inject

class DishEntryMapper @Inject constructor() {

    fun mapDomainList(
        dishes: List<DishWithIngredients>
    ): List<DishEntry> {
        return dishes.map { dishWithIngredients ->
            mapDomainItem(dishWithIngredients)
        }
    }

    private fun mapDomainItem(dish: DishWithIngredients) : DishEntry {
        return DishEntry(
            dishId = dish.dish.id,
            isLocked = false
        )
    }
}