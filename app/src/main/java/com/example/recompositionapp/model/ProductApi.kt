package com.example.recompositionapp.model

data class ProductApi(

    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val image: String,
    val category: String
)