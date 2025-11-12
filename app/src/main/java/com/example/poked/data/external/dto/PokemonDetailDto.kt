package com.example.poked.data.external.dto

import com.squareup.moshi.Json

data class PokemonDetailDto(
    val id: Int,
    val name: String,
    val sprites: SpritesDto
)

data class SpritesDto(
    @Json(name = "front_default") val frontDefault: String?,
    val other: OtherDto?
)

data class OtherDto(
    @Json(name = "official-artwork") val officialArtwork: OfficialArtworkDto?
)

data class OfficialArtworkDto(
    @Json(name = "front_default") val frontDefault: String?
)
