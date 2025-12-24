package com.seu.pacote.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.seu.pacote.app.presentation.*
import com.seu.pacote.domain.usecase.GetMatchesUseCase
import com.seu.pacote.notifications.usecase.EnableNotificationUseCase
import com.seu.pacote.notifications.usecase.DisableNotificationUseCase

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Crie instâncias reais via DI; abaixo é um exemplo simplificado:
        val getMatches = GetMatchesUseCase(repository = /* forneça MatchRepository */)
        val enableNotif = EnableNotificationUseCase(this)
        val disableNotif = DisableNotificationUseCase(this)

        val factory = MainViewModelFactory(getMatches, enableNotif, disableNotif)

        setContent {
            val vm: MainViewModel = viewModel(factory = factory)
            val state by vm.uiState.collectAsState()

            LaunchedEffect(Unit) { vm.loadMatches() }

            MainScreen(
                state = state,
                onRefresh = { vm.loadMatches() },
                onToggleNotifications = { vm.toggleNotifications(it) }
            )
        }
    }
}
