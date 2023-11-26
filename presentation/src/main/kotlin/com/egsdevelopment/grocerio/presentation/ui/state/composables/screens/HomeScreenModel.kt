package com.egsdevelopment.grocerio.presentation.ui.state.composables.screens

import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.list.DishesListModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.overlay.DishListOverlayModel

data class HomeScreenModel(
    val dishesListModel: DishesListModel,
    val dishListOverlayModel: DishListOverlayModel,
)
