package com.example.recompositionapp.data

import com.example.recompositionapp.data.remote.RetrofitClient
import com.example.recompositionapp.model.UserApi

object RegisterRepository {

    suspend fun register(
        nombre: String,
        correo: String,
        password: String
    ): Boolean {

        return try {

            val user = UserApi(
                nombre = nombre,
                correo = correo,
                password = password
            )

            RetrofitClient.userApi.register(user)

            true

        } catch (e: Exception) {

            false

        }

    }

}