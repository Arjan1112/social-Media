package com.example.socialmedia.data.remote

import com.example.socialmedia.data.remote.dto.PostDto
import retrofit2.http.*

data class LoginRequest(val email: String, val password: String)
data class LoginResponse(val token: String, val userId: Int)

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<PostDto>

    @GET("posts/{id}")
    suspend fun getPostById(@Path("id") id: Int): PostDto

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}