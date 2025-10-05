package com.egsdevelopment.grocerio.presentation.ui.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.egsdevelopment.grocerio.presentation.ui.screens.recipe.screen.RecipeScreen

private const val ROUTE_RECIPE_PAGE = "recipe_page"

fun NavGraphBuilder.recipeGraph(
    route: String
) {
    navigation(
        route = route,
        startDestination = ROUTE_RECIPE_PAGE
    ) {
        composable(
            route = ROUTE_RECIPE_PAGE
        ) {
            RecipeScreen()
        }
    }
}
