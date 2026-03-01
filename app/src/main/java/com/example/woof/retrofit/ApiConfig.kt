package com.example.woof.retrofit

import retrofit2.Retrofit

import retrofit2.converter.gson.GsonConverterFactory

object ApiRequest {
    private var apiService: ApiService? = null

    fun getApiService(): ApiService {
        if (apiService == null) {
            val retrofit = Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            apiService = retrofit.create(ApiService::class.java)
        }

        return apiService!!
    }
}