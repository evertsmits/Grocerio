package com.egsdevelopment.template.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.egsdevelopment.template.presentation.features.example.ui.ExampleScreen

private const val ROUTE_EXAMPLE_PAGE = "home_page"

fun NavGraphBuilder.exampleGraph(
    route: String,
) {
    navigation(
        route = route,
        startDestination = ROUTE_EXAMPLE_PAGE
    ) {
        composable(
            route = ROUTE_EXAMPLE_PAGE
        ) {
            ExampleScreen()
        }
    }
}