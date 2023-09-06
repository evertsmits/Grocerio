package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.dishes.viewdata

import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishDisplayModel

data class DishesDisplayModel(
    val list: List<DishDisplayModel>,
    val onSelectedDish: (DishDisplayModel) -> Unit
)
