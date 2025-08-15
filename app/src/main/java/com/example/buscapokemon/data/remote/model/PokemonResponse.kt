package com.example.buscapokemon.data.remote.model

import com.google.gson.annotations.SerializedName

data class PokemonResponse(
    val name: String,
    val weight: Int,
    val height: Int,
    val sprites: Sprites
)

data class Sprites(
    @SerializedName ("back_default") val backDefault: String?,
    @SerializedName ("front_default") val frontDefault: String?,
    @SerializedName ("back_shiny") val backShiny: String?,
    @SerializedName ("front_shiny") val frontShiny: String?
)