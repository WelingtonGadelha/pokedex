package com.example.poked.data.local.config

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.poked.data.local.entity.IPokemonDao
import com.example.poked.data.local.entity.PokemonEntity

@Database(entities = [PokemonEntity::class], version = 1)
abstract  class AppDatabase : RoomDatabase() {
    abstract fun pokemonDao(): IPokemonDao
}