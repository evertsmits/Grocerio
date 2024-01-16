package com.egsdevelopment.grocerio.presentation.ui.composables.searchbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.composables.searchbar.SearchbarEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composables.searchbar.SearchbarModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.searchbar.SearchbarState

@Composable
fun Searchbar(
    modifier: Modifier = Modifier,
    isFocussed: Boolean,
    model: SearchbarModel
) {
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    if (!isFocussed) {
        focusManager.clearFocus()
    }
    Column(
        modifier = modifier
            .background(
                shape = RoundedCornerShape(GrocerioTheme.dimensions.size_16),
                color = model.state.backgroundColor
            )
            .clip(RoundedCornerShape(GrocerioTheme.dimensions.size_16))
            .fillMaxWidth()
            .height(GrocerioTheme.dimensions.size_64)
            .padding(
                all = GrocerioTheme.dimensions.size_12
            ),
        verticalArrangement = Arrangement.Center
    ) {
        BasicTextField(
            modifier = Modifier
                .onFocusChanged { focusState ->
                    model.events.onFocus(focusState.isFocused)
                }
                .focusRequester(focusRequester = focusRequester)
                .background(Color.Transparent)
                .fillMaxWidth(),
            textStyle = model.state.textStyle.copy(color = GrocerioTheme.colors.searchbarInput),
            value = model.state.query,
            onValueChange = model.events.onSearch,
            cursorBrush = SolidColor(GrocerioTheme.colors.searchbarInput),
            enabled = true,
            decorationBox = { innerTextField ->
                if (model.state.query.isEmpty() && !isFocussed) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            style = model.state.textStyle,
                            color = model.state.textColor,
                            text = "Zoek een gerecht..."
                        )
                    }
                }
                innerTextField()
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Search
            ),
        )
    }
}

@Preview
@Composable
fun SearchbarPreview() {
    var query by remember {
        mutableStateOf("")
    }
    var isFocussed by remember {
        mutableStateOf(false)
    }
    val model = SearchbarModel(
        state = SearchbarState(
            query = query,
            backgroundColor = if (isFocussed) GrocerioTheme.colors.searchBarBackgroundFocussed else GrocerioTheme.colors.searchBarBackgroundUnfocussed,
            textStyle = GrocerioTheme.typography.h1,
            textColor = GrocerioTheme.colors.searchbarInput
        ),
        events = SearchbarEvents(
            onSearch = { newQuery ->
                query = newQuery
            },
            onFocus = { focusState ->
                isFocussed = focusState
            }
        )
    )
    Searchbar(
        isFocussed = isFocussed,
        model = model
    )
}