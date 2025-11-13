package com.example.poked.data.di

import android.content.Context
import androidx.room.Room
import com.example.poked.data.external.api.IPokeApiService
import com.example.poked.data.local.config.AppDatabase
import com.example.poked.data.local.entity.IPokemonDao
import com.example.poked.model.repository.IApiPokemonRepository
import com.example.poked.data.repository.ApiApiPokemonRepository
import com.example.poked.data.repository.PokemonRepository
import com.example.poked.model.repository.IPokemonRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Binds
import dagger.hilt.android.qualifiers.ApplicationContext
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class PokeApiRetrofit

private const val BASE_URL_API_POKE = "https://pokeapi.co/api/v2/"

@Module
@InstallIn(SingletonComponent::class)
object NavigatorModule {

    @Provides
    @Singleton
    fun provideMoshi(): Moshi =
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()

    @Provides
    @Singleton
    fun provideOkHttp(): OkHttpClient =
        OkHttpClient.Builder()
            .build()

    @Provides
    @Singleton
    @PokeApiRetrofit
    fun providePokeApiRetrofit(client: OkHttpClient, moshi: Moshi): Retrofit =
        Retrofit.Builder()
            .baseUrl(BASE_URL_API_POKE)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .client(client)
            .build()

    @Provides
    @Singleton
    fun providePokeService(@PokeApiRetrofit retrofit: Retrofit): IPokeApiService =
        retrofit.create(IPokeApiService::class.java)

    @Provides
    @Singleton
    fun providerDb(@ApplicationContext context: Context): AppDatabase =
        Room
            .databaseBuilder(context, AppDatabase::class.java, "pokedex.db")
            .build()

    @Provides
    fun providerPokemonDao(db: AppDatabase): IPokemonDao = db.pokemonDao()

}

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkBindsModule {
    @Binds
    @Singleton
    abstract fun binApiPokemonRepository(
        impl: ApiApiPokemonRepository
    ): IApiPokemonRepository

    @Binds
    @Singleton
    abstract fun binPokemonRepository(
        impl: PokemonRepository
    ): IPokemonRepository
}