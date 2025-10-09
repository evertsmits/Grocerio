package com.egsdevelopment.grocerio.presentation.ui.screens.home.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.dish.DishListOverlay
import com.egsdevelopment.grocerio.presentation.ui.composables.dish.DishesList
import com.egsdevelopment.grocerio.presentation.ui.composables.info.IconTitleSubtitleCombinedOnLight
import com.egsdevelopment.grocerio.presentation.ui.composables.screens.ScreenWithState
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.screens.HomeScreenState
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.home.HomeViewModel
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    onNavToManageDishes: () -> Unit,
    onNavToRandomRecipe: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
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
                        is HomeScreenState.Event.Inform.Snackbar -> {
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
                IconTitleSubtitleCombinedOnLight(
                    title = R.string.home_screen_empty_state_title,
                    subTitle = R.string.home_screen_empty_state_description
                )
                Spacer(modifier = Modifier.weight(1f))
                DishListOverlay(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(bottom = GrocerioTheme.dimensions.size_16),
                    model = model.dishListOverlayModel,
                    onNavToRandomRecipe = onNavToRandomRecipe,
                    onNavToManageDishes = onNavToManageDishes
                )
            } else {
                DishesList(
                    modifier = Modifier.weight(1f),
                    model = model.dishesListModel,
                )
                DishListOverlay(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(bottom = GrocerioTheme.dimensions.size_16),
                    model = model.dishListOverlayModel,
                    onNavToRandomRecipe = onNavToRandomRecipe,
                    onNavToManageDishes = onNavToManageDishes
                )
                SnackbarHost(
                    hostState = snackbarHostState
                )
            }
        }
    }
}