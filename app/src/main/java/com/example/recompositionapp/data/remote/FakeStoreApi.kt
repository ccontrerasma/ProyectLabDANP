package com.example.recompositionapp.data.remote

import com.example.recompositionapp.model.ProductApi
import retrofit2.http.GET

interface FakeStoreApi {

    @GET("products")
    suspend fun getProducts(): List<ProductApi>

}