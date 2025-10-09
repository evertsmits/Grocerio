package com.egsdevelopment.grocerio.presentation.ui.composables.dish

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.button.SpreadButtonRow
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.dish.overlay.DishListOverlayModel
import com.egsdevelopment.grocerio.presentation.ui.state.display.button.ButtonDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.display.button.ButtonsDisplayModel

@Composable
fun DishListOverlay(
    modifier: Modifier = Modifier,
    model: DishListOverlayModel,
    onNavToManageDishes: () -> Unit,
    onNavToRandomRecipe: () -> Unit
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_12))
        SpreadButtonRow(buttonsDisplayModel = ButtonsDisplayModel(
            listOf(
                ButtonDisplayModel(
                    backgroundColor = if (model.copyButtonModel.isEnabled) GrocerioTheme.colors.copyIngredientsButton else GrocerioTheme.colors.buttonDisabledColor,
                    textRes = R.string.home_screen_button_row_copy,
                    textStyle = GrocerioTheme.typography.buttonSmall,
                    horizontalPadding = GrocerioTheme.dimensions.size_12,
                    onClick = {
                        model.events.copyDishes()
                    },
                    isEnabled = model.copyButtonModel.isEnabled
                ),
                ButtonDisplayModel(
                    backgroundColor = GrocerioTheme.colors.manageDishesButton,
                    textRes = R.string.home_screen_button_row_random_recipe,
                    textStyle = GrocerioTheme.typography.buttonSmall,
                    horizontalPadding = GrocerioTheme.dimensions.size_12,
                    onClick = {
                        onNavToRandomRecipe()
                    },
                    isEnabled = true
                ),
                ButtonDisplayModel(
                    backgroundColor = GrocerioTheme.colors.manageDishesButton,
                    textRes = R.string.home_screen_button_row_manage,
                    textStyle = GrocerioTheme.typography.buttonSmall,
                    horizontalPadding = GrocerioTheme.dimensions.size_12,
                    onClick = {
                        onNavToManageDishes()
                    },
                    isEnabled = true
                )
            )
        ))
        Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_12))
        DishAmountSelector(
            model = model.dishAmountSelectorModel
        )
    }
}