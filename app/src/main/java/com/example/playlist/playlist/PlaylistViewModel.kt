package com.example.playlist.playlist

import PlaylistItemResponse
import PlaylistResponse
import androidx.lifecycle.LiveData
import com.example.playlist.base.BaseViewModel
import com.example.playlist.base.data.repo.Repository
import com.example.playlist.base.data.repo.domain.Resource

class PlaylistViewModel : BaseViewModel() {

    private val repo = Repository()

    val playlist: LiveData<Resource<PlaylistResponse?>> = repo.getPlaylist()

    fun getVideo(playlistId: String): LiveData<Resource<PlaylistItemResponse?>> =
        repo.getVideo(playlistId)
}