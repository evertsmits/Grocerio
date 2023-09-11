package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.home

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.res.Resources
import androidx.core.content.ContextCompat.getSystemService
import androidx.lifecycle.viewModelScope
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
    private val ingredientsClipboardFormatter: IngredientsClipboardFormatter
) : BaseViewModel<HomePageDisplayModel, HomeViewModel.Event>() {

    private var dishesList = listOf<DishWithIngredientsDisplayModel>()

    init {
        fetchDBData()
    }

    private fun sendSnackbarEvent(message: String, label: String) {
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
            val randomDishes =
                dishesList.asSequence().shuffled().take(currentState.viewData.amountOfDishes).toList()
            updateScreenState(
                ScreenState.Success(
                    HomePageDisplayModel(
                        randomDishes,
                        generateDishes = ::generateDishes,
                        onIncreaseAmount = ::increaseAmount,
                        onDescreaseAmount = ::decreaseAmount,
                        onLockDish = ::lockDish,
                        onUnlockDish = ::unlockDish,
                        amountOfDishes = currentState.viewData.amountOfDishes,
                        copyDishes = ::copyDishes
                    )
                )
            )
        }
    }

    private fun increaseAmount() {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            val newAmountOfDishes = currentState.viewData.amountOfDishes + 1
            updateScreenState(
                ScreenState.Success(
                    HomePageDisplayModel(
                        currentState.viewData.list,
                        generateDishes = ::generateDishes,
                        onIncreaseAmount = ::increaseAmount,
                        onDescreaseAmount = ::decreaseAmount,
                        onLockDish = ::lockDish,
                        onUnlockDish = ::unlockDish,
                        amountOfDishes = newAmountOfDishes,
                        copyDishes = ::copyDishes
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
                updateScreenState(
                    ScreenState.Success(
                        HomePageDisplayModel(
                            currentState.viewData.list,
                            generateDishes = ::generateDishes,
                            onIncreaseAmount = ::increaseAmount,
                            onDescreaseAmount = ::decreaseAmount,
                            onLockDish = ::lockDish,
                            onUnlockDish = ::unlockDish,
                            amountOfDishes = newAmountOfDishes,
                            copyDishes = ::copyDishes
                        )
                    )
                )
            }
        }
    }

    private fun lockDish(dishWithIngredientsDisplayModel: DishWithIngredientsDisplayModel) {
    }

    private fun unlockDish(dishWithIngredientsDisplayModel: DishWithIngredientsDisplayModel) {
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
                                onLockDish = ::lockDish,
                                onUnlockDish = ::unlockDish,
                                amountOfDishes = 0,
                                copyDishes = ::copyDishes,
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
                val label: String
            ) : Inform()
        }
    }
}