package com.egsdevelopment.blackhawk.presentation.ui.home

import android.content.res.Resources
import androidx.lifecycle.viewModelScope
import com.egsdevelopment.blackhawk.pokemon.usecases.GetAllPokemons
import com.egsdevelopment.blackhawk.presentation.ui.base.viewmodel.BaseViewModel
import com.egsdevelopment.blackhawk.presentation.ui.home.mapper.PokemonDisplayModelMapper
import com.egsdevelopment.blackhawk.presentation.ui.home.model.HomePageDisplayModel
import com.egsdevelopment.presentation.R
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * @author e.smits
 * @version 1
 * @since 23-02-2021
 */

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val resources: Resources,
    private val getAllPokemons: GetAllPokemons,
    private val pokemonDisplayModelMapper: PokemonDisplayModelMapper
) : BaseViewModel<HomePageDisplayModel, HomeViewModel.Event>() {

    init {
        fetchData()
    }

    private fun sendSnackbarEvent() {
        sendEvent(Event.Inform.Snackbar(message = resources.getString(R.string.snackbar_message_test)))
    }
    private fun fetchData() {
        viewModelScope.launch {
            updateScreenState(
                ScreenState.Loading
            )
            getAllPokemons()
                .onSuccess { domainData ->
                    updateScreenState(
                        ScreenState.Success(
                            HomePageDisplayModel(
                                list = pokemonDisplayModelMapper.map(domainData),
                                showSnackbarCallback = ::sendSnackbarEvent
                            )
                        )
                    )
                }
                .onFailure { throwable ->
                    updateScreenState(
                        ScreenState.Error(
                            throwable = throwable
                        )
                    )
                }
        }
    }

    sealed class Event {

        sealed class Inform: Event() {
            data class Snackbar(val message: String): Inform()
        }
    }

}