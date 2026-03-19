package com.alilopez.kt_demohilt.features.pokemons.data.datasources.remote.mapper

import com.alilopez.kt_demohilt.features.pokemons.data.datasources.remote.models.PokemonDto
import com.alilopez.kt_demohilt.features.pokemons.domain.entities.Pokemon


fun PokemonDto.toDomain(): Pokemon {
    return Pokemon(
        name = name,
        url = url
    )
}