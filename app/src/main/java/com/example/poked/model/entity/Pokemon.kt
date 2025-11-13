package com.example.poked.model.entity

data class Pokemon(
    val id: Long? = null,
    val name: String,
    val imageUrl: String,
    val createdAt: Long = System.currentTimeMillis()
)
