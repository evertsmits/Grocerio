package com.egsdevelopment.grocerio.presentation.ui.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.egsdevelopment.grocerio.presentation.ui.screens.home.screen.HomeScreen

private const val ROUTE_HOME_PAGE = "home_page"

fun NavGraphBuilder.homeGraph(
    route: String,
    onNavToManageDishes: () -> Unit,
    onNavToRandomRecipe: () -> Unit
) {
    navigation(
        route = route,
        startDestination = ROUTE_HOME_PAGE
    ) {
        composable(
            route = ROUTE_HOME_PAGE
        ) {
            HomeScreen(
                onNavToRandomRecipe = onNavToRandomRecipe,
                onNavToManageDishes = onNavToManageDishes
            )
        }
    }
}