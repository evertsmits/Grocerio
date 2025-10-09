package com.egsdevelopment.grocerio.presentation.ui.state.composablestate.dish.overlay

import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.button.CopyButtonModel
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.dish.amountselector.DishAmountSelectorModel

data class DishListOverlayModel(
    val copyButtonModel: CopyButtonModel,
    val dishAmountSelectorModel: DishAmountSelectorModel,
    val events: DishListOverlayEvents
)
