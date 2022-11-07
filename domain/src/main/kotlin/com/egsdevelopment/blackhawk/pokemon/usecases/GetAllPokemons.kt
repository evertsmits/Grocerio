package com.egsdevelopment.blackhawk.pokemon.usecases

import com.egsdevelopment.blackhawk.pokemon.models.Pokemon
import com.egsdevelopment.blackhawk.pokemon.repository.PokemonRepository
import javax.inject.Inject

class GetAllPokemons @Inject constructor(
    private val respository: PokemonRepository
) {

    suspend operator fun invoke(): Result<List<Pokemon>> {
        return respository.fetchAllPokemons()
    }
}