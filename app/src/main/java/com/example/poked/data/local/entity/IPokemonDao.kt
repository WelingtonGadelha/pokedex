package com.example.poked.data.local.entity

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface IPokemonDao {
    @Query("SELECT * FROM PokemonEntity ORDER BY createdAt DESC")
    fun getAll(): Flow<List<PokemonEntity>>

    @Query("SELECT * FROM POKEMONENTITY WHERE id = :id")
    fun getById(id: Long): PokemonEntity?

    @Insert
    suspend fun insert(pokemon: PokemonEntity) : Long
}