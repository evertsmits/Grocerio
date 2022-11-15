package com.egsdevelopment.blackhawk.presentation.ui.home.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.ExperimentalLifecycleComposeApi
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.blackhawk.presentation.ui.composables.screenstate.handler.ScreenStateHandler
import com.egsdevelopment.blackhawk.presentation.ui.home.HomeViewModel
import com.egsdevelopment.presentation.R

@OptIn(ExperimentalLifecycleComposeApi::class)
@Composable
fun HomePage(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val snackbarMessage = stringResource(id = R.string.snackbar_message_test)
    val snackbarLabel = stringResource(id = R.string.snackbar_message_test_action_label)
    val state by viewModel.screenState.collectAsStateWithLifecycle()
    ScreenStateHandler(
        screenState = state
    ) { viewData ->
        LaunchedEffect(true) {
            viewModel.events.collect {
                when (it) {
                    is HomeViewModel.Event.Inform.Snackbar -> {
                        snackbarHostState.showSnackbar(
                            message = snackbarMessage,
                            actionLabel = snackbarLabel
                        )
                    }
                }
            }
        }
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Button(onClick = {
                viewData.showSnackbarCallback()
            }) {
                Text(text = stringResource(id = R.string.show_snackbar))
            }
            LazyColumn {
                items(viewData.list.size) { position ->
                    Text(
                        text = viewData.list[position].name
                    )
                }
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