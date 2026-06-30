package com.example.recompositionapp.data

object SessionManager {

    private var currentUser: String = ""

    fun login(email: String) {
        currentUser = email
    }

    fun getCurrentUser(): String {
        return currentUser
    }
}