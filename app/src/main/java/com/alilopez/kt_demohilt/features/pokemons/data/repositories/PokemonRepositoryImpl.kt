package com.alilopez.kt_demohilt.features.pokemons.data.repositories

import android.util.Log
import com.alilopez.kt_demohilt.features.pokemons.data.datasources.remote.api.PokemonApi
import com.alilopez.kt_demohilt.features.pokemons.data.datasources.remote.mapper.toDomain
import com.alilopez.kt_demohilt.features.pokemons.domain.entities.Pokemon
import com.alilopez.kt_demohilt.features.pokemons.domain.repositories.PokemonsRepository
import javax.inject.Inject


class PokemonRepositoryImpl @Inject constructor(
        private val api: PokemonApi
) : PokemonsRepository {

    override suspend fun getPokemons(): List<Pokemon> {
        val response = api.getPokemons()
        Log.d("Pokemons",response.toString())
        return response.results.map { it.toDomain() }
    }
}