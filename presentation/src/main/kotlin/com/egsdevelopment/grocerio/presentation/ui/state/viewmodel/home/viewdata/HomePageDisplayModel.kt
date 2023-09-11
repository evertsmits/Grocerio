package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.home.viewdata

import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishWithIngredientsDisplayModel

data class HomePageDisplayModel(
    val list: List<DishWithIngredientsDisplayModel>,
    val generateDishes: () -> Unit,
    val onIncreaseAmount: () -> Unit,
    val onDescreaseAmount: () -> Unit,
    val onLockDish: (DishWithIngredientsDisplayModel) -> Unit,
    val onUnlockDish: (DishWithIngredientsDisplayModel) -> Unit,
    val amountOfDishes: Int,
    val copyDishes: () -> Unit
)
