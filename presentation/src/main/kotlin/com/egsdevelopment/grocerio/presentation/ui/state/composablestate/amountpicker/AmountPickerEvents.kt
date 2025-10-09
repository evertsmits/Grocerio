package com.egsdevelopment.grocerio.presentation.ui.state.composablestate.amountpicker

data class AmountPickerEvents(
    val onIncreaseAmount: () -> Unit,
    val onDecreaseAmount: () -> Unit
)
