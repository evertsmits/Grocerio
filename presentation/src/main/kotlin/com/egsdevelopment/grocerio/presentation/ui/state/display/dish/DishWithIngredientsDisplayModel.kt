package com.egsdevelopment.grocerio.presentation.ui.state.display.dish

import com.egsdevelopment.grocerio.presentation.ui.state.display.ingredient.IngredientDisplayModel

/**
 * @author e.smits
 * @version 1
 * @since 19-03-2023
 */
data class DishWithIngredientsDisplayModel(
    val dishId: Int,
    val dishName: String,
    val ingredients: List<IngredientDisplayModel>,
    val isLocked: Boolean
)