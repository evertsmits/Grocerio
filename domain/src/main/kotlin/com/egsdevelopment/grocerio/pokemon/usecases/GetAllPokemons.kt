package com.egsdevelopment.grocerio.pokemon.usecases

import com.egsdevelopment.grocerio.pokemon.models.Pokemon
import com.egsdevelopment.grocerio.pokemon.repository.PokemonRepository
import javax.inject.Inject

class GetAllPokemons @Inject constructor(
    private val repository: PokemonRepository
) {

    suspend operator fun invoke(): Result<List<Pokemon>> {
        return repository.fetchAllPokemons()
    }
}