package com.egsdevelopment.grocerio.recipe.repository

import com.egsdevelopment.grocerio.net.response.ResponseMapper
import com.egsdevelopment.grocerio.recipe.api.RecipeApi
import com.egsdevelopment.grocerio.recipe.mapper.RecipesMapper
import com.egsdevelopment.grocerio.recipes.models.Recipes
import com.egsdevelopment.grocerio.recipes.respository.RecipesRepository
import javax.inject.Inject

class RecipesDataRepository @Inject constructor(
    private val api: RecipeApi,
    private val responseMapper: ResponseMapper,
    private val recipesMapper: RecipesMapper
) : RecipesRepository {

    companion object {
        private const val TAG = "RecipesDataRepository"
    }

    override suspend fun getRandomRecipe(): Result<Recipes> {
        return try {
            val response = api.getRandomRecipe()
            val entity = responseMapper.map(response).getOrElse {
                return Result.failure(it)
            }
            entity ?: return Result.failure(IllegalStateException("$TAG data was null"))
            val mapped = recipesMapper.mapEntity(entity) ?: return Result.failure(
                IllegalStateException("$TAG recipe could not be mapped")
            )
            Result.success(mapped)
        } catch (exc: Exception) {
            Result.failure(exc)
        }
    }
}