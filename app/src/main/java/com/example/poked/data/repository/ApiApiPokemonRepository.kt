package com.example.poked.data.repository

import com.example.poked.data.external.api.IPokeApiService
import com.example.poked.data.external.dto.PokemonCardDto
import com.example.poked.data.external.dto.PokemonResultDto
import com.example.poked.model.repository.IApiPokemonRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiApiPokemonRepository @Inject constructor(
    private val api: IPokeApiService
) : IApiPokemonRepository {
    override fun listCards(
        limit: Int,
        offset: Int
    ): Flow<PokemonResultDto> = flow {
        val page = withContext(Dispatchers.IO) { api.list(limit, offset) }

        val cards = withContext(Dispatchers.IO) {
            page.results.map { ref ->
                async {
                    val details = api.details(ref.name)
                    PokemonCardDto(
                        id = details.id,
                        name = details.name,
                        imageUrl = details.sprites.other?.officialArtwork?.frontDefault
                            ?: details.sprites.frontDefault
                    )
                }
            }.map { it.await() }
        }

        emit(PokemonResultDto(items = cards, total = page.count, limit = limit, offset = offset))
    }
}