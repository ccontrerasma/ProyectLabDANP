package com.example.recompositionapp.data.remote

import com.example.recompositionapp.model.UserApi
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Query

interface UserApi {

    @Headers(
        "Content-Type: application/json",
        "Prefer: return=representation"
    )
    @POST("users")
    suspend fun register(
        @Body user: UserApi
    ): List<UserApi>

    @GET("users")
    suspend fun login(

        @Query("correo") correo: String,
        @Query("password") password: String

    ): List<UserApi>

}