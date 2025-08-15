package com.example.buscapokemon.data.repository

import com.example.buscapokemon.data.remote.api.PokemonAPI
import com.example.buscapokemon.data.remote.mapper.toDomain
import com.example.buscapokemon.domain.model.Pokemon
import com.example.buscapokemon.domain.repository.PokemonRepository

class PokemonRepositoryImpl(
    private val api: PokemonAPI
): PokemonRepository {

    override suspend fun getPokemon(id: Int): Pokemon {
        val response = api.getPokemon(id)
        return response.toDomain()
    }
}