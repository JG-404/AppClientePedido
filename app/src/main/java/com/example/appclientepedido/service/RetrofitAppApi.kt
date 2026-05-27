package com.example.appclientepedido.service

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitAppApi {
    private const val BASE_URL = "https://api.mockfly.dev/mocks/af245dac-f945-4156-afb7-dc30641c895e/"

    val apiService: IService by lazy{
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(IService::class.java)
    }
}