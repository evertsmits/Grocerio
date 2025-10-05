package com.egsdevelopment.grocerio.presentation.ui.state.composables.screens

import com.egsdevelopment.grocerio.presentation.ui.state.model.recipe.RecipeDisplayModel

sealed class RecipeScreenState {

    data class Model(
        val recipe: RecipeDisplayModel
    ) : RecipeScreenState()

    sealed class Event {

    }
}