package com.example.recompositionapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recompositionapp.data.AppContainer
import com.example.recompositionapp.uiState.LoginUiState
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val repository =
        AppContainer.authRepository

    var email by mutableStateOf("")
    var password by mutableStateOf("")

    var uiState by mutableStateOf<LoginUiState>(
        LoginUiState.Idle
    )
        private set

    var loginCorrecto by mutableStateOf(false)
        private set

    fun login() {

        viewModelScope.launch {

            loginCorrecto =
                repository.login(
                    email,
                    password
                )

            uiState =
                if (loginCorrecto) {
                    LoginUiState.Success
                } else {
                    LoginUiState.Error(
                        "Credenciales incorrectas"
                    )
                }
        }
    }
}