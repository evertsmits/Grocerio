package com.egsdevelopment.grocerio.presentation.ui.state.mapper.recipe

import com.egsdevelopment.grocerio.presentation.ui.state.display.recipe.RecipeDisplayModel
import com.egsdevelopment.grocerio.recipes.models.Recipe
import com.egsdevelopment.grocerio.recipes.models.Recipes
import javax.inject.Inject

class RecipeDisplayModelMapper @Inject constructor() {

    fun mapDomain(domain: Recipes): RecipeDisplayModel {
        return domain.recipes.map(::mapDomainItem).first()
    }

    private fun mapDomainItem(recipe: Recipe): RecipeDisplayModel {
        with(recipe) {
            return RecipeDisplayModel(
                name = name,
                alternateName = alternateName,
                category = category,
                country = country,
                instructions = instructions,
                thumbUrl = thumbUrl,
                tags = tags,
                youtubeUrl = youtubeUrl
            )
        }
    }
}