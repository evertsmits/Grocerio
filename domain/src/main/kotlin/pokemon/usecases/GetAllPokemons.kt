package pokemon.usecases

import pokemon.models.Pokemon
import pokemon.repository.PokemonRepository
import javax.inject.Inject

class GetAllPokemons @Inject constructor(
    private val respository: PokemonRepository
) {

    suspend operator fun invoke(): Result<List<Pokemon>> {
        return respository.fetchAllPokemons()
    }
}