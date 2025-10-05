package com.egsdevelopment.grocerio.database.mapper.dishwithingredients

import com.egsdevelopment.grocerio.database.mapper.dish.DishDBMapper
import com.egsdevelopment.grocerio.database.mapper.ingredient.IngredientDBMapper
import com.egsdevelopment.grocerio.database.models.relations.DishWithIngredientsDBEntity
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import javax.inject.Inject

class DishWithIngredientsMapper @Inject constructor(
    private val dishDBMapper: DishDBMapper,
    private val ingredientDBMapper: IngredientDBMapper,
) {

    fun mapDBEntityList(list: List<DishWithIngredientsDBEntity>): Result<List<DishWithIngredients>> =
        runCatching {
            list.map { entity ->
                mapDBEntity(entity).getOrThrow()
            }
        }

    fun mapDBEntity(entity: DishWithIngredientsDBEntity): Result<DishWithIngredients> =
        runCatching {
            DishWithIngredients(
                dish = dishDBMapper.mapDBEntity(entity.dishDBEntity).getOrThrow(),
                ingredients = ingredientDBMapper.mapDBEntityList(entity.ingredients).getOrThrow()
            )
        }

    fun mapDomainList(list: List<DishWithIngredients>): Result<List<DishWithIngredientsDBEntity>> =
        runCatching {
            list.map { domain ->
                mapDomain(domain).getOrThrow()
            }
        }

    fun mapDomain(domain: DishWithIngredients): Result<DishWithIngredientsDBEntity> = runCatching {
        DishWithIngredientsDBEntity(
            dishDBEntity = dishDBMapper.mapDomain(domain.dish).getOrThrow(),
            ingredients = ingredientDBMapper.mapDomainList(domain.ingredients).getOrThrow()
        )
    }
}