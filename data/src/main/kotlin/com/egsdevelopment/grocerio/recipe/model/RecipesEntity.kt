package com.egsdevelopment.grocerio.recipe.model

import android.annotation.SuppressLint
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class RecipesEntity(
    @SerialName("meals")
    val recipes: List<RecipeEntity?>?
)
