package com.egsdevelopment.grocerio.presentation.ui.state.display.recipe

import com.egsdevelopment.grocerio.recipes.models.RecipeCategory

data class RecipeDisplayModel(
    val name: String,
    val alternateName: String?,
    val category: RecipeCategory,
    val country: String?,
    val instructions: String,
    val thumbUrl: String?,
    val tags: String?,
    val youtubeUrl: String?
)
