package com.example.buscapokemon.domain.repository

import com.example.buscapokemon.domain.model.Pokemon

interface PokemonRepository {
    suspend fun getPokemon(number: Int): Pokemon
}