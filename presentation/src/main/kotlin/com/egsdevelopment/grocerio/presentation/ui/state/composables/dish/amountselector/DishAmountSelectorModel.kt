package com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.amountselector

import com.egsdevelopment.grocerio.presentation.ui.state.composables.amountpicker.AmountPickerModel

data class DishAmountSelectorModel(
    val amountPickerModel: AmountPickerModel,
    val state: DishAmountSelectorState,
    val events: DishAmountSelectorEvents
)
