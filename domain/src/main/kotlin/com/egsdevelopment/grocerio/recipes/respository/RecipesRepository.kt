package com.egsdevelopment.grocerio.recipes.respository

import com.egsdevelopment.grocerio.recipes.models.Recipes

interface RecipesRepository {

    suspend fun getRandomRecipe(): Result<Recipes>
}