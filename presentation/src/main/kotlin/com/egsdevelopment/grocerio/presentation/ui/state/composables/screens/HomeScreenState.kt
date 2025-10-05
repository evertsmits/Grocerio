package com.egsdevelopment.grocerio.presentation.ui.state.composables.screens

import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.list.DishesListModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.overlay.DishListOverlayModel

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

