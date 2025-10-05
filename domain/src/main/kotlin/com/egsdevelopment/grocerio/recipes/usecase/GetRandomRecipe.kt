package com.egsdevelopment.grocerio.recipes.usecase

import com.egsdevelopment.grocerio.recipes.models.Recipes
import com.egsdevelopment.grocerio.recipes.respository.RecipesRepository
import javax.inject.Inject

class GetRandomRecipe @Inject constructor(
    private val recipesRepository: RecipesRepository
) {

    suspend operator fun invoke(): Result<Recipes> {
        return recipesRepository.getRandomRecipe()
    }
}