package com.egsdevelopment.grocerio.presentation.ui.composables.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.button.SpreadButtonRow
import com.egsdevelopment.grocerio.presentation.ui.composables.dish.DishAmountSelector
import com.egsdevelopment.grocerio.presentation.ui.composables.dish.DishesList
import com.egsdevelopment.grocerio.presentation.ui.composables.info.TitleSubtitleCombinedOnLight
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.overlay.DishListOverlayModel
import com.egsdevelopment.grocerio.presentation.ui.state.model.button.ButtonDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.model.button.ButtonsDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.home.HomeViewModel
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

@Composable
fun HomeScreenContent(
    viewModel: HomeViewModel = hiltViewModel(),
    onNavToManageDishes: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val state by viewModel.screenState.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    ScreenWithState(
        modifier = Modifier.background(GrocerioTheme.colors.background),
        state = state,
    ) { model ->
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
                .padding(horizontal = GrocerioTheme.dimensions.size_16)
        ) {
            if (model.dishesListModel.state.dishesList.isEmpty()) {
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
                DishListOverlay(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(bottom = GrocerioTheme.dimensions.size_16),
                    model = model.dishListOverlayModel,
                    onNavToManageDishes = onNavToManageDishes
                )
            } else {
                DishesList(
                    modifier = Modifier
                        .weight(1f)
                        .statusBarsPadding()
                        .padding(top = GrocerioTheme.dimensions.size_16)
                    ,
                    model = model.dishesListModel,
                )
                DishListOverlay(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(bottom = GrocerioTheme.dimensions.size_16),
                    model = model.dishListOverlayModel,
                    onNavToManageDishes = onNavToManageDishes
                )
                SnackbarHost(
                    hostState = snackbarHostState
                )
            }
        }
    }
}

@Composable
private fun DishListOverlay(
    modifier: Modifier = Modifier,
    model: DishListOverlayModel,
    onNavToManageDishes: () -> Unit
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_12))
        SpreadButtonRow(buttonsDisplayModel = ButtonsDisplayModel(
            listOf(
                ButtonDisplayModel(
                    backgroundColor = if (model.copyButtonModel.isEnabled) GrocerioTheme.colors.copyIngredientsButton else GrocerioTheme.colors.buttonDisabledColor,
                    textRes = R.string.home_screen_button_row_copy,
                    textStyle = GrocerioTheme.typography.buttonSmall,
                    horizontalPadding = GrocerioTheme.dimensions.size_12,
                    onClick = {
                        model.events.copyDishes()
                    },
                    isEnabled = model.copyButtonModel.isEnabled
                ),
                ButtonDisplayModel(
                    backgroundColor = GrocerioTheme.colors.manageDishesButton,
                    textRes = R.string.home_screen_button_row_manage,
                    textStyle = GrocerioTheme.typography.buttonSmall,
                    horizontalPadding = GrocerioTheme.dimensions.size_12,
                    onClick = {
                        onNavToManageDishes()
                    },
                    isEnabled = true
                )
            )
        ))
        Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_12))
        DishAmountSelector(
            model = model.dishAmountSelectorModel
        )
    }
}