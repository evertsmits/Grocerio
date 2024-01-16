package com.egsdevelopment.grocerio.presentation.ui.designsystem.color

import androidx.compose.runtime.staticCompositionLocalOf
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.model.ColorsDefinition
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.Black
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.BrightOrange
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.BrightOrange90
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.DarkDishListBrush
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.DarkSplashBrush
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.FadedBlack
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.Gray
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.LightBrown
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.LightBrown25
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.LightBrown90
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.LightDishListBrush
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.LightSplashBrush
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.Skin
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.Skin90
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.palette.White

internal val LocalColors = staticCompositionLocalOf { grocerioLightColors }

internal val grocerioLightColors = ColorsDefinition(
    background = White,
    onboardingNextButton = Skin,
    copyIngredientsButton = Skin,
    manageDishesButton = LightBrown,
    textRegular = White,
    textRegularOnLight = Black,
    dishBackground = BrightOrange,
    buttonDisabledColor = Gray,
    dishUnlockedBackground = BrightOrange,
    dishLockedBackground = Gray,
    backIconTint = White,
    lockIconTint = White,
    plusIconTint = White,
    minIconTint = White,
    searchBarBackgroundUnfocussed = Skin,
    searchBarBackgroundFocussed = BrightOrange,
    searchbarInput = White,
    dishBackgroundSelected = BrightOrange,
    dishBackgroundUnselected = Skin,
    dishAmountSelectorBackground = BrightOrange,
    dishAmountButtonBackground = Skin,
    generateButtonBackground = Skin,
    generateButtonDisabledBackground = Gray,
    onboardingPage1Background = BrightOrange90,
    onboardingPage2Background = Skin90,
    onboardingPage3Background = LightBrown90,
    onboardingDotUnselected = Skin,
    onboardingDotSelected = BrightOrange,
    backButtonBackground = LightBrown,
    clearSearchTermBackground = Skin,
    splashBackground = LightSplashBrush,
    dishListBottomGradient = LightDishListBrush
)

internal val grocerioDarkColors = ColorsDefinition(
    background = FadedBlack,
    onboardingNextButton = Skin90,
    copyIngredientsButton = LightBrown25,
    manageDishesButton = LightBrown,
    textRegular = White,
    textRegularOnLight = White,
    dishBackground = BrightOrange,
    buttonDisabledColor = Gray,
    dishUnlockedBackground = BrightOrange,
    dishLockedBackground = Gray,
    backIconTint = LightBrown,
    lockIconTint = White,
    plusIconTint = White,
    minIconTint = White,
    searchBarBackgroundUnfocussed = Skin,
    searchBarBackgroundFocussed = BrightOrange,
    searchbarInput = White,
    dishBackgroundSelected = BrightOrange,
    dishBackgroundUnselected = Skin,
    dishAmountSelectorBackground = BrightOrange,
    dishAmountButtonBackground = Skin,
    generateButtonBackground = Skin,
    generateButtonDisabledBackground = Gray,
    onboardingPage1Background = FadedBlack,
    onboardingPage2Background = FadedBlack,
    onboardingPage3Background = FadedBlack,
    onboardingDotUnselected = Skin,
    onboardingDotSelected = BrightOrange,
    backButtonBackground = LightBrown,
    clearSearchTermBackground = Skin,
    splashBackground = DarkSplashBrush,
    dishListBottomGradient = DarkDishListBrush
)