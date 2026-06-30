package com.example.recompositionapp.data

import com.example.recompositionapp.data.remote.RetrofitClient

object AuthRepository {

    suspend fun login(
        email: String,
        password: String
    ): Boolean {

        return try {

            val usuarios =
                RetrofitClient.userApi.login(
                    correo = "eq.$email",
                    password = "eq.$password"
                )

            val correcto = usuarios.isNotEmpty()

            if (correcto) {
                SessionManager.login(email)
            }

            correcto

        } catch (e: Exception) {

            false

        }
    }
}
