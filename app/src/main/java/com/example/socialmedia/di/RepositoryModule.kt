package com.example.socialmedia.di

import com.example.socialmedia.data.repository.AuthRepository
import com.example.socialmedia.data.repository.AuthRepositoryImpl
import com.example.socialmedia.data.repository.FeedRepository
import com.example.socialmedia.data.repository.FeedRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindFeedRepository(impl: FeedRepositoryImpl): FeedRepository

    @Binds @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository
}