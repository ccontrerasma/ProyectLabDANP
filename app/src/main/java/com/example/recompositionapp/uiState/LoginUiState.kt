package com.example.recompositionapp.uiState

sealed interface LoginUiState {

    object Idle : LoginUiState

    object Success : LoginUiState

    data class Error(
        val message: String
    ) : LoginUiState
}