package com.egsdevelopment.grocerio.recipes.models

data class Recipe(
    val id: String,
    val name: String,
    val alternateName: String?,
    val category: RecipeCategory,
    val country: String?,
    val instructions: String,
    val thumbUrl: String?,
    val tags: String?,
    val youtubeUrl: String?
)
