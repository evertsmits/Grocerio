package com.egsdevelopment.grocerio.presentation.ui.composables.button

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.egsdevelopment.grocerio.presentation.ui.state.model.button.ButtonsDisplayModel

@Composable
fun SpreadButtonRow(
    modifier: Modifier = Modifier,
    buttonsDisplayModel: ButtonsDisplayModel,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        buttonsDisplayModel.buttonList.forEach { buttonDisplayModel ->
            GrocerioButton(
                model = buttonDisplayModel,
                enabled = true
            )
        }
    }
}