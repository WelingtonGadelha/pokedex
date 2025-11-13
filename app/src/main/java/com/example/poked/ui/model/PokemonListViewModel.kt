package com.example.poked.ui.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.poked.data.external.dto.PokemonResultDto
import com.example.poked.model.entity.Pokemon
import com.example.poked.model.repository.IApiPokemonRepository
import com.example.poked.model.repository.IPokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    private val apiPokemonRepository: IApiPokemonRepository,
    private val pokemonRepository: IPokemonRepository
) : ViewModel() {
    private val paging = MutableStateFlow(PagingParams(limit = 200, offset = 0))

    private val page: Flow<PokemonResultDto> = paging
        .flatMapLatest { p ->
            apiPokemonRepository.listCards(p.limit, p.offset)
        }

    private val myPokemonsFlow: Flow<List<Pokemon>> =
        pokemonRepository.listMyPokemons()
            .catch { emit(emptyList()) }


    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<PokemonViewModelUiState> =
        combine(page, myPokemonsFlow) { page, myPokemons ->
            PokemonViewModelUiState.Success(
                page = page,
                myPokemons = myPokemons
            ) as PokemonViewModelUiState
        }
            .catch { emit(PokemonViewModelUiState.Error(it) as PokemonViewModelUiState) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = PokemonViewModelUiState.Loading
            )


//    @OptIn(ExperimentalCoroutinesApi::class)
//    val uiState: StateFlow<PokemonViewModelUiState> = paging
//        .flatMapLatest{ p ->
//            pokemonRepository.listCards(p.limit, p.offset)
//                .map<PokemonResultDto, PokemonViewModelUiState> { PokemonViewModelUiState.Success(it) }
//        }
//        .catch { emit(PokemonViewModelUiState.Error(it) as PokemonViewModelUiState) }
//        .stateIn(
//            scope = viewModelScope,
//            started = SharingStarted.WhileSubscribed(5_000),
//            initialValue = PokemonViewModelUiState.Loading
//        )

    fun next() {
        val cur = paging.value
        paging.value = cur.copy(offset = cur.offset + cur.limit)
    }

    fun prev() {
        val cur = paging.value
        paging.value = cur.copy(offset = (cur.offset - cur.limit).coerceAtLeast(0))
    }
}

private data class PagingParams(val limit: Int, val offset: Int)

sealed interface PokemonViewModelUiState {
    object Loading : PokemonViewModelUiState
    data class Error(val throwable: Throwable) : PokemonViewModelUiState
    data class Success(val page: PokemonResultDto, val myPokemons: List<Pokemon>) :
        PokemonViewModelUiState
}