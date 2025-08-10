package com.example.playlist.base.data.repo

import PlaylistItemResponse
import PlaylistResponse
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.liveData
import com.example.playlist.base.data.repo.domain.Resource
import com.example.playlist.base.network.RetrofitClient
import com.example.playlist.model.ErrorBody
import com.example.playlist.model.ErrorResponse
import com.example.playlist.utils.Const
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.Dispatchers
import okhttp3.Dispatcher
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Repository {

    private val apiService = RetrofitClient.create()

    fun getPlaylist(): LiveData<Resource<PlaylistResponse?>> = liveData(Dispatchers.IO) {
        val result = apiService.getPlaylist()
        emit(Resource.loading())
        if (result.isSuccessful) {
            emit(Resource.success(result.body()))
        } else {
            val jObjError = result.errorBody()?.string()
            val gson = Gson()
            val data = gson.fromJson(jObjError, ErrorResponse::class.java)
            emit(Resource.error(data.error?.message.toString()))
        }
    }

    fun getVideo(playlistId: String): LiveData<Resource<PlaylistItemResponse?>> =
        liveData(Dispatchers.IO) {
            emit(Resource.loading())
            val result = apiService.getVideo(playlistId = playlistId)
            if (result.isSuccessful) {
                emit(Resource.success(result.body()))
            } else {
                val jObjError = result.errorBody()?.string()?.let {
                    JSONObject(it)
                }
                emit(Resource.error(jObjError?.getJSONObject("error")?.getString("message")!!))
            }
        }

}
