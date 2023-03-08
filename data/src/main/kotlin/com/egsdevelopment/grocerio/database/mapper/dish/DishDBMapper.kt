package com.egsdevelopment.grocerio.database.mapper.dish

import com.egsdevelopment.grocerio.database.models.dish.DishDBEntity
import com.egsdevelopment.grocerio.dish.models.Dish
import javax.inject.Inject

class DishDBMapper @Inject constructor() {

    fun mapDBEntityList(list: List<DishDBEntity>): Result<List<Dish>> = runCatching {
        list.map { entity ->
            mapDBEntity(entity).getOrThrow()
        }
    }

    fun mapDBEntity(entity: DishDBEntity): Result<Dish> = runCatching {
        Dish(
            id = entity.dishId,
            name = entity.name,
            description = entity.description,
            url = entity.url
        )
    }

    fun mapDomainList(list: List<Dish>): Result<List<DishDBEntity>> = runCatching {
        list.map { domain ->
            mapDomain(domain).getOrThrow()
        }
    }

    fun mapDomain(domain: Dish): Result<DishDBEntity> = runCatching {
        DishDBEntity(
            name = domain.name,
            description = domain.description,
            url = domain.url
        )
    }
}