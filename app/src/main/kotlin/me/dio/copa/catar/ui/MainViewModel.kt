package com.seu.pacote.app.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.seu.pacote.domain.model.Match
import com.seu.pacote.domain.usecase.GetMatchesUseCase
import com.seu.pacote.notifications.usecase.EnableNotificationUseCase
import com.seu.pacote.notifications.usecase.DisableNotificationUseCase

data class MainUiState(
    val isLoading: Boolean = false,
    val matches: List<Match> = emptyList(),
    val notificationsEnabled: Boolean = false,
    val error: String? = null
)

class MainViewModel(
    private val getMatchesUseCase: GetMatchesUseCase,
    private val enableNotificationUseCase: EnableNotificationUseCase,
    private val disableNotificationUseCase: DisableNotificationUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState(isLoading = true))
    val uiState: StateFlow<MainUiState> = _uiState

    fun loadMatches() {
        _uiState.value = _uiState.value.copy(isLoading = true, error = null)
        viewModelScope.launch {
            runCatching { getMatchesUseCase() }
                .onSuccess { list ->
                    _uiState.value = _uiState.value.copy(isLoading = false, matches = list)
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(isLoading = false, error = e.message)
                }
        }
    }

    fun toggleNotifications(enable: Boolean) {
        if (enable) {
            enableNotificationUseCase.execute()
        } else {
            disableNotificationUseCase.execute()
        }
        _uiState.value = _uiState.value.copy(notificationsEnabled = enable)
    }
}
