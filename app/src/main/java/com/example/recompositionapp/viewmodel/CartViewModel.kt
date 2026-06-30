package com.example.recompositionapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.recompositionapp.data.AppContainer
import com.example.recompositionapp.data.CartRepository
import com.example.recompositionapp.model.Product

class CartViewModel : ViewModel() {

    private val repository =
        AppContainer.cartRepository

    var cartProducts by mutableStateOf(
        emptyList<Product>()
    )
        private set

    init {
        loadCart()
    }

    private fun loadCart() {
        cartProducts =
            repository.getCartProducts()
    }
}