package com.example.recompositionapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.recompositionapp.data.AppContainer
import com.example.recompositionapp.data.UserRepository
import com.example.recompositionapp.model.User

class ProfileViewModel : ViewModel() {

    private val repository =
        AppContainer.userRepository

    var user by mutableStateOf<User?>(null)
        private set

    init {
        loadUser()
    }

    private fun loadUser() {
        user = repository.getUser()
    }
}