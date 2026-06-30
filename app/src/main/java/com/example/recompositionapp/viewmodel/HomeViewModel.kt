package com.example.recompositionapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recompositionapp.data.AppContainer
import com.example.recompositionapp.model.Product
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val repository =
        AppContainer.productRepository

    var products by mutableStateOf(
        emptyList<Product>()
    )
        private set

    private var allProducts =
        emptyList<Product>()

    var isLoading by mutableStateOf(false)
        private set

    var searchText by mutableStateOf("")
        private set

    init {
        loadProducts()
    }

    fun loadProducts() {

        viewModelScope.launch {
            isLoading = true

            try {
                allProducts =
                    repository.getProducts()

                products =
                    allProducts

            } catch (e: Exception) {
                products = emptyList()

            } finally {
                isLoading = false
            }
        }
    }

    fun onSearchChange(text: String) {

        searchText = text

        products =
            allProducts.filter {

                it.nombre.contains(
                    text,
                    ignoreCase = true
                )
            }
    }
}