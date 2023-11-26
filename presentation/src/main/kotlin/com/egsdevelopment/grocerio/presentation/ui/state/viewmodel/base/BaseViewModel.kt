package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

open class BaseViewModel<M: Any, E: Any> : ViewModel() {

    private val mutableScreenState = MutableStateFlow<ScreenState<M>>(ScreenState.Loading)
    val screenState = mutableScreenState.asStateFlow()

    private val mutableEvents = MutableSharedFlow<E>()
    val events = mutableEvents.asSharedFlow()

    protected fun updateScreenState(screenState: ScreenState<M>) = runSuspended {
            mutableScreenState.emit(screenState)
        }

    protected fun sendEvent(event: E) = runSuspended {
        mutableEvents.emit(event)
    }

    protected fun runSuspended(block: suspend() -> Unit) =
        viewModelScope.launch { block() }

    sealed class ScreenState<out M: Any> {
        object Loading : ScreenState<Nothing>()
        data class Error(val throwable: Throwable) : ScreenState<Nothing>()
        data class Success<out M: Any>(val model: M) : ScreenState<M>()
    }
}