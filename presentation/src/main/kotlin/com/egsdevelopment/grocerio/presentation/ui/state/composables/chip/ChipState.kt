package com.egsdevelopment.grocerio.presentation.ui.state.composables.chip

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp

data class ChipState(
    val text: String,
    val textStyle: TextStyle,
    val backgroundColor: Color,
    val horizontalPadding: Dp,
    val verticalPadding: Dp
)
