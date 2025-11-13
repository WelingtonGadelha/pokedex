package com.example.poked.data.local.entity

import com.example.poked.model.entity.Pokemon

fun PokemonEntity.toDomain() = Pokemon(
    id,
    name,
    imageUrl,
    createdAt
)

fun Pokemon.toEntity() = PokemonEntity(
    id = id ?: 0,
    name = name,
    imageUrl = imageUrl,
    createdAt = createdAt
)