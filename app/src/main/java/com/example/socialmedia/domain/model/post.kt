package com.example.socialmedia.domain.model

data class Post(
    val id: Int,
    val userId: Int,
    val username: String,
    val avatarUrl: String,
    val imageUrl: String,
    val caption: String,
    val likesCount: Int,
    val commentsCount: Int,
    val createdAt: String
)