package com.egsdevelopment.grocerio.presentation.ui.composables.dish

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.amountpicker.AmountPickerEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.amountpicker.AmountPickerModel
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.amountpicker.AmountPickerState
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.dish.amountselector.DishAmountSelectorEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.dish.amountselector.DishAmountSelectorModel
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.dish.amountselector.DishAmountSelectorState
import com.egsdevelopment.grocerio.presentation.ui.state.display.button.ButtonDisplayModel

@Composable
fun DishAmountSelector(
    model: DishAmountSelectorModel
) {
    val state = model.state
    val events = model.events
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
        Column(
            modifier = Modifier.width(GrocerioTheme.dimensions.size_200),
            verticalArrangement = Arrangement.Center
        ) {
            AmountPicker(
                modifier = Modifier.fillMaxWidth(),
                model = model.amountPickerModel
            )
            Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_16))
            GrocerioButton(
                modifier = Modifier.fillMaxWidth(),
                model = ButtonDisplayModel(
                    backgroundColor = if (state.isGenerateButtonLocked) GrocerioTheme.colors.generateButtonDisabledBackground else GrocerioTheme.colors.generateButtonBackground,
                    horizontalPadding = GrocerioTheme.dimensions.size_48,
                    textRes = R.string.dish_amount_segment_generate,
                    textStyle = GrocerioTheme.typography.button,
                    onClick = events.onGenerateClick,
                    isEnabled = !state.isGenerateButtonLocked
                )
            )
        }
    }
}

@Preview
@Composable
fun PreviewDishAmountSelector() {
    var amount by remember { mutableStateOf(4) }
    DishAmountSelector(
        model = DishAmountSelectorModel(
            amountPickerModel = AmountPickerModel(
                state = AmountPickerState(
                isIncreaseButtonLocked = false,
                amount = amount
            ),
            events = AmountPickerEvents(
                onIncreaseAmount = {
                    amount += 1
                },
                onDecreaseAmount = {
                    amount -= 1
                }
            )
        ),
        state = DishAmountSelectorState(
            isGenerateButtonLocked = false
        ),
        events = DishAmountSelectorEvents(
            onGenerateClick = {}
        )
    )
    )
}