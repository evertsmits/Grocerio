package com.egsdevelopment.grocerio.presentation.ui.screens.home.screen

import androidx.compose.animation.core.Spring.DampingRatioMediumBouncy
import androidx.compose.animation.core.spring
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.dish.DishListItem
import com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.screen.ScreenWithState
import com.egsdevelopment.grocerio.presentation.ui.screens.home.HomeViewModel

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomePage(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val state by viewModel.screenState.collectAsStateWithLifecycle()
    val rowScrollState = rememberScrollState()
    ScreenWithState(
        state = state,
    ) { viewData ->
        LaunchedEffect(true) {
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
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Row(
                Modifier
                    .horizontalScroll(rowScrollState)
            ) {
                Button(onClick = {
                    viewData.generateDishesForAmountOfDays(3)
                }) {
                    Text(text = stringResource(id = R.string.generate_3_days))
                }
                Spacer(Modifier.width(12.dp))
                Button(onClick = {
                    viewData.generateDishesForAmountOfDays(4)
                }) {
                    Text(text = stringResource(id = R.string.generate_4_days))
                }
                Spacer(Modifier.width(12.dp))
                Button(onClick = {
                    viewData.generateDishesForAmountOfDays(1)
                }) {
                    Text(text = stringResource(id = R.string.generate_1_day))
                }
            }
            LazyColumn(
                contentPadding = PaddingValues(16.dp)
            ) {
                items(viewData.list.size) { position ->
                    DishListItem(
                        modifier = Modifier.animateItemPlacement(
                            spring(
                                dampingRatio = DampingRatioMediumBouncy
                            )
                        ),
                        model = viewData.list[position]
                    )
                    if (viewData.list.lastIndex != position) {
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Button(
                modifier = Modifier.align(Alignment.BottomEnd),
                onClick = {
                    viewData.copyDishes()
                }
            ) {
                Text(text = stringResource(id = R.string.copy))
            }
        }
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            SnackbarHost(
                modifier = Modifier.align(Alignment.BottomCenter),
                hostState = snackbarHostState
            )
        }
    }
}