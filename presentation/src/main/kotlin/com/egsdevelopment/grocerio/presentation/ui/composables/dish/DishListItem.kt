package com.egsdevelopment.grocerio.presentation.ui.composables.dish

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.text.TextRegular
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
    onLockDish: (DishWithIngredientsDisplayModel) -> Unit,
    onUnlockDish: (DishWithIngredientsDisplayModel) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(GrocerioTheme.dimensions.size_16))
                .background(if (model.isLocked) GrocerioTheme.colors.dishLockedBackground else GrocerioTheme.colors.dishUnlockedBackground)
                .padding(GrocerioTheme.dimensions.size_16)
        ) {
            TextRegular(
                text = model.dishName,
                textStyle = GrocerioTheme.typography.dosisBold,
                align = TextAlign.Start
            )
            val ingredientsText = StringBuilder()
            model.ingredients.forEachIndexed { index, ingredientDisplayModel ->
                ingredientsText.append(ingredientDisplayModel.name + if (index != model.ingredients.lastIndex) ", " else "")
            }
            TextRegular(
                text = ingredientsText.toString(),
                textStyle = GrocerioTheme.typography.dosisRegular,
                align = TextAlign.Start
            )
        }
        Spacer(modifier = Modifier.width(GrocerioTheme.dimensions.size_24))
        Box(
            modifier = Modifier
                .size(GrocerioTheme.dimensions.size_48)
                .background(
                    color = if (model.isLocked) GrocerioTheme.colors.dishLockedBackground else GrocerioTheme.colors.dishUnlockedBackground,
                    shape = CircleShape
                )
                .clip(CircleShape)
                .clickable {
                   if (model.isLocked) {
                       onUnlockDish(model)
                   } else {
                       onLockDish(model)
                   }
                },
            contentAlignment = Alignment.Center
        ) {
            val icon = if (model.isLocked) R.drawable.ic_lock_dishes else R.drawable.ic_unlocked_dishes
            Icon(
                modifier = Modifier.size(GrocerioTheme.dimensions.size_24),
                painter = painterResource(id = icon),
                contentDescription = "",
                tint = Color.Unspecified
            )
        }
    }

}

@Preview
@Composable
fun DishListItemPreview() {
    DishListItem(
        onUnlockDish = {},
        onLockDish = {},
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

                ),
            isLocked = false
        )
    )
}