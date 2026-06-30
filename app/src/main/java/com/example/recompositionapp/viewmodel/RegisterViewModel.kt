package com.example.recompositionapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recompositionapp.data.RegisterRepository
import kotlinx.coroutines.launch

class RegisterViewModel : ViewModel() {

    var mensaje by mutableStateOf("")
        private set

    var registrado by mutableStateOf(false)
        private set

    fun register(
        nombre: String,
        correo: String,
        password: String
    ) {

        viewModelScope.launch {

            registrado =
                RegisterRepository.register(
                    nombre,
                    correo,
                    password
                )

            mensaje =
                if (registrado)
                    "Usuario registrado correctamente"
                else
                    "Error al registrar"

        }
    }
}