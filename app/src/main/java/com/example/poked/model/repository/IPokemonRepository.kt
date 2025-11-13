package com.example.poked.model.repository

import com.example.poked.model.entity.Pokemon
import kotlinx.coroutines.flow.Flow

interface IPokemonRepository {
    fun listMyPokemons(): Flow<List<Pokemon>>

    suspend fun insert(pokemon: Pokemon): Long
}