package com.egsdevelopment.grocerio.recipe.mapper

import com.egsdevelopment.grocerio.recipe.model.RecipeEntity
import com.egsdevelopment.grocerio.recipe.model.RecipesEntity
import com.egsdevelopment.grocerio.recipes.models.Recipe
import com.egsdevelopment.grocerio.recipes.models.RecipeCategory
import com.egsdevelopment.grocerio.recipes.models.Recipes
import javax.inject.Inject

class RecipesMapper @Inject constructor() {

    fun mapEntity(entity: RecipesEntity): Recipes? {
        return Recipes(
            recipes = entity.recipes?.filterNotNull()?.mapNotNull(::mapEntityItem) ?: return null
        )
    }

    private fun mapEntityItem(recipe: RecipeEntity): Recipe? {
        with (recipe) {
            return Recipe(
                id = id ?: return null,
                name = name ?: return null,
                alternateName = alternateName,
                category = mapCategory(category) ?: return null,
                country = country,
                instructions = instructions ?: return null,
                thumbUrl = thumbUrl,
                tags = tags,
                youtubeUrl = youtubeUrl
            )
        }
    }

    private fun mapCategory(category: String?): RecipeCategory? {
        return RecipeCategory.entries.firstOrNull {
            it.key.lowercase() == category?.lowercase()
        }
    }
}