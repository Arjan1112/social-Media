package com.example.socialmedia.data.repository

import com.example.socialmedia.data.local.PostDao
import com.example.socialmedia.data.local.entity.toDomain
import com.example.socialmedia.data.local.entity.toEntity
import com.example.socialmedia.data.remote.ApiService
import com.example.socialmedia.domain.model.Post
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

interface FeedRepository {
    fun getPosts(): Flow<List<Post>>
    suspend fun refreshPosts()
    suspend fun getPostById(id: Int): Post?
}

class FeedRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val dao: PostDao
) : FeedRepository {

    override fun getPosts(): Flow<List<Post>> =
        dao.getAllPosts().map { list -> list.map { it.toDomain() } }

    override suspend fun refreshPosts() {
        val remote = api.getPosts().map { it.toDomain().toEntity() }
        dao.clearAll()
        dao.upsertPosts(remote)
    }

    override suspend fun getPostById(id: Int): Post? =
        dao.getPostById(id)?.toDomain()
}