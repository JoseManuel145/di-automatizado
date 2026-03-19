package com.alilopez.kt_demohilt.features.pokemons.domain.usescases

import com.alilopez.kt_demohilt.features.pokemons.domain.entities.Pokemon
import com.alilopez.kt_demohilt.features.pokemons.domain.repositories.PokemonsRepository
import javax.inject.Inject

class GetPokemonsUseCase @Inject constructor(
        private val repository: PokemonsRepository
    ) {

        suspend operator fun invoke(): Result<List<Pokemon>> {
            return try {
                val pokemons = repository.getPokemons()

                val filteredPosts = pokemons.filter { it.name.isNotBlank() }

                if (filteredPosts.isEmpty()) {
                    Result.failure(Exception("No se encontraron pokemons válidos"))
                } else {
                    Result.success(filteredPosts)
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }