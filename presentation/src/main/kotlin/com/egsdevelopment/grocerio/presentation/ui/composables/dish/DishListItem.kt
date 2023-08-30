package com.egsdevelopment.grocerio.presentation.ui.composables.dish

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.egsdevelopment.grocerio.presentation.ui.screens.home.model.DishWithIngredientsDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.screens.home.model.IngredientDisplayModel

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
            .background(Color(0x441144dd))
            .padding(16.dp)
    ) {
        Text(
            text = model.dishName,
            color = Color(0xff1144dd)
        )
        model.ingredients.forEach { ingredientDisplayModel ->
            Text(
                text = ingredientDisplayModel.name,
                color = Color(0xff3f3f3f)
            )
        }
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
            )
        )
    )
}