package com.example.poked.model.repository

import com.example.poked.data.external.dto.PokemonResultDto
import kotlinx.coroutines.flow.Flow

interface IPokemonRepository {
    fun listCards(limit: Int, offset: Int): Flow<PokemonResultDto>
}