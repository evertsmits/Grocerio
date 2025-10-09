package com.egsdevelopment.grocerio.presentation.ui.state.mapper.ingredient

import com.egsdevelopment.grocerio.ingredient.models.Ingredient
import com.egsdevelopment.grocerio.presentation.ui.state.display.ingredient.IngredientDisplayModel
import javax.inject.Inject

/**
 * @author e.smits
 * @version 1
 * @since 19-03-2023
 */
class IngredientDisplayModelMapper @Inject constructor() {

    fun mapDomainList(domain: List<Ingredient>): List<IngredientDisplayModel> {
        return domain.map { ingredient ->
            mapDomain(
                domain = ingredient
            )
        }
    }

    fun mapDomain(domain: Ingredient): IngredientDisplayModel {
        return IngredientDisplayModel(
            id = domain.id,
            name = domain.name
        )
    }
}