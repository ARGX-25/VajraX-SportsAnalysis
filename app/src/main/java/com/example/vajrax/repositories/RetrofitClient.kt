package com.example.vajrax.repositories

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    val api: VajraXApi by lazy {
        Retrofit.Builder()
            .baseUrl(NetworkConfig.getBaseUrl())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(VajraXApi::class.java)
    }
}