package com.example.playlist.base.data.repo

import PlaylistItemResponse
import PlaylistResponse
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.playlist.base.network.RetrofitClient
import com.example.playlist.utils.Const
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Repository {

    private val apiService = RetrofitClient.create()

    fun getPlaylist(): LiveData<PlaylistResponse> {
        val data = MutableLiveData<PlaylistResponse>()
        apiService.getPlaylist(Const.PART, Const.MAX_RESULT, Const.CHANNEL_ID, Const.API_KEY)
            .enqueue(object : Callback<PlaylistResponse> {
                override fun onResponse(
                    call: Call<PlaylistResponse>,
                    response: Response<PlaylistResponse>
                ) {
                    if (response.isSuccessful) {
                        data.value = response.body()
                    }
                }

                override fun onFailure(call: Call<PlaylistResponse>, t: Throwable) {
                }
            })
        return data
    }

    fun getVideo(playlistId: String): LiveData<PlaylistItemResponse> {
        val data = MutableLiveData<PlaylistItemResponse>()
        apiService.getVideo(
            playlistId = playlistId
        ).enqueue(object : Callback<PlaylistItemResponse> {
            override fun onResponse(
                call: Call<PlaylistItemResponse>,
                response: Response<PlaylistItemResponse>
            ) {
                if (response.isSuccessful) {
                    data.value = response.body()
                }
            }

            override fun onFailure(call: Call<PlaylistItemResponse>, t: Throwable) {

            }

        })
        return data
    }
}
