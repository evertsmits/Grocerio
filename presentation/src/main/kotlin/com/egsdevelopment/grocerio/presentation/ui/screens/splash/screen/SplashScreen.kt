package com.egsdevelopment.grocerio.presentation.ui.screens.splash.screen

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.grocerio.presentation.ui.composables.screens.SplashScreenContent
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.splash.SplashViewModel

@Composable
fun SplashScreen(
    onNavToNext: (Boolean) -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val state = viewModel.hasCompletedOnboardingState.collectAsStateWithLifecycle()
    SplashScreenContent(
        onNavToNext = onNavToNext,
        hasCompletedOnboarding = state.value
    )
}