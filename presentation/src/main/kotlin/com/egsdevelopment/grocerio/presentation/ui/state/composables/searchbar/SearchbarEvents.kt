package com.egsdevelopment.grocerio.presentation.ui.state.composables.searchbar

data class SearchbarEvents(
    val onSearch: (String) -> Unit,
    val onFocus: (Boolean) -> Unit
)
