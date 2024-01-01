package com.egsdevelopment.grocerio.presentation.ui.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.egsdevelopment.grocerio.presentation.ui.screens.onboarding.screen.OnboardingContainerScreen

private const val ROUTE_ONBOARDING_CONTAINER_SCREEN = "onboarding_container_screen"

fun NavGraphBuilder.onboardingGraph(
    onNavToNext: () -> Unit,
    onNavToManage: () -> Unit,
    route: String
) {
    navigation(
        route = route,
        startDestination = ROUTE_ONBOARDING_CONTAINER_SCREEN
    ) {
        composable(
            route = ROUTE_ONBOARDING_CONTAINER_SCREEN
        ) {
            OnboardingContainerScreen(
                onNavToNext = onNavToNext,
                onNavToManage = onNavToManage,
            )
        }
    }
}