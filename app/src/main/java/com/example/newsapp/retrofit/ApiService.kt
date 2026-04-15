package com.example.newsapp.retrofit

import retrofit2.http.GET

interface ApiService {

    // Define the end-points
    @GET("posts")
    suspend fun getPosts(): List<Post>
}
