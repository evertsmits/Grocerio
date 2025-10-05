package com.egsdevelopment.grocerio.presentation.ui.screens.home.screen

import androidx.compose.runtime.Composable
import com.egsdevelopment.grocerio.presentation.ui.composables.screens.HomeScreenContent

@Composable
fun HomeScreen(
    onNavToManageDishes: () -> Unit,
    onNavToRandomRecipe: () -> Unit
) {
    HomeScreenContent(
        onNavToRandomRecipe = onNavToRandomRecipe,
        onNavToManageDishes = onNavToManageDishes
    )
}