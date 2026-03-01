package com.example.woof.retrofit

import com.example.woof.model.ResponseUser
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @GET("users")
    fun getUsers(): Call<List<ResponseUser>>
}
