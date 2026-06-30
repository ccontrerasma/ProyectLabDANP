package com.example.recompositionapp.data.remote

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL =
        "https://gdxovpfnosgwubdigoku.supabase.co/rest/v1/"

    private const val API_KEY =
        "sb_publishable_hbxYVd5_YfHsugW3ZLct5g_fUYH_dra"

    private val client = OkHttpClient.Builder()
        .addInterceptor(
            Interceptor { chain ->

                val request = chain.request()
                    .newBuilder()
                    .addHeader("apikey", API_KEY)
                    .addHeader("Authorization", "Bearer $API_KEY")
                    .build()

                chain.proceed(request)
            }
        )
        .build()

    val api: FakeStoreApi by lazy {

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(FakeStoreApi::class.java)
    }

    val userApi: UserApi by lazy {

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(UserApi::class.java)

    }
}