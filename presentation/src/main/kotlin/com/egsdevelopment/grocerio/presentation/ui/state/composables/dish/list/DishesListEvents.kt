package com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.list

import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishWithIngredientsDisplayModel

data class DishesListEvents(
    val onLockDish: (DishWithIngredientsDisplayModel) -> Unit,
    val onUnlockDish: (Int) -> Unit,
)
