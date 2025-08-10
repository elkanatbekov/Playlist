package com.example.playlist.base.data.repo.local.room

import PlaylistEntity
import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [PlaylistEntity::class], version = 1)
abstract class AppDataBase : RoomDatabase() {
    abstract fun dao(): Dao
}