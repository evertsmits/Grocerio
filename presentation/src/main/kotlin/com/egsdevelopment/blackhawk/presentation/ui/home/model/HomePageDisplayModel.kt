package com.egsdevelopment.blackhawk.presentation.ui.home.model

data class HomePageDisplayModel(
    val list: List<PokemonDisplayModel>,
    val showSnackbarCallback: () -> Unit
)
