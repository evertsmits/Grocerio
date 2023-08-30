package com.egsdevelopment.grocerio.presentation.ui.screens.home.mapper

import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import com.egsdevelopment.grocerio.presentation.ui.screens.home.model.DishWithIngredientsDisplayModel
import javax.inject.Inject

class DishWithIngredientsDisplayModelMapper @Inject constructor(
    private val ingredientDisplayModelMapper: IngredientDisplayModelMapper
) {

    fun map(domain: List<DishWithIngredients>): List<DishWithIngredientsDisplayModel> {
        return domain.map { dishWithIngredients ->
            DishWithIngredientsDisplayModel(
                dishId = dishWithIngredients.dish.id,
                dishName = dishWithIngredients.dish.name,
                ingredients = ingredientDisplayModelMapper.mapDomainList(
                    domain = dishWithIngredients.ingredients
                )
            )
        }
    }
}