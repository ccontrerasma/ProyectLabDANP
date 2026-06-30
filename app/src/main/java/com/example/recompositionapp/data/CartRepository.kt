package com.example.recompositionapp.data

import com.example.recompositionapp.model.Product

object CartRepository {

    fun getCartProducts(): List<Product> {

        return listOf(
            Product(
                1,
                "Laptop",
                3500.0,
                "Ryzen 7"
            ),
            Product(
                2,
                "Mouse",
                120.0,
                "Logitech"
            )
        )
    }
}