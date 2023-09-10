package com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.handler.ScreenStateHandler
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base.BaseViewModel

@Composable
fun <VD : Any> ScreenWithState(
    modifier: Modifier,
    state: BaseViewModel.ScreenState<VD>,
    successContent: @Composable (VD) -> Unit,
) {
    Screen(
        modifier = modifier
    ) {
        ScreenStateHandler<VD>(
            screenState = state,
            content = successContent
        )
    }
}