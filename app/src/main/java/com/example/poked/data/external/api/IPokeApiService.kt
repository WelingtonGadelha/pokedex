package com.example.poked.data.external.api

import com.example.poked.data.external.dto.PokemonDetailDto
import com.example.poked.data.external.dto.PokemonListDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface IPokeApiService {
    @GET("pokemon")
    suspend fun list(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): PokemonListDto

    @GET("pokemon/{idOrName}")
    suspend fun details(
        @Path("idOrName") idOrName: String
    ): PokemonDetailDto
}