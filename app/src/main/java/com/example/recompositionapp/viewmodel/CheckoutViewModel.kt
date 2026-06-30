package com.example.recompositionapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.recompositionapp.data.AppContainer
import com.example.recompositionapp.data.CheckoutRepository
import com.example.recompositionapp.model.Product

class CheckoutViewModel : ViewModel() {

    private val repository =
        AppContainer.checkoutRepository

    var product by mutableStateOf<Product?>(null)
        private set

    init {
        loadProduct()
    }

    private fun loadProduct() {
        product =
            repository.getCheckoutProduct()
    }
}