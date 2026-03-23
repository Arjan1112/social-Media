package com.example.socialmedia.data.repository

import android.content.Context
import com.example.socialmedia.data.remote.ApiService
import com.example.socialmedia.data.remote.LoginRequest
import com.example.socialmedia.data.remote.LoginResponse
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<LoginResponse>
    fun isLoggedIn(): Boolean
    fun logout()
}

class AuthRepositoryImpl @Inject constructor(
    private val api: ApiService,
    @ApplicationContext private val context: Context
) : AuthRepository {

    private val prefs = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)

    override suspend fun login(email: String, password: String): Result<LoginResponse> =
        runCatching {
            val response = api.login(LoginRequest(email, password))
            prefs.edit().putString("token", response.token).apply()
            response
        }

    override fun isLoggedIn(): Boolean = prefs.getString("token", null) != null

    override fun logout() = prefs.edit().remove("token").apply()
}