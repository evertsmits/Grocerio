package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.manage

import androidx.lifecycle.viewModelScope
import com.egsdevelopment.grocerio.dish.models.Dish
import com.egsdevelopment.grocerio.dish.usecases.database.FetchAllDishes
import com.egsdevelopment.grocerio.dish.usecases.database.UpdateDish
import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishesDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ManageViewModel @Inject constructor(
    private val fetchAllDishes: FetchAllDishes,
    private val updateDish: UpdateDish
) : BaseViewModel<DishesDisplayModel, ManageViewModel.Event>() {

    private val fetchedDishes = mutableListOf<Dish>()

    init {
        goFetchDishes()
    }

    private fun goFetchDishes() {
        if (fetchedDishes.size > 0) {
            fetchedDishes.clear()
        }
        viewModelScope.launch {
            fetchAllDishes()
                .onSuccess(::handleDishes)
                .onFailure(::handleFailure)
        }
    }

    private fun handleDishes(
        dishes: List<Dish>
    ) {
        fetchedDishes.addAll(dishes)
        updateScreenState(
            ScreenState.Success(
                DishesDisplayModel(
                    dishes = dishes.map { dish ->
                        DishDisplayModel(
                            dishId = dish.id,
                            dishName = dish.name,
                            isSelected = dish.isSelected
                        )
                    }
                )
            )
        )
    }

    private fun handleFailure(throwable: Throwable) {

    }

    fun setDishSelected(model: DishDisplayModel, selected: Boolean) {
        matchDish(model)?.let { matchedDish ->
            viewModelScope.launch {
                updateDish(
                    matchedDish.copy(isSelected = selected)
                )
                    .onSuccess {
                        goFetchDishes()
                    }
                    .onFailure(::handleFailure)
            }
        } ?: run {
            //todo handle failure to match dish
        }
    }

    private fun matchDish(model: DishDisplayModel): Dish? = fetchedDishes.firstOrNull { dish -> model.dishId == dish.id }

    sealed class Event
}