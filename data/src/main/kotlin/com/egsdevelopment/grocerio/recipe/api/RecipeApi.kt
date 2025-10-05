package com.egsdevelopment.grocerio.recipe.api

import com.egsdevelopment.grocerio.recipe.model.RecipesEntity
import retrofit2.Response
import retrofit2.http.GET

interface RecipeApi {

    @GET("random.php")
    suspend fun getRandomRecipe(): Response<RecipesEntity?>
}