package com.egsdevelopment.grocerio.presentation.ui.composables.recipe

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.model.recipe.RecipeDisplayModel
import com.egsdevelopment.grocerio.recipes.models.RecipeCategory

@Composable
fun Recipe(
    display: RecipeDisplayModel
) {
    Column(
        modifier = Modifier
            .background(GrocerioTheme.colors.dishBackground)
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            color = GrocerioTheme.colors.textRegular,
            text = display.name
        )
        Spacer(modifier = Modifier.size(12.dp))
        Text(
            color = GrocerioTheme.colors.textRegular,
            text = display.category.key
        )
        Spacer(modifier = Modifier.size(12.dp))
        Text(
            color = GrocerioTheme.colors.textRegular,
            text = display.instructions
        )
    }
}

@Preview
@Composable
private fun Preview() {
    Recipe(
        display = RecipeDisplayModel(
            name = "Pasta carbonara",
            alternateName = null,
            category = RecipeCategory.Pasta,
            country = "Italy",
            instructions = "Cook the pasta, Cook the bacon, Grate the cheese, Crack the eggs. Mix cheese and eggs, Put pasta in pan with bacon. Let it cool a littlebit. Mix egg/cheese in pan. Put some pepper on it. Voila!",
            thumbUrl = "url",
            tags = "nice pasta",
            youtubeUrl = "ytb_url"
        )
    )
}