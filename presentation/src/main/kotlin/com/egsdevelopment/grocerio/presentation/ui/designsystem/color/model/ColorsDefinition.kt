package com.egsdevelopment.grocerio.presentation.ui.designsystem.color.model

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/**
 * This class contains all the references to colors used in the app.
 * If a new composable gets created a new color gets added.
 */
data class ColorsDefinition(
    val background: Color,
    val onboardingNextButton: Color,
    val copyIngredientsButton: Color,
    val manageDishesButton: Color,
    val textRegular: Color,
    val textRegularOnLight: Color,
    val dishBackground: Color,
    val buttonDisabledColor: Color,
    val dishUnlockedBackground: Color,
    val dishLockedBackground: Color,
    val backIconTint: Color,
    val lockIconTint: Color,
    val plusIconTint: Color,
    val minIconTint: Color,
    val searchBarBackgroundUnfocussed: Color,
    val searchBarBackgroundFocussed: Color,
    val searchbarInput: Color,
    val dishBackgroundSelected: Color,
    val dishBackgroundUnselected: Color,
    val dishAmountSelectorBackground: Color,
    val dishAmountButtonBackground: Color,
    val generateButtonBackground: Color,
    val generateButtonDisabledBackground: Color,
    val onboardingPage1Background: Color,
    val onboardingPage2Background: Color,
    val onboardingPage3Background: Color,
    val onboardingDotUnselected: Color,
    val onboardingDotSelected: Color,
    val backButtonBackground: Color,
    val clearSearchTermBackground: Color,
    val splashBackground: Brush,
    val dishListBottomGradient: Brush
)
