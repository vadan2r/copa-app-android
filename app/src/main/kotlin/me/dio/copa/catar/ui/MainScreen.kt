package com.seu.pacote.app.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.seu.pacote.domain.model.Match

@Composable
fun MainScreen(
    state: MainUiState,
    onRefresh: () -> Unit,
    onToggleNotifications: (Boolean) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Copa 2022") },
                actions = {
                    Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                        Text("Notificações")
                        Switch(
                            checked = state.notificationsEnabled,
                            onCheckedChange = onToggleNotifications
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when {
                state.isLoading -> CircularProgressIndicator(Modifier.padding(16.dp))
                state.error != null -> Text("Erro: ${state.error}", color = MaterialTheme.colorScheme.error)
                else -> MatchesList(state.matches, onRefresh)
            }
        }
    }
}

@Composable
private fun MatchesList(matches: List<Match>, onRefresh: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Button(onClick = onRefresh, Modifier.padding(16.dp)) {
            Text("Atualizar partidas")
        }
        LazyColumn(Modifier.fillMaxSize()) {
            items(matches) { match ->
                MatchItem(match)
            }
        }
    }
}

@Composable
private fun MatchItem(match: Match) {
    Card(Modifier.padding(8.dp).fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text("${match.homeTeam} vs ${match.awayTeam}")
            Text("Data: ${match.date}")
            Text("Local: ${match.venue}")
        }
    }
}
