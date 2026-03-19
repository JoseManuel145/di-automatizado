package com.alilopez.kt_demohilt.features.pokemons.domain.repositories

import com.alilopez.kt_demohilt.features.pokemons.domain.entities.Pokemon


interface PokemonsRepository {
        suspend fun getPokemons(): List<Pokemon>
}