package com.example.poked.data.external.dto

data class PokemonListDto(
    val count: Int,
    val next: String?,
    val previus: String?,
    val results: List<PokemonDto>
)

data class PokemonDto(
    val name: String,
    val url: String
)

