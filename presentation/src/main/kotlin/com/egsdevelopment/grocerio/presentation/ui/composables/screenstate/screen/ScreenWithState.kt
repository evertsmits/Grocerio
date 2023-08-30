package com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.screen

import androidx.compose.runtime.Composable
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base.BaseViewModel
import com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.handler.ScreenStateHandler

@Composable
fun <VD: Any> ScreenWithState(
    state: BaseViewModel.ScreenState<VD>,
    successContent: @Composable (VD) -> Unit,
    ) {
    Screen {
        ScreenStateHandler<VD>(
            screenState = state,
            content = successContent
        )
    }
}