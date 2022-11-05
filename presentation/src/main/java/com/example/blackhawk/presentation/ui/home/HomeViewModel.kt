package com.example.blackhawk.presentation.ui.home

import android.content.res.Resources
import androidx.lifecycle.ViewModel
import com.example.blackhawk.presentation.ui.base.viewmodel.BaseViewModel
import com.example.blackhawk.presentation.ui.home.model.PokemonDisplayModel
import com.example.presentation.R
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * @author e.smits
 * @version 1
 * @since 23-02-2021
 */

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val resources: Resources
) : BaseViewModel<List<PokemonDisplayModel>, HomeViewModel.Event>() {

    init {
        emitSomeMockData()
    }

    fun sendSnackbarEvent() {
        sendEvent(Event.Inform.Snackbar(message = resources.getString(R.string.snackbar_message_test)))
    }
    private fun emitSomeMockData() {
        updateScreenState(
            ScreenState.Success(
                listOf(
                    PokemonDisplayModel(
                        name = "Pickachu"
                    ),
                    PokemonDisplayModel(
                        name = "Balbasaur"
                    ),
                    PokemonDisplayModel(
                        name = "Charmander"
                    ),
                    PokemonDisplayModel(
                        name = "Squirtle"
                    )
                )
            )
        )
    }

    sealed class Event {

        sealed class Inform: Event() {
            data class Snackbar(val message: String): Inform()
        }
    }

}