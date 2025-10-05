package com.egsdevelopment.grocerio.recipe.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipesEntity(
    @SerialName("meals")
    val recipes: List<RecipeEntity?>?
)
