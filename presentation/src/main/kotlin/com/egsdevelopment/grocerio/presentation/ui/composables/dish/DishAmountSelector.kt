package com.egsdevelopment.grocerio.presentation.ui.composables.dish

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.amountpicker.AmountPicker
import com.egsdevelopment.grocerio.presentation.ui.composables.button.GrocerioButton
import com.egsdevelopment.grocerio.presentation.ui.composables.text.TextRegular
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.model.button.ButtonDisplayModel

@Composable
fun DishAmountSelector(
    amount: String,
    onDecreaseAmount: () -> Unit,
    onIncreaseAmount: () -> Unit,
    onGenerateClick: () -> Unit,
    isGenerateButtonLocked: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(GrocerioTheme.dimensions.size_24))
            .background(GrocerioTheme.colors.dishAmountSelectorBackground)
            .padding(vertical = GrocerioTheme.dimensions.size_16),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextRegular(
            textStyle = GrocerioTheme.typography.montserratRegular,
            textId = R.string.dish_amount_segment_title,
            align = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_16))
        Column (
            modifier = Modifier.width(GrocerioTheme.dimensions.size_200),
            verticalArrangement = Arrangement.Center
        ) {
            AmountPicker(
                modifier = Modifier.fillMaxWidth(),
                amount = amount,
                onIncreaseAmount = onIncreaseAmount,
                onDecreaseAmount = onDecreaseAmount
            )
            Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_16))
            GrocerioButton(
                modifier = Modifier.fillMaxWidth(),
                enabled = !isGenerateButtonLocked,
                model = ButtonDisplayModel(
                    backgroundColor = if (isGenerateButtonLocked) GrocerioTheme.colors.generateButtonDisabledBackground else GrocerioTheme.colors.generateButtonBackground,
                    horizontalPadding = GrocerioTheme.dimensions.size_48,
                    textRes = R.string.dish_amount_segment_generate,
                    textStyle = GrocerioTheme.typography.button,
                    onClick = onGenerateClick
                )
            )
        }
    }
}

@Preview
@Composable
fun PreviewDishAmountSelector() {
    DishAmountSelector(amount = "4", {}, {}, {}, false)
}