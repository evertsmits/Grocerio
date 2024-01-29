package com.egsdevelopment.grocerio.presentation.ui.screens.home.screen

import androidx.compose.runtime.Composable
import com.egsdevelopment.grocerio.presentation.ui.composables.screens.HomeScreenContent

@Composable
fun HomeScreen(
    onNavToManageDishes: () -> Unit
) {
    HomeScreenContent(
        onNavToManageDishes = onNavToManageDishes
    )
}