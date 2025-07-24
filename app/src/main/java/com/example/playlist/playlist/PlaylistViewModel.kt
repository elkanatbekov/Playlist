package com.example.playlist.playlist

import PlaylistItemResponse
import PlaylistResponse
import androidx.lifecycle.LiveData
import com.example.playlist.base.BaseViewModel
import com.example.playlist.base.data.repo.Repository

class PlaylistViewModel : BaseViewModel() {

    private val repo = Repository()

    fun getPlaylist(): LiveData<PlaylistResponse> {
        return repo.getPlaylist()
    }

    fun getVideo(playlistId: String): LiveData<PlaylistItemResponse> {
        return repo.getVideo(playlistId)
    }
}