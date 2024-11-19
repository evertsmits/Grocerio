package com.egsdevelopment.grocerio.presentation.ui.screens.onboarding.screen

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.circleindicator.CircleIndicator
import com.egsdevelopment.grocerio.presentation.ui.composables.screens.Screen
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.screens.onboarding.screen.page.OnboardingPage
import com.egsdevelopment.grocerio.presentation.ui.state.model.button.ButtonDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.model.button.ButtonsDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.onboarding.OnboardingViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingContainerScreen(
    viewModel: OnboardingViewModel = hiltViewModel(),
    onNavToNext: () -> Unit,
    onNavToManage: () -> Unit
) {
    val pageCount = 3
    val pagerState = rememberPagerState(pageCount = { pageCount })
    val scope = rememberCoroutineScope()
    val background by animateColorAsState(
        targetValue = determineBackgroundColor(
            page = pagerState.currentPage
        ),
        animationSpec = tween(350, easing = LinearOutSlowInEasing),
        label = "onboarding_background_animation_label"
    )
    Screen(modifier = Modifier.background(background)) {
        Column(
            modifier = Modifier.systemBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            HorizontalPager(
                modifier = Modifier
                    .weight(.9f), state = pagerState

            ) { pageIndex ->
                when (pageIndex) {
                    0 -> OnboardingPage(
                        title = R.string.onboarding_page_1_title,
                        subtitle = R.string.onboarding_page_1_subtitle,
                        iconContentDescription = R.string.cd_onboarding_page_1_icon,
                        icon = R.drawable.ic_app_icon,
                        iconWidth = GrocerioTheme.dimensions.size_82,
                        buttonsDisplayModel = ButtonsDisplayModel(
                            buttonList = listOf(
                                ButtonDisplayModel(
                                    backgroundColor = GrocerioTheme.colors.onboardingNextButton,
                                    textRes = R.string.onboarding_next_button,
                                    textStyle = GrocerioTheme.typography.button,
                                    horizontalPadding = GrocerioTheme.dimensions.size_48,
                                    onClick = {
                                        scope.launch {
                                            pagerState.animateScrollToPage(page = 1)
                                        }
                                    },
                                    isEnabled = true
                                )
                            )
                        )
                    )

                    1 -> OnboardingPage(
                        title = R.string.onboarding_page_2_title,
                        subtitle = R.string.onboarding_page_2_subtitle,
                        iconContentDescription = R.string.cd_onboarding_page_2_icon,
                        icon = R.drawable.ic_choose_dishes,
                        iconWidth = GrocerioTheme.dimensions.size_110,
                        buttonsDisplayModel = ButtonsDisplayModel(
                            buttonList = listOf(
                                ButtonDisplayModel(
                                    backgroundColor = GrocerioTheme.colors.onboardingNextButton,
                                    textRes = R.string.onboarding_manage_dishes_button,
                                    textStyle = GrocerioTheme.typography.button,
                                    horizontalPadding = GrocerioTheme.dimensions.size_48,
                                    onClick = {
                                        scope.launch {
                                            onNavToManage()
                                        }
                                    },
                                    isEnabled = true
                                ),
                                ButtonDisplayModel(
                                    backgroundColor = GrocerioTheme.colors.onboardingNextButton,
                                    textRes = R.string.onboarding_next_button,
                                    textStyle = GrocerioTheme.typography.button,
                                    horizontalPadding = GrocerioTheme.dimensions.size_48,
                                    onClick = {
                                        scope.launch {
                                            pagerState.animateScrollToPage(page = 2)
                                        }
                                    },
                                    isEnabled = true
                                )
                            )
                        )
                    )
                    2 -> OnboardingPage(
                        title = R.string.onboarding_page_3_title,
                        subtitle = R.string.onboarding_page_3_subtitle,
                        iconContentDescription = R.string.cd_onboarding_page_3_icon,
                        iconWidth = GrocerioTheme.dimensions.size_110,
                        icon = R.drawable.ic_plus_minus,
                        buttonsDisplayModel = ButtonsDisplayModel(
                            buttonList = listOf(
                                ButtonDisplayModel(
                                    backgroundColor = GrocerioTheme.colors.onboardingNextButton,
                                    textRes = R.string.onboarding_finish_button,
                                    textStyle = GrocerioTheme.typography.button,
                                    horizontalPadding = GrocerioTheme.dimensions.size_48,
                                    onClick = {
                                        scope.launch {
                                            viewModel.completed()
                                            onNavToNext()
                                        }
                                    },
                                    isEnabled = true
                                )
                            )
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_16))
            CircleIndicator(
                modifier = Modifier.wrapContentHeight(),
                amountOfIndicators = pageCount,
                chosenIndicatorIndex = pagerState.currentPage
            )
            Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_16))
        }
    }
}

@Composable
fun determineBackgroundColor(
    page: Int
): Color {
    return when (page) {
        0 -> GrocerioTheme.colors.onboardingPage1Background
        1 -> GrocerioTheme.colors.onboardingPage2Background
        2 -> GrocerioTheme.colors.onboardingPage3Background
        else -> GrocerioTheme.colors.onboardingPage1Background
    }
}