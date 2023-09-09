package com.egsdevelopment.grocerio.presentation.ui.state.model.onboarding

data class OnboardingButtonRowDisplayModel(
    val buttonList: List<OnboardingButtonDisplayModel>
)

data class OnboardingButtonDisplayModel(
    val text: Int,
    val onClick: () -> Unit
)
