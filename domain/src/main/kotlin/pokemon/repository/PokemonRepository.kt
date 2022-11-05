package pokemon.repository

import pokemon.models.Pokemon

interface PokemonRepository {

    suspend fun fetchAllPokemons(): Result<List<Pokemon>>
}