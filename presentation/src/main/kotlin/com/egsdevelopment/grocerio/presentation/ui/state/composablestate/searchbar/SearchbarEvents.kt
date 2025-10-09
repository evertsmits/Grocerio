package com.egsdevelopment.grocerio.presentation.ui.state.composablestate.searchbar

data class SearchbarEvents(
    val onSearch: (String) -> Unit,
    val onFocus: (Boolean) -> Unit
)
