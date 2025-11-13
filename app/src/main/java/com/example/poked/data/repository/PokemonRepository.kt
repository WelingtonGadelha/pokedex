package com.example.poked.data.repository

import com.example.poked.data.local.entity.IPokemonDao
import com.example.poked.data.local.entity.toDomain
import com.example.poked.data.local.entity.toEntity
import com.example.poked.model.entity.Pokemon
import com.example.poked.model.repository.IPokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PokemonRepository @Inject constructor(
    private val dao: IPokemonDao
) : IPokemonRepository {
    override fun listMyPokemons(): Flow<List<Pokemon>> =
        dao.getAll().map { list -> list.map { it.toDomain()} }

    override suspend fun insert(pokemon: Pokemon): Long =
        dao.insert(pokemon.toEntity())
}