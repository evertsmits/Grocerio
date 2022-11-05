package com.example.blackhawk.presentation.ui.home.screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.blackhawk.presentation.ui.composables.screenstate.handler.ScreenStateHandler
import com.example.blackhawk.presentation.ui.home.HomeViewModel

@Composable
fun HomePage(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.screenState.collectAsState()
    ScreenStateHandler(
        screenState = state
    ) { viewData ->
        LazyColumn {
            items(viewData.size) { position ->
                Text(
                    text = viewData[position].name
                )
            }
        }
    }
}