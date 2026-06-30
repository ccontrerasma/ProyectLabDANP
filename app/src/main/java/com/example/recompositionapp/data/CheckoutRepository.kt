package com.example.recompositionapp.data

import com.example.recompositionapp.model.Product

object CheckoutRepository {

    fun getCheckoutProduct(): Product {

        return Product(
            1,
            "Laptop Gamer",
            3500.0,
            "Laptop Gamer Ryzen 7"
        )
    }
}