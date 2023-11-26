package com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.overlay

import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.amountselector.DishAmountSelectorModel

data class DishListOverlayModel(
    val dishAmountSelectorModel: DishAmountSelectorModel,
    val events: DishListOverlayEvents
)
