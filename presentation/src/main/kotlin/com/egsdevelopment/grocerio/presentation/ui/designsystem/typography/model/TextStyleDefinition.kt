package com.egsdevelopment.grocerio.presentation.ui.designsystem.typography.model

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit

data class TextStyleDefinition(
    val fontFamily: FontFamily,
    val fontWeight: FontWeight,
    val fontSize: TextUnit
)

internal fun TextStyleDefinition.toTextStyle(): TextStyle {
    return TextStyle(
        fontFamily = this.fontFamily,
        fontWeight = this.fontWeight,
        fontSize = this.fontSize
    )
}