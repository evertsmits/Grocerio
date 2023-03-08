package com.egsdevelopment.grocerio.database.mapper.ingredient

import com.egsdevelopment.grocerio.database.models.ingredient.IngredientDBEntity
import com.egsdevelopment.grocerio.ingredient.models.Ingredient
import javax.inject.Inject

class IngredientDBMapper @Inject constructor() {

    fun mapDBEntityList(list: List<IngredientDBEntity>): Result<List<Ingredient>> = runCatching {
        list.map { entity ->
            mapDBEntity(entity).getOrThrow()
        }
    }

    fun mapDBEntity(entity: IngredientDBEntity): Result<Ingredient> = runCatching {
        Ingredient(
            id = entity.ingredientId,
            name = entity.name
        )
    }

    fun mapDomainList(list: List<Ingredient>): Result<List<IngredientDBEntity>> = runCatching {
        list.map { domain ->
            mapDomain(domain).getOrThrow()
        }
    }

    private fun mapDomain(domain: Ingredient): Result<IngredientDBEntity> = runCatching {
        IngredientDBEntity(
            ingredientId = domain.id,
            name = domain.name
        )
    }
}