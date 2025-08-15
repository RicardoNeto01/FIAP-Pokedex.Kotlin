package com.example.buscapokemon.presentation.Main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.buscapokemon.data.remote.api.RetrofitClient
import com.example.buscapokemon.data.repository.PokemonRepositoryImpl
import com.example.buscapokemon.domain.model.Pokemon
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val repository =
        PokemonRepositoryImpl(RetrofitClient.pokemonApi)
    // LiveData privado (mutável) - apenas ViewModel pode alterar
    private val _pokemon = MutableLiveData<Pokemon>()
    // LiveData público (imutável) - UI só pode observar
    val pokemon: LiveData<Pokemon> = _pokemon
    fun fetchPokemon(id: Int) {
        viewModelScope.launch {
            val pokemonsData = repository.getPokemon(id)
            _pokemon.value = pokemonsData
        }
    }
}