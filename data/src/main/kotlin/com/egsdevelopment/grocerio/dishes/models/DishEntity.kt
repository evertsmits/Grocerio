package com.egsdevelopment.grocerio.dishes.models

import com.egsdevelopment.grocerio.ingredients.models.IngredientEntity

/**
 * @author e.smits
 * @version 1
 * @since 01-03-2023
 */
data class DishEntity(
    val name: String,
    val ingredients: List<IngredientEntity>
)