package com.egsdevelopment.grocerio.presentation.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.egsdevelopment.grocerio.presentation.ui.screens.manage.screen.ManageScreen

private const val ROUTE_MANAGE_PAGE = "manage_page"

fun NavGraphBuilder.manageGraph(
    route: String
) {
    navigation(
        route = route,
        startDestination = ROUTE_MANAGE_PAGE,
    ) {
        composable(
            route = ROUTE_MANAGE_PAGE
        ) {
            ManageScreen()
        }
    }
}