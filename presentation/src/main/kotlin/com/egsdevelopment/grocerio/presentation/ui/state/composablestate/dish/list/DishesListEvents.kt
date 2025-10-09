package com.egsdevelopment.grocerio.presentation.ui.state.composablestate.dish.list

import com.egsdevelopment.grocerio.presentation.ui.state.display.dish.DishWithIngredientsDisplayModel

data class DishesListEvents(
    val onLockDish: (DishWithIngredientsDisplayModel) -> Unit,
    val onUnlockDish: (Int) -> Unit,
)
