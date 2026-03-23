package com.example.socialmedia.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.socialmedia.domain.model.Post

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey val id: Int,
    val userId: Int,
    val username: String,
    val avatarUrl: String,
    val imageUrl: String,
    val caption: String,
    val likesCount: Int,
    val commentsCount: Int,
    val createdAt: String
)

fun PostEntity.toDomain() = Post(
    id, userId, username, avatarUrl,
    imageUrl, caption, likesCount, commentsCount, createdAt
)

fun Post.toEntity() = PostEntity(
    id, userId, username, avatarUrl,
    imageUrl, caption, likesCount, commentsCount, createdAt
)

