package com.egsdevelopment.grocerio.presentation.ui.state.mapper.dish

import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import com.egsdevelopment.grocerio.presentation.ui.state.mapper.ingredient.IngredientDisplayModelMapper
import com.egsdevelopment.grocerio.presentation.ui.state.display.dish.DishWithIngredientsDisplayModel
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
                ),
                isLocked = dishWithIngredients.dish.isLocked
            )
        }
    }
}