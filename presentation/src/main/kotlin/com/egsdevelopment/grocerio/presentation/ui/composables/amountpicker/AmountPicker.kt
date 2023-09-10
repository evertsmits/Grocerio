package com.egsdevelopment.grocerio.presentation.ui.composables.amountpicker

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.button.CircleIconButton
import com.egsdevelopment.grocerio.presentation.ui.composables.text.TextBig
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun AmountPicker(
    amount: String,
    onIncreaseAmount: () -> Unit,
    onDecreaseAmount: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        CircleIconButton(
            icon = R.drawable.ic_minus,
            iconHeight = GrocerioTheme.dimensions.size_4,
            iconWidth = GrocerioTheme.dimensions.size_14,
            backgroundColor = GrocerioTheme.colors.dishAmountButtonBackground,
            onClick = onDecreaseAmount
        )
        Spacer(modifier = Modifier.width(GrocerioTheme.dimensions.size_12))
        TextBig(
            text = amount
        )
        Spacer(modifier = Modifier.width(GrocerioTheme.dimensions.size_12))
        CircleIconButton(
            icon = R.drawable.ic_plus,
            iconHeight = GrocerioTheme.dimensions.size_14,
            iconWidth = GrocerioTheme.dimensions.size_14,
            backgroundColor = GrocerioTheme.colors.dishAmountButtonBackground,
            onClick = onIncreaseAmount
        )
    }
}

@Preview
@Composable
fun AmountPickerPreview() {
    AmountPicker(amount = "4", {}, {})
}