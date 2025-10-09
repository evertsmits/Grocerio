package com.egsdevelopment.grocerio.presentation.ui.state.composablestate.dish.amountselector

import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.amountpicker.AmountPickerModel

data class DishAmountSelectorModel(
    val amountPickerModel: AmountPickerModel,
    val state: DishAmountSelectorState,
    val events: DishAmountSelectorEvents
)
