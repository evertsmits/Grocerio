package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.dishes

import com.egsdevelopment.grocerio.dish.models.Dish
import com.egsdevelopment.grocerio.dish.usecases.database.FetchAllDishes
import com.egsdevelopment.grocerio.dish.usecases.database.UpdateDish
import com.egsdevelopment.grocerio.presentation.ui.state.mapper.dish.DishesDisplayModelMapper
import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base.BaseViewModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.dishes.viewdata.DishesDisplayModel
import javax.inject.Inject

class DishesViewModel @Inject constructor(
    private val fetchAllDishes: FetchAllDishes,
    private val updateDish: UpdateDish,
    private val dishesDisplayModelMapper: DishesDisplayModelMapper
): BaseViewModel<DishesDisplayModel, DishesViewModel.Event>() {

    private val domainList: List<Dish> = emptyList()

    init {
        goFetchAllDishes()
    }

    private fun goFetchAllDishes() {
        runSuspended {
            fetchAllDishes()
                .onSuccess { domain ->
                    updateScreenState(
                        ScreenState.Success(
                            dishesDisplayModelMapper.mapDomainList(
                                list = domain,
                                onSelectedDish = ::onSelectedDish
                            )
                        )
                    )
                }
                .onFailure {  }
        }
    }

    private fun onSelectedDish(dish: DishDisplayModel) {
        goUpdateDish(dish = dish)
    }

    private fun goUpdateDish(dish: DishDisplayModel) {
        val dishToUpdate = domainList.firstOrNull { domainDish ->
            domainDish.id == dish.dishId
        }
        if (dishToUpdate == null) {
            //todo perform failure flow
        } else {
            runSuspended {
                updateDish(dish = dishToUpdate)
                    .onSuccess { goFetchAllDishes() }
                    .onFailure {
                        //todo perform failure flow
                    }
            }
        }
    }

    sealed class Event {}
}