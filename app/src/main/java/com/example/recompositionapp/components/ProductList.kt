package com.example.recompositionapp.components

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.example.recompositionapp.model.Product

@Composable
fun ProductList(
    productos: List<Product>
) {

    Column {

        productos.forEach { producto ->

            ProductCard(
                product = producto
            )
        }
    }
}