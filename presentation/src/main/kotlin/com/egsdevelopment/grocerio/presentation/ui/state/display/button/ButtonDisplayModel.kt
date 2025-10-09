package com.egsdevelopment.grocerio.presentation.ui.state.display.button

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp

data class ButtonDisplayModel(
    val backgroundColor: Color,
    @StringRes val textRes: Int,
    val horizontalPadding: Dp,
    val textStyle: TextStyle,
    val onClick: () -> Unit,
    val isEnabled: Boolean
)
