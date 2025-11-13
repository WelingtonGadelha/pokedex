package com.example.poked.ui.model

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.poked.data.external.dto.PokemonCardDto

@Composable
fun PokemonListScreen(
    modifier: Modifier = Modifier,
    viewModel: PokemonListViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(bottomBar = {
        if (state is PokemonViewModelUiState.Success){
            val page = (state as PokemonViewModelUiState.Success).page
            BottomAppBar {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = { viewModel.prev() },
                        enabled = page.hasPrev
                    ) { Text("Anterior") }

                    Text(
                        text = "Exibindo ${page.offset + 1}–${(page.offset + page.items.size)} / ${page.total}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Button(
                        onClick = { viewModel.next() },
                        enabled = page.hasNext
                    ) { Text("Próximo") }
                }
            }
        }
    }) { inner ->
        Box(
            modifier = modifier.fillMaxSize().padding(inner)) {
            when (state) {
                is PokemonViewModelUiState.Error -> {
                    val msg = (state as PokemonViewModelUiState.Error).throwable.message ?: "Erro ao carregar"
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Falha: $msg")
                    }
                }
                PokemonViewModelUiState.Loading -> {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                }
                is PokemonViewModelUiState.Success -> {
                    val page = (state as PokemonViewModelUiState.Success).page
                    val myPokemons = (state as PokemonViewModelUiState.Success).myPokemons

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if(myPokemons.isNotEmpty()){
                            items(myPokemons) { p ->
                                Text(p.name)
                            }
                        } else {
                            item {
                                Text("Não possui dados")
                            }
                        }

                        items(page.items) { card ->
                            PokemonCardItem(
                                card = card,
                                onClick = {viewModel.Insert(card)})
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PokemonCardItem(card: PokemonCardDto, onClick: () -> Unit) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .heightIn(min = 80.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = card.imageUrl,
                contentDescription = "Imagem de ${card.name}",
                modifier = Modifier
                    .size(72.dp)
                    .clip(MaterialTheme.shapes.large)
            )

            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    text = "#${card.id}  ${card.name.replaceFirstChar { it.uppercase() }}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Toque para ver detalhes",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = { onClick() }) {
                Icon(Icons.Default.ArrowForward, contentDescription = null)
            }
        }
    }
}