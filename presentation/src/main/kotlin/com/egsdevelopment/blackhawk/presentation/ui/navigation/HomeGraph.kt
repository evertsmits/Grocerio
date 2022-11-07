package com.egsdevelopment.blackhawk.presentation.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.egsdevelopment.blackhawk.presentation.ui.home.screen.HomePage

private const val ROUTE_HOME_PAGE = "home_page"

fun NavGraphBuilder.homeGraph(
    navController: NavController,
    route: String
) {
    navigation(
        route = route,
        startDestination = ROUTE_HOME_PAGE
    ) {
        composable(route = ROUTE_HOME_PAGE) {
            HomePage()
        }
    }
}