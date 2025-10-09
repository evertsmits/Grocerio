package com.egsdevelopment.grocerio.presentation.ui.state.composablestate.screens

import com.egsdevelopment.grocerio.presentation.ui.state.display.dish.DishesDisplayModel

data class ManageScreenModel(
    val dishes: DishesDisplayModel,
    val query: String
)
