package com.egsdevelopment.grocerio.presentation.ui.state.composables.screens

import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishesDisplayModel

data class ManageScreenModel(
    val dishes: DishesDisplayModel,
    val query: String
)
