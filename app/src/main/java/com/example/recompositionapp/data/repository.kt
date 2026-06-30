package com.example.recompositionapp.data

import com.example.recompositionapp.data.remote.RetrofitClient
import com.example.recompositionapp.model.Product

object ProductRepository {

    suspend fun getProducts(): List<Product> {

        return RetrofitClient.api.getProducts().map {

            Product(
                id = it.id,
                nombre = it.title,
                precio = it.price,
                descripcion = it.description
            )
        }
    }
}