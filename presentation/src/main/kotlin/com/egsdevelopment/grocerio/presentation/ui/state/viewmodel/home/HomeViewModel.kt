package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.home

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.res.Resources
import androidx.core.content.ContextCompat.getSystemService
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.egsdevelopment.grocerio.dish.usecases.lockeddishes.GetLockedDishes
import com.egsdevelopment.grocerio.dish.usecases.lockeddishes.LockDish
import com.egsdevelopment.grocerio.dish.usecases.lockeddishes.UnlockDish
import com.egsdevelopment.grocerio.dishwithingredients.usecases.FetchAllDishesWithIngredients
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.state.formatter.IngredientsClipboardFormatter
import com.egsdevelopment.grocerio.presentation.ui.state.mapper.dish.DishWithIngredientsDisplayModelMapper
import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishWithIngredientsDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.model.ingredient.IngredientDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base.BaseViewModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.home.viewdata.HomePageDisplayModel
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
    private val context: Context,
    private val fetchAllDishesWithIngredients: FetchAllDishesWithIngredients,
    private val dishWithIngredientsDisplayModelMapper: DishWithIngredientsDisplayModelMapper,
    private val ingredientsClipboardFormatter: IngredientsClipboardFormatter,
    private val getLockedDishes: GetLockedDishes,
    private val lockDish: LockDish,
    private val unlockDish: UnlockDish
) : BaseViewModel<HomePageDisplayModel, HomeViewModel.Event>() {

    private var dishesList = listOf<DishWithIngredientsDisplayModel>()
    private var shouldShowLockedDishSnackbar = true

    init {
        fetchDBData()
    }

    private fun sendSnackbarEvent(message: String, label: String?) {
        sendEvent(
            Event.Inform.Snackbar(
                message = message,
                label = label
            )
        )
    }

    private fun generateDishes() {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            val pickedDishes = dishesList
                .asSequence()
                .shuffled()
                .filter { dish ->
                    getLockedDishes().find { lockedDishEntry -> lockedDishEntry.dishId == dish.dishId } == null
                }
                .take(currentState.viewData.amountOfDishes)
                .toList()
            updateScreenState(
                ScreenState.Success(
                    currentState.viewData.copy(list = matchDishesWithLockedDishes(pickedDishes))
                )
            )
        }
    }

    private fun matchDishesWithLockedDishes(
        pickedDishes: List<DishWithIngredientsDisplayModel>
    ): List<DishWithIngredientsDisplayModel> {
        val mutablePickedDishes = pickedDishes.toMutableList()
        val currentlyLockedDishes = getLockedDishes()
        viewModelScope.launch {
            currentlyLockedDishes.forEach { lockedDishEntry ->
                dishesList.find { it.dishId == lockedDishEntry.dishId }?.let { matchedDish ->
                    if (lockedDishEntry.positionInDishList >= mutablePickedDishes.size) {
                        mutablePickedDishes[mutablePickedDishes.lastIndex] =
                            matchedDish.copy(isLocked = true)
                        unlockDish(lockedDishEntry.dishId)
                        lockDish(lockedDishEntry.dishId, mutablePickedDishes.lastIndex)
                    } else {
                        mutablePickedDishes[lockedDishEntry.positionInDishList] =
                            matchedDish.copy(isLocked = true)
                    }

                }
            }
        }
        return mutablePickedDishes
    }

    private fun onLockDish(dish: DishWithIngredientsDisplayModel, position: Int) {
        viewModelScope.launch {
            lockDish(dish.dishId, position)
                .onSuccess {
                    refreshDishesUI()
                }
        }
        checkIfGenerateButtonShouldBeLocked()
    }

    private fun refreshDishesUI() {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            updateScreenState(
                ScreenState.Success(
                    currentState.viewData.copy(
                        list = matchDishesWithLockedDishes(currentState.viewData.list.map { it.copy(isLocked = false)})
                    )
                )
            )
        }
    }

    private fun onUnlockDish(dishId: Int) {
        shouldShowLockedDishSnackbar = true
        viewModelScope.launch {
            unlockDish(dishId)
                .onSuccess {
                    refreshDishesUI()
                }
        }
        checkIfGenerateButtonShouldBeLocked()
    }

    private fun increaseAmount() {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            val newAmountOfDishes = currentState.viewData.amountOfDishes + 1
            updateScreenState(
                ScreenState.Success(
                    currentState.viewData.copy(amountOfDishes = newAmountOfDishes)
                )
            )
            checkIfGenerateButtonShouldBeLocked()
        }
    }

    private fun checkIfGenerateButtonShouldBeLocked() {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            val lockedDishesSize = getLockedDishes().size
            updateScreenState(
                ScreenState.Success(
                    currentState.viewData.copy(
                        isGenerateLocked = lockedDishesSize > 0 && lockedDishesSize == currentState.viewData.amountOfDishes
                    )
                )
            )
        }
    }

    private fun decreaseAmount() {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            if (currentState.viewData.amountOfDishes != 0) {
                val newAmountOfDishes = currentState.viewData.amountOfDishes - 1
                val lockedDishesSize = getLockedDishes().size
                if (lockedDishesSize != 0 && newAmountOfDishes <= lockedDishesSize) {
                    if (shouldShowLockedDishSnackbar) {
                        sendSnackbarEvent(
                            message = resources.getString(R.string.snackbar_message_too_many_locked_dishes),
                            label = null
                        )
                        shouldShowLockedDishSnackbar = false
                    }
                } else {
                    updateScreenState(
                        ScreenState.Success(
                            currentState.viewData.copy(amountOfDishes = newAmountOfDishes)
                        )
                    )
                }
            }
        }
    }

    private fun copyDishes() {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            val clipboard = getSystemService(context, ClipboardManager::class.java) as ClipboardManager
            val clipData = ClipData.newPlainText(
                "ingredienten",
                ingredientsClipboardFormatter.formatListOfIngredients(
                    convertDishesWithIngredientsToListOfIngredients(currentState.viewData.list)
                )
            )
            clipboard.setPrimaryClip(clipData)
            if (android.os.Build.VERSION.SDK_INT <= android.os.Build.VERSION_CODES.S_V2) {
                sendSnackbarEvent(
                    message = resources.getString(R.string.snackbar_message_copied_dishes),
                    label = resources.getString(R.string.snackbar_message_copied_dishes_action_label)
                )
            }
        }
    }

    private fun convertDishesWithIngredientsToListOfIngredients(
        dishesWithIngredients: List<DishWithIngredientsDisplayModel>
    ): List<IngredientDisplayModel> {
        return dishesWithIngredients.flatMap { dishWithIngredients ->
            dishWithIngredients.ingredients.map { ingredient ->
                ingredient
            }
        }
    }

    private fun fetchDBData() {
        viewModelScope.launch {
            updateScreenState(
                ScreenState.Loading
            )
            fetchAllDishesWithIngredients()
                .onSuccess { domain ->
                    dishesList = dishWithIngredientsDisplayModelMapper.map(
                        domain = domain
                    )
                    updateScreenState(
                        ScreenState.Success(
                            HomePageDisplayModel(
                                emptyList(),
                                generateDishes = ::generateDishes,
                                onIncreaseAmount = ::increaseAmount,
                                onDescreaseAmount = ::decreaseAmount,
                                onLockDish = ::onLockDish,
                                onUnlockDish = ::onUnlockDish,
                                amountOfDishes = 0,
                                copyDishes = ::copyDishes,
                                isGenerateLocked = false
                            )
                        )
                    )
                }
                .onFailure {
                    val exception = it
                }
        }
    }

    sealed class Event {

        sealed class Inform : Event() {
            data class Snackbar(
                val message: String,
                val label: String?
            ) : Inform()
        }
    }
}