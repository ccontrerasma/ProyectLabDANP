package com.example.recompositionapp.data

object ProductLogger {

    fun logProductVisit(
        productName: String
    ) {

        println(
            "Usuario: ${
                SessionManager.getCurrentUser()
            } visitó: $productName"
        )
    }
}