package com.egsdevelopment.grocerio.presentation.ui.state.composablestate.screens

import com.egsdevelopment.grocerio.presentation.ui.state.display.recipe.RecipeDisplayModel

sealed class RecipeScreenState {

    data class Model(
        val recipe: RecipeDisplayModel
    ) : RecipeScreenState()

    sealed class Event {

    }
}