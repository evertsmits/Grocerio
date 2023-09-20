package com.egsdevelopment.grocerio.presentation.ui.screens.home.screen

import androidx.compose.animation.core.Spring.DampingRatioMediumBouncy
import androidx.compose.animation.core.spring
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.button.SpreadButtonRow
import com.egsdevelopment.grocerio.presentation.ui.composables.dish.DishAmountSelector
import com.egsdevelopment.grocerio.presentation.ui.composables.dish.DishListItem
import com.egsdevelopment.grocerio.presentation.ui.composables.info.TitleSubtitleCombinedOnLight
import com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.screen.ScreenWithState
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.model.button.ButtonDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.model.button.ButtonsDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.home.HomeViewModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.home.viewdata.HomePageDisplayModel
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val state by viewModel.screenState.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    ScreenWithState(
        modifier = Modifier.background(GrocerioTheme.colors.background),
        state = state,
    ) { viewData ->
        DisposableEffect(true) {
            scope.launch {
                viewModel.events.collect { event ->
                    when (event) {
                        is HomeViewModel.Event.Inform.Snackbar -> {
                            snackbarHostState.showSnackbar(
                                message = event.message,
                                actionLabel = event.label
                            )
                        }
                    }
                }
            }
            onDispose {
                scope.cancel()
            }
        }
        Column(
            modifier = Modifier
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = GrocerioTheme.dimensions.size_16)
        ) {
            if (viewData.list.isEmpty()) {
                Spacer(modifier = Modifier.weight(1f))
                Column(
                    modifier = Modifier
                        .height(GrocerioTheme.dimensions.size_200)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom
                ) {
                    Image(
                        modifier = Modifier
                            .width(GrocerioTheme.dimensions.size_150)
                            .height(GrocerioTheme.dimensions.size_200),
                        painter = painterResource(id = R.drawable.ic_empty_state),
                        contentDescription = stringResource(id = R.string.cd_empty_state_home),
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                TitleSubtitleCombinedOnLight(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    title = R.string.home_screen_empty_state_title,
                    subtitle = R.string.home_screen_empty_state_description
                )
                Spacer(modifier = Modifier.weight(1f))
                ManageList(
                    modifier = Modifier
                        .fillMaxWidth(),
                    viewData = viewData
                )
            } else {
                DishesList(
                    modifier = Modifier.weight(1f),
                    viewData = viewData
                )
                ManageList(
                    modifier = Modifier
                        .fillMaxWidth(),
                    viewData = viewData
                )
                SnackbarHost(
                    hostState = snackbarHostState
                )
            }
        }
    }
}

@Composable
private fun OptionsRow(viewData: HomePageDisplayModel) {
    SpreadButtonRow(buttonsDisplayModel = ButtonsDisplayModel(
        listOf(
            ButtonDisplayModel(
                backgroundColor = GrocerioTheme.colors.copyIngredientsButton,
                textRes = R.string.home_screen_button_row_copy,
                textStyle = GrocerioTheme.typography.buttonSmall,
                horizontalPadding = GrocerioTheme.dimensions.size_12,
                onClick = {
                    viewData.copyDishes()
                }
            ),
            ButtonDisplayModel(
                backgroundColor = GrocerioTheme.colors.manageDishesButton,
                textRes = R.string.home_screen_button_row_manage,
                textStyle = GrocerioTheme.typography.buttonSmall,
                horizontalPadding = GrocerioTheme.dimensions.size_12,
                onClick = {
                    //todo handle onclick nav to manage dishes
                }
            )
        )
    ))
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun DishesList(
    modifier: Modifier = Modifier,
    viewData: HomePageDisplayModel
) {
    Box(modifier = modifier) {
        LazyColumn {
            items(viewData.list.size) { position ->
                DishListItem(
                    modifier = Modifier
                        .animateItemPlacement(
                            spring(
                                dampingRatio = DampingRatioMediumBouncy
                            )
                        ),
                    onLockDish = {
                        viewData.onLockDish(it, position)
                    },
                    onUnlockDish = {
                        viewData.onUnlockDish(it.dishId)
                    },
                    model = viewData.list[position]
                )
                Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_16))
            }
        }
        ListBottomGradient(GrocerioTheme.colors.dishListBottomGradient)
    }
}

@Composable
fun ListBottomGradient(
    gradient: Brush
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomCenter
    ) {
        Box(
            modifier = Modifier
                .height(GrocerioTheme.dimensions.size_16)
                .fillMaxWidth()
                .background(gradient)
        )
    }
}

@Composable
private fun ManageList(
    modifier: Modifier = Modifier,
    viewData: HomePageDisplayModel
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_12))
        OptionsRow(viewData = viewData)
        Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_12))
        DishAmountSelector(
            amount = viewData.amountOfDishes.toString(),
            onDecreaseAmount = viewData.onDescreaseAmount,
            onIncreaseAmount = viewData.onIncreaseAmount,
            onGenerateClick = viewData.generateDishes,
            isGenerateButtonLocked = viewData.isGenerateLocked
        )
    }
}