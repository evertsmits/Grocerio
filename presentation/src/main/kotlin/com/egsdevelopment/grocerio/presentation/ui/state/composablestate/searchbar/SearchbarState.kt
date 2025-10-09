package com.egsdevelopment.grocerio.presentation.ui.state.composablestate.searchbar

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

data class SearchbarState(
    val query: String,
    val backgroundColor: Color,
    val textColor: Color,
    val textStyle: TextStyle
)
