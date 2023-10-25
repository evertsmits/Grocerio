package com.egsdevelopment.grocerio.dish.fetcher

import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import com.egsdevelopment.grocerio.dishwithingredients.usecases.FetchAllDishesWithIngredients
import javax.inject.Inject

class DishesFetcher @Inject constructor(
    private val fetchAllDishesWithIngredients: FetchAllDishesWithIngredients,
) {

    suspend fun fetchDBData() : Result<List<DishWithIngredients>> {
        return fetchAllDishesWithIngredients()
    }
}