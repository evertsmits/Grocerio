package com.egsdevelopment.grocerio.presentation.ui.composables.dish

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.dp
import com.egsdevelopment.grocerio.presentation.ui.composables.gradient.ListBottomGradient
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.composables.dish.list.DishesListModel
import com.egsdevelopment.grocerio.presentation.ui.util.statusBarHeight

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DishesList(
    modifier: Modifier = Modifier,
    model: DishesListModel
) {
    val state = model.state
    val events = model.events
    Box(modifier = modifier) {
        LazyColumn {
            item {
                Spacer(modifier = Modifier.height(statusBarHeight() + GrocerioTheme.dimensions.size_16))
            }
            items(state.dishesList.size) { index ->
                DishListItem(
                    modifier = Modifier
                        .animateItem(
                            placementSpec = spring(
                                dampingRatio = Spring.DampingRatioMediumBouncy
                            )
                        ),
                    onLockDish = {
                        events.onLockDish(it)
                    },
                    onUnlockDish = {
                        events.onUnlockDish(it.dishId)
                    },
                    model = state.dishesList[index]
                )
                Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_16))
            }
        }
        ListBottomGradient(GrocerioTheme.colors.dishListBottomGradient)
    }
}