package com.example.playlist.playlist

import Playlist
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation.findNavController
import com.example.playlist.R
import com.example.playlist.base.BaseFragment
import com.example.playlist.databinding.FragmentPlaylistBinding

class PlaylistFragment : BaseFragment<FragmentPlaylistBinding, PlaylistViewModel>() {

    private val adapter = PlaylistAdapter { playlist ->
        val bundle = Bundle().apply {
            putString("playlistId", playlist.id)
            putString("title", playlist.snippet?.title ?: "")
            putString("description", playlist.snippet?.description ?: "")
        }
        findNavController(requireView()).navigate(R.id.videosFragment, bundle)
    }
    private val data = arrayListOf<Playlist>()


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
    }

    override fun initListener() {
        viewModel.getPlaylist().observe(viewLifecycleOwner) { playlistResponse ->
            val playlistList = playlistResponse.items
            data.clear()
            data.addAll(playlistList)
            adapter.setData(data)
        }
    }
}