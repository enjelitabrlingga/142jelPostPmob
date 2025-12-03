package com.example.a142jelpostpmob

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("en/books")
    fun getPosts(): Call<List<BookResponse>>
}
