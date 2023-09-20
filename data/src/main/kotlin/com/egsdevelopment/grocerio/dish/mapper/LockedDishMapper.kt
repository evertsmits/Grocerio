package com.egsdevelopment.grocerio.dish.mapper

import com.egsdevelopment.grocerio.dish.models.Dish
import com.egsdevelopment.grocerio.dish.models.LockedDishEntry
import javax.inject.Inject

class LockedDishMapper @Inject constructor() {

    fun map(dishId: Int, position: Int): LockedDishEntry {
        return LockedDishEntry(
            dishId = dishId,
            positionInDishList = position
        )
    }
}