package com.example.buscapokemon.data.remote.mapper

import com.example.buscapokemon.data.remote.model.PokemonResponse
import com.example.buscapokemon.domain.model.Pokemon

fun PokemonResponse.toDomain(): Pokemon {
    return Pokemon(
        name = name,
        weight = weight,
        height = height,
        imagesUrl = listOf(
            sprites.frontDefault?: "",
            sprites.backDefault?: "",
            sprites.frontShiny?: "",
            sprites.backShiny?: "")
    )
}