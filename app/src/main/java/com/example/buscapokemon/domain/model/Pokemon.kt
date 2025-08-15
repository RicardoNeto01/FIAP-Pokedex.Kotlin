package com.example.buscapokemon.domain.model

data class Pokemon(
    val name: String,
    val weight: Int,
    val height: Int,
    val imagesUrl: List<String>
)