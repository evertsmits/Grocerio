package com.egsdevelopment.grocerio.presentation.ui.composables.dish

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishWithIngredientsDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.model.ingredient.IngredientDisplayModel

/**
 * @author e.smits
 * @version 1
 * @since 19-03-2023
 */
@Composable
fun DishListItem(
    model: DishWithIngredientsDisplayModel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(GrocerioTheme.dimensions.size_16))
            .background(GrocerioTheme.colors.dishBackground)
            .padding(16.dp)
    ) {
        Text(
            text = model.dishName,
            style = GrocerioTheme.typography.dosisBold,
            color = GrocerioTheme.colors.textRegular
        )
        val ingredientsText = StringBuilder()
        model.ingredients.forEachIndexed { index, ingredientDisplayModel ->
            ingredientsText.append(ingredientDisplayModel.name + if (index != model.ingredients.lastIndex) ", " else "")
        }
        Text(
            text = ingredientsText.toString(),
            style = GrocerioTheme.typography.dosisRegular,
            color = GrocerioTheme.colors.textRegular,
            softWrap = true
        )
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Preview(
    showBackground = true
)
@Composable
fun preview() {
    DishListItem(
        model = DishWithIngredientsDisplayModel(
            0, "Kip bulgur", listOf(
                IngredientDisplayModel(0, "kip"),
                IngredientDisplayModel(0, "bulgur"),
                IngredientDisplayModel(0, "ui"),
                IngredientDisplayModel(0, "uitestest"),
                IngredientDisplayModel(0, "uitestest"),
                IngredientDisplayModel(0, "uitestest"),
                IngredientDisplayModel(0, "uitestest"),
                IngredientDisplayModel(0, "uitestest"),

                )
        )
    )
}