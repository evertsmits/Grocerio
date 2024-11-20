package com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.overlay

import com.egsdevelopment.grocerio.presentation.ui.state.composables.button.CopyButtonModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.amountselector.DishAmountSelectorModel

data class DishListOverlayModel(
    val copyButtonModel: CopyButtonModel,
    val dishAmountSelectorModel: DishAmountSelectorModel,
    val events: DishListOverlayEvents
)
