package com.example.fakestoreapp

import retrofit2.Call
import retrofit2.http.GET

interface FakeStoreApi {
    @GET("products")
    fun getProducts(): Call<List<Product>>
}