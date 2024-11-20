package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.home

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.res.Resources
import androidx.core.content.ContextCompat.getSystemService
import androidx.lifecycle.viewModelScope
import com.egsdevelopment.grocerio.dish.models.DishesGenerateOptions
import com.egsdevelopment.grocerio.dish.usecases.dishes.FetchDishesFromDB
import com.egsdevelopment.grocerio.dish.usecases.dishes.GenerateDishes
import com.egsdevelopment.grocerio.dish.usecases.dishes.GetCurrentDishes
import com.egsdevelopment.grocerio.dish.usecases.dishes.GetSelectedDishCount
import com.egsdevelopment.grocerio.dish.usecases.dishes.LockDish
import com.egsdevelopment.grocerio.dish.usecases.dishes.ObserveChangeSelectedStateDish
import com.egsdevelopment.grocerio.dish.usecases.dishes.ObserveCurrentDishes
import com.egsdevelopment.grocerio.dish.usecases.dishes.UnlockDish
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.state.composables.amountpicker.AmountPickerEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composables.amountpicker.AmountPickerModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.amountpicker.AmountPickerState
import com.egsdevelopment.grocerio.presentation.ui.state.composables.button.CopyButtonModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.amountselector.DishAmountSelectorEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.amountselector.DishAmountSelectorModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.amountselector.DishAmountSelectorState
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.list.DishesListEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.list.DishesListModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.list.DishesListState
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.overlay.DishListOverlayEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.overlay.DishListOverlayModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.screens.HomeScreenModel
import com.egsdevelopment.grocerio.presentation.ui.state.formatter.IngredientsClipboardFormatter
import com.egsdevelopment.grocerio.presentation.ui.state.mapper.dish.DishWithIngredientsDisplayModelMapper
import com.egsdevelopment.grocerio.presentation.ui.state.model.dish.DishWithIngredientsDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.model.ingredient.IngredientDisplayModel
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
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
    @ApplicationContext private val context: Context,
    private val dishWithIngredientsDisplayModelMapper: DishWithIngredientsDisplayModelMapper,
    private val ingredientsClipboardFormatter: IngredientsClipboardFormatter,
    private val getCurrentDishes: GetCurrentDishes,
    private val observeCurrentDishes: ObserveCurrentDishes,
    private val observeChangeSelectedStateDish: ObserveChangeSelectedStateDish,
    private val lockDish: LockDish,
    private val unlockDish: UnlockDish,
    private val fetchDishesFromDB: FetchDishesFromDB,
    private val generateDishes: GenerateDishes,
    private val getSelectedDishCount: GetSelectedDishCount
) : BaseViewModel<HomeScreenModel, HomeViewModel.Event>() {

    private var shouldShowLockedDishSnackbar = true

    init {
        fetchDBData()
        startObservingDishes()
    }

    private fun startObservingDishes() {
        runSuspended {
            observeChangeSelectedStateDish().collect(::onObserveUpdatedDish)
        }
        runSuspended {
            observeCurrentDishes().collect(::onObserveDishes)
        }
    }

    private fun sendSnackbarEvent(message: String, label: String?) {
        sendEvent(
            Event.Inform.Snackbar(
                message = message,
                label = label
            )
        )
    }

    private fun goGenerateDishes() {
        generateDishes(
            DishesGenerateOptions(
                amountOfDishes = getCurrentSetDishAmount()
            )
        )
    }

    private fun getCurrentSetDishAmount(): Int {
        val currentState = screenState.value
        return  if (currentState is ScreenState.Success) {
            currentState.model.dishListOverlayModel.dishAmountSelectorModel.amountPickerModel.state.amount
        } else 0
    }

    private fun onLockDish(dish: DishWithIngredientsDisplayModel) {
        viewModelScope.launch {
            lockDish(dish.dishId)
        }
        checkIfGenerateButtonShouldBeLocked()
    }

    private fun onObserveUpdatedDish(unit: Unit) {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            updateScreenState(
                ScreenState.Success(
                    currentState.model.copy(
                        dishListOverlayModel = currentState.model.dishListOverlayModel.copy(
                            dishAmountSelectorModel = currentState.model.dishListOverlayModel.dishAmountSelectorModel.copy(
                                amountPickerModel = currentState.model.dishListOverlayModel.dishAmountSelectorModel.amountPickerModel.copy(
                                    state = currentState.model.dishListOverlayModel.dishAmountSelectorModel.amountPickerModel.state.copy(
                                        amount = 0,
                                        isIncreaseButtonLocked = getSelectedDishCount() == currentState.model.dishesListModel.state.dishesList.size
                                    )
                                )
                            )
                        )
                    )
                )
            )
        }
    }

    private fun onObserveDishes(
        observedDishes: List<DishWithIngredients>
    ) {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            val mappedDishes = dishWithIngredientsDisplayModelMapper.map(observedDishes)
            updateScreenState(
                ScreenState.Success(
                    currentState.model.copy(
                        dishesListModel = currentState.model.dishesListModel.copy(
                            state = currentState.model.dishesListModel.state.copy(
                                dishesList = mappedDishes
                            )
                        ),
                        dishListOverlayModel = currentState.model.dishListOverlayModel.copy(
                            copyButtonModel = currentState.model.dishListOverlayModel.copyButtonModel.copy(
                                isEnabled = mappedDishes.isNotEmpty()
                            ),
                            dishAmountSelectorModel = currentState.model.dishListOverlayModel.dishAmountSelectorModel.copy(
                                amountPickerModel = currentState.model.dishListOverlayModel.dishAmountSelectorModel.amountPickerModel.copy(
                                    state = currentState.model.dishListOverlayModel.dishAmountSelectorModel.amountPickerModel.state.copy(
                                        amount = mappedDishes.size,
                                    )
                                )
                            )
                        )
                    )
                )
            )
        }
    }

    private fun onUnlockDish(dishId: Int) {
        shouldShowLockedDishSnackbar = true
        viewModelScope.launch {
            unlockDish(dishId)
        }
        checkIfGenerateButtonShouldBeLocked()
    }

    private fun increaseAmount() {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            val dishListOverlayModel = currentState.model.dishListOverlayModel
            val dishAmountSelectorModel = dishListOverlayModel.dishAmountSelectorModel
            val amountPickerModel = dishAmountSelectorModel.amountPickerModel
            val newAmountOfDishes = amountPickerModel.state.amount + 1
            updateScreenState(
                ScreenState.Success(
                    currentState.model.copy(
                        dishListOverlayModel = dishListOverlayModel.copy(
                            dishAmountSelectorModel = dishAmountSelectorModel.copy(
                                amountPickerModel = amountPickerModel.copy(
                                    state = amountPickerModel.state.copy(
                                        isIncreaseButtonLocked = getSelectedDishCount() == newAmountOfDishes,
                                        amount = newAmountOfDishes
                                    )
                                )
                            )
                        ),
                    )
                )
            )
            checkIfGenerateButtonShouldBeLocked()
        }
    }

    private fun checkIfGenerateButtonShouldBeLocked() {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            val lockedDishesSize = getCurrentDishes().filter { it.dish.isLocked }.size
            val dishListOverlayModel = currentState.model.dishListOverlayModel
            val dishAmountSelectorModel = dishListOverlayModel.dishAmountSelectorModel
            val currentAmountOfDishes = dishAmountSelectorModel.amountPickerModel.state.amount
            updateScreenState(
                ScreenState.Success(
                    currentState.model.copy(
                        dishListOverlayModel = dishListOverlayModel.copy(
                            dishAmountSelectorModel = dishAmountSelectorModel.copy(
                                state = dishAmountSelectorModel.state.copy(
                                    isGenerateButtonLocked = lockedDishesSize > 0 && lockedDishesSize == currentAmountOfDishes
                                )
                            ),
                        ),
                    )
                )
            )
        }
    }

    private fun decreaseAmount() {
        val currentState = screenState.value
        if (currentState is ScreenState.Success) {
            val dishListOverlayModel = currentState.model.dishListOverlayModel
            val dishAmountSelectorModel = dishListOverlayModel.dishAmountSelectorModel
            val currentAmountOfDishes = dishAmountSelectorModel.amountPickerModel.state.amount
            val amountPickerModel = dishAmountSelectorModel.amountPickerModel
            if (currentAmountOfDishes != 0) {
                val newAmountOfDishes = currentAmountOfDishes - 1
                val lockedDishesSize = getCurrentDishes().filter { it.dish.isLocked }.size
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
                            currentState.model.copy(
                                dishListOverlayModel = dishListOverlayModel.copy(
                                    dishAmountSelectorModel = dishAmountSelectorModel.copy(
                                        amountPickerModel = amountPickerModel.copy(
                                            state = amountPickerModel.state.copy(
                                                isIncreaseButtonLocked = getSelectedDishCount() == newAmountOfDishes,
                                                amount = newAmountOfDishes
                                            )
                                        )
                                    )
                                )
                            )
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
                    convertDishesWithIngredientsToListOfIngredients(currentState.model.dishesListModel.state.dishesList)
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
            fetchDishesFromDB()
                .onSuccess {
                    updateScreenState(
                        ScreenState.Success(
                            HomeScreenModel(
                                dishesListModel = DishesListModel(
                                    state = DishesListState(
                                        dishesList = emptyList()
                                    ),
                                    events = DishesListEvents(
                                        onLockDish = ::onLockDish,
                                        onUnlockDish = ::onUnlockDish
                                    )
                                ),
                                dishListOverlayModel = DishListOverlayModel(
                                    dishAmountSelectorModel = DishAmountSelectorModel(
                                        amountPickerModel = AmountPickerModel(
                                            state = AmountPickerState(
                                                isIncreaseButtonLocked = getSelectedDishCount() == 0,
                                                amount = 0
                                            ),
                                            events = AmountPickerEvents(
                                                onIncreaseAmount = ::increaseAmount,
                                                onDecreaseAmount = ::decreaseAmount
                                            )
                                        ), state = DishAmountSelectorState(
                                            isGenerateButtonLocked = false
                                        ), events = DishAmountSelectorEvents(
                                            onGenerateClick = ::goGenerateDishes
                                        )
                                    ),
                                    copyButtonModel = CopyButtonModel(
                                        isEnabled = false
                                    ),
                                    events = DishListOverlayEvents(
                                        copyDishes = ::copyDishes,
                                    )
                                )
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