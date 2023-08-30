package com.egsdevelopment.grocerio.presentation.ui.screens.home.formatter

import com.egsdevelopment.grocerio.presentation.ui.screens.home.model.IngredientDisplayModel
import javax.inject.Inject

/**
 * @author e.smits
 * @version 1
 * @since 19-03-2023
 */
class IngredientsClipboardFormatter @Inject constructor() {

    fun formatListOfIngredients(list: List<IngredientDisplayModel>): String {
        val distinctIngredients = list.distinctBy { it.id }
        val groupedBy = list.groupingBy { it.id }.eachCount()
        return distinctIngredients.joinToString(",\n") { ingredient ->
            val count = groupedBy[ingredient.id] ?: 1
            val amount = if (count > 1) "${count}x" else ""
            "${ingredient.name} $amount"
        }
    }
}