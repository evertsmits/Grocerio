package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.manage

import androidx.lifecycle.viewModelScope
import com.egsdevelopment.grocerio.dish.models.Dish
import com.egsdevelopment.grocerio.dish.usecases.database.FetchAllDishes
import com.egsdevelopment.grocerio.dish.usecases.database.UpdateDish
import com.egsdevelopment.grocerio.presentation.ui.state.composables.screens.ManageScreenModel
import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishesDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class ManageViewModel @Inject constructor(
    private val fetchAllDishes: FetchAllDishes,
    private val updateDish: UpdateDish
) : BaseViewModel<ManageScreenModel, ManageViewModel.Event>() {

    private companion object {
        const val TAG = "ManageViewModel"
    }

    private val fetchedDishes = mutableListOf<Dish>()
    private var query: String = ""

    init {
        goFetchDishes()
    }

    private fun goFetchDishes() {
        viewModelScope.launch {
            fetchAllDishes()
                .onSuccess(::handleDishes)
                .onFailure(::handleFailure)
        }
    }

    private fun handleDishes(
        dishes: List<Dish>
    ) {
        if (fetchedDishes.isNotEmpty()) fetchedDishes.clear()
        val filteredDishes = filterDishesOnQuery(dishes)
        fetchedDishes.addAll(filteredDishes)
        updateScreenState(
            ScreenState.Success(
                ManageScreenModel(
                    dishes = DishesDisplayModel(
                        dishes = filteredDishes.map { dish ->
                        DishDisplayModel(
                            dishId = dish.id,
                            dishName = dish.name,
                            isSelected = dish.isSelected
                        )
                    }
                ),
                    query = query
                )
            )
        )
    }

    private fun filterDishesOnQuery(dishes: List<Dish>): List<Dish> {
        return dishes.filter {
            it.name.contains(query)
        }
    }

    private fun handleFailure(throwable: Throwable) {
        Timber.e("$TAG: A failure occured: ${throwable.message}")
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

    fun updateQuery(newQuery: String) {
        query = newQuery
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            updateScreenState(
                ScreenState.Success(
                    currentState.model.copy(
                        query = newQuery
                    )
                )
            )
            goFetchDishes()
        }
    }

    fun clearQuery() {
        updateQuery(newQuery = "")
    }

    private fun matchDish(model: DishDisplayModel): Dish? = fetchedDishes.firstOrNull { dish -> model.dishId == dish.id }

    sealed class Event
}