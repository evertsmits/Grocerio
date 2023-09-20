package com.egsdevelopment.grocerio.presentation.ui.composables.amountpicker

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.button.CircleIconButton
import com.egsdevelopment.grocerio.presentation.ui.composables.text.TextBig
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun AmountPicker(
    modifier: Modifier = Modifier,
    amount: String,
    onIncreaseAmount: () -> Unit,
    onDecreaseAmount: () -> Unit
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        CircleIconButton(
            icon = R.drawable.ic_minus,
            iconHeight = GrocerioTheme.dimensions.size_8,
            iconWidth = GrocerioTheme.dimensions.size_20,
            backgroundColor = GrocerioTheme.colors.dishAmountButtonBackground,
            onClick = onDecreaseAmount
        )
        Spacer(modifier = Modifier.weight(1f))
        Box(
            modifier = Modifier
                .widthIn(min = GrocerioTheme.dimensions.size_32),
            contentAlignment = Alignment.Center
        ) {
            TextBig(
                text = amount
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        CircleIconButton(
            icon = R.drawable.ic_plus,
            iconHeight = GrocerioTheme.dimensions.size_18,
            iconWidth = GrocerioTheme.dimensions.size_18,
            backgroundColor = GrocerioTheme.colors.dishAmountButtonBackground,
            onClick = onIncreaseAmount
        )
    }
}

@Preview
@Composable
fun AmountPickerPreview() {
    var amount by remember { mutableStateOf(4) }
    AmountPicker(modifier = Modifier, amount = amount.toString(), {
         amount = amount + 1
    }, {})
}