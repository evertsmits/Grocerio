package com.egsdevelopment.blackhawk.presentation.ui.home

import android.content.res.Resources
import androidx.lifecycle.ViewModel
import com.egsdevelopment.blackhawk.presentation.ui.base.viewmodel.BaseViewModel
import com.egsdevelopment.blackhawk.presentation.ui.home.model.HomePageDisplayModel
import com.egsdevelopment.blackhawk.presentation.ui.home.model.PokemonDisplayModel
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
) : BaseViewModel<HomePageDisplayModel, HomeViewModel.Event>() {

    init {
        emitSomeMockData()
    }

    private fun sendSnackbarEvent() {
        sendEvent(Event.Inform.Snackbar(message = resources.getString(R.string.snackbar_message_test)))
    }
    private fun emitSomeMockData() {
        updateScreenState(
            ScreenState.Success(
                HomePageDisplayModel(
                    list = listOf(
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
                    ),
                    showSnackbarCallback = ::sendSnackbarEvent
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