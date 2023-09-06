package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.dishes

import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base.BaseViewModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.dishes.viewdata.DishesDisplayModel

class DishesViewModel: BaseViewModel<DishesDisplayModel, DishesViewModel.Event>() {

    init {

    }

    private fun fetchAllDishes()

    sealed class Event {}
}