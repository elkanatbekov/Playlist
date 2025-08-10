package com.example.playlist.playlist

import PlaylistEntity
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.example.playlist.App
import com.example.playlist.R
import com.example.playlist.base.BaseFragment
import com.example.playlist.base.data.repo.domain.Resource
import com.example.playlist.databinding.FragmentPlaylistBinding
import com.example.playlist.mappers.toEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PlaylistFragment : BaseFragment<FragmentPlaylistBinding, PlaylistViewModel>() {

    private val adapter = PlaylistAdapter { playlist ->
        val bundle = Bundle().apply {
            putString("playlistId", playlist.id)
            putString("title", playlist.snippet_title ?: "")
            putString("description", playlist.snippet_description ?: "")
        }
        findNavController(requireView()).navigate(R.id.videosFragment, bundle)
    }

    private val data = arrayListOf<PlaylistEntity>()


    override val viewModel: PlaylistViewModel by lazy {
        ViewModelProvider(this)[PlaylistViewModel::class.java]
    }

    override fun inflateViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentPlaylistBinding {
        return FragmentPlaylistBinding.inflate(inflater, container, false)
    }

    override fun initView() {
        binding.recyclerView.adapter = adapter

        lifecycleScope.launch(Dispatchers.IO) {
            val dbData = App.db.dao().getPlaylist()
            withContext(Dispatchers.Main) {
                data.clear()
                data.addAll(dbData)
                adapter.setData(data)
            }
        }
    binding.recyclerView.adapter = adapter
    }


    override fun initListener() {
        viewModel.playlist.observe(viewLifecycleOwner) { resource ->
            viewModel.progress.value = resource.status == Resource.Status.LOADING

            when (resource.status) {
                Resource.Status.SUCCESS -> {
                    val playlistDtoList = resource.data?.items ?: emptyList()

                    Log.d("PlaylistFragment", "Received playlists count: ${playlistDtoList.size}")
                    playlistDtoList.forEach { dto ->
                        Log.d(
                            "PlaylistFragment",
                            "Playlist id=${dto.id}, title=${dto.snippet?.title}, thumbnail=${dto.snippet?.thumbnails?.medium?.url}"
                        )
                    }

                    val entities = playlistDtoList.map { it.toEntity() }

                    lifecycleScope.launch(Dispatchers.IO) {
                        try {
                            App.db.dao().insertAll(entities)
                            val fromDb = App.db.dao().getPlaylist()
                            withContext(Dispatchers.Main) {
                                data.clear()
                                data.addAll(fromDb)
                                adapter.setData(data)
                            }
                        } catch (e: Exception) {
                            Log.e("PlaylistFragment", "DB operation failed", e)
                        }
                    }


                    data.clear()
                    data.addAll(entities)
                    Log.d("PlaylistFragment", "Data size before adapter update: ${data.size}")
                    adapter.setData(data)

                    adapter.setOnItemClickListener { playlist ->
                        val bundle = Bundle().apply {
                            putString("playlistId", playlist.id)
                        }
                        findNavController().navigate(R.id.videosFragment, bundle)
                    }
                }

                Resource.Status.ERROR -> {
                    Log.e("ololo", "initView: ${resource.message}")
                }

                else -> {

                }
            }
        }


        viewModel.progress.observe(viewLifecycleOwner) {
            binding.progress.isVisible = it
        }
    }


}