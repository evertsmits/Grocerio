package com.egsdevelopment.grocerio.dishwithingredients.models

import com.egsdevelopment.grocerio.dish.models.Dish
import com.egsdevelopment.grocerio.ingredient.models.Ingredient

data class DishWithIngredients(
    val dish: Dish,
    val ingredients: List<Ingredient>,
)
