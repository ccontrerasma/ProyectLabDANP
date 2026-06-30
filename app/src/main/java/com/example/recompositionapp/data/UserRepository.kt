package com.example.recompositionapp.data

import com.example.recompositionapp.model.User

object UserRepository {

    private var user: User? = null

    fun saveUser(user: User) {
        this.user = user
    }

    fun getUser(): User? {
        return user
    }
}