package com.example.socialmedia.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.socialmedia.data.local.entity.PostEntity

@Database(entities = [PostEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun postDao(): PostDao
}