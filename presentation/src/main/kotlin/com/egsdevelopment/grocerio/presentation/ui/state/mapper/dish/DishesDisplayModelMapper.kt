package com.egsdevelopment.grocerio.presentation.ui.state.mapper.dish

import com.egsdevelopment.grocerio.dish.models.Dish
import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.dishes.viewdata.DishesDisplayModel
import javax.inject.Inject

class DishesDisplayModelMapper @Inject constructor(
    private val dishDisplayModelMapper: DishDisplayModelMapper
) {

    fun mapDomainList(list: List<Dish>, onSelectedDish: (DishDisplayModel) -> Unit): DishesDisplayModel {
        return DishesDisplayModel(
            list = dishDisplayModelMapper.mapDomainList(list),
            onSelectedDish = onSelectedDish
        )
    }
}