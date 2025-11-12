package com.example.poked.data.external.dto

data class PokemonResultDto(
    val items: List<PokemonCardDto>,
    val total: Int,
    val limit: Int,
    val offset: Int
) {
    val hasPrev: Boolean get() = offset > 0
    val hasNext: Boolean get() = offset + limit < total
}

data class PokemonCardDto(
    val id: Int,
    val name: String,
    val imageUrl: String?
)
