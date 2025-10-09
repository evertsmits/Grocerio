package com.egsdevelopment.grocerio.presentation.ui.state.composablestate.screens

import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.dish.list.DishesListModel
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.dish.overlay.DishListOverlayModel

sealed class HomeScreenState {

    data class Model(
        val dishesListModel: DishesListModel,
        val dishListOverlayModel: DishListOverlayModel,
    ) : HomeScreenState()

    sealed class Event {

        sealed class Inform : Event() {
            data class Snackbar(
                val message: String,
                val label: String?
            ) : Inform()
        }
    }
}

