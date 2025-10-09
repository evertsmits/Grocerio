package com.egsdevelopment.grocerio.presentation.ui.state.mapper.dish

import com.egsdevelopment.grocerio.dish.models.Dish
import com.egsdevelopment.grocerio.presentation.ui.state.display.dish.DishDisplayModel
import javax.inject.Inject

class DishDisplayModelMapper @Inject constructor() {

    fun mapDomainList(list: List<Dish>): List<DishDisplayModel> {
        return list.map { dish ->
            mapDomainItem(dish)
        }
    }

    private fun mapDomainItem(dish: Dish): DishDisplayModel {
        return DishDisplayModel(
            dishId = dish.id,
            dishName = dish.name,
            isSelected = dish.isSelected
        )
    }
}