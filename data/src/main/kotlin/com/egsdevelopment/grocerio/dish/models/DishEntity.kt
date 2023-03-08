package com.egsdevelopment.grocerio.dish.models

import androidx.room.Entity
import com.egsdevelopment.grocerio.ingredient.models.IngredientEntity

/**
 * @author e.smits
 * @version 1
 * @since 01-03-2023
 */
@Entity
data class DishEntity(
    val name: String,
    val ingredients: List<IngredientEntity>
)