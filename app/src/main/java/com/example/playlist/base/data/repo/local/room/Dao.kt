package com.example.playlist.base.data.repo.local.room


import PlaylistEntity
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface Dao {

    @Insert
    fun insert(playlist: PlaylistEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(playlists: List<PlaylistEntity>)

    @Query("SELECT * FROM playlists")
    suspend fun getPlaylist(): List<PlaylistEntity>

}