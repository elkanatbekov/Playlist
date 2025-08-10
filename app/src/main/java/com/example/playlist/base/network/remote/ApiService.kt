package com.example.playlist.base.network.remote

import PlaylistItemResponse
import PlaylistResponse
import com.example.playlist.BuildConfig
import com.example.playlist.utils.Const
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("playlists")
    suspend fun getPlaylist(
        @Query("part") part: String = Const.PART,
        @Query("maxResults") maxResults: Int = Const.MAX_RESULT,
        @Query("channelId") channelId: String = Const.CHANNEL_ID,
        @Query("key") apiKey: String = BuildConfig.API_KEY
    ): Response<PlaylistResponse>

    @GET("playlistItems")
    suspend fun getVideo(
        @Query("part") part: String = "snippet",
        @Query("maxResults") maxResults: Int = Const.MAX_RESULT,
        @Query("playlistId") playlistId: String,
        @Query("key") apiKey: String = BuildConfig.API_KEY
    ): Response<PlaylistItemResponse>


}