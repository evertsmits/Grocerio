package com.egsdevelopment.grocerio.presentation.ui.state.composables.amountpicker

data class AmountPickerEvents(
    val onIncreaseAmount: () -> Unit,
    val onDecreaseAmount: () -> Unit
)
