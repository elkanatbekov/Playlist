package com.example.playlist.playlistvideos

import PlaylistItem
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.playlist.base.BaseFragment
import com.example.playlist.base.data.repo.domain.Resource
import com.example.playlist.databinding.FragmentVideosBinding
import com.example.playlist.playlist.PlaylistViewModel

class VideosFragment : BaseFragment<FragmentVideosBinding, PlaylistViewModel>() {

    private val adapter = VideosAdapter()
    private val data = arrayListOf<PlaylistItem>()

    override val viewModel: PlaylistViewModel by lazy {
        ViewModelProvider(this)[PlaylistViewModel::class.java]
    }

    override fun inflateViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentVideosBinding {
        return FragmentVideosBinding.inflate(inflater, container, false)
    }

    override fun initView() {
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val backButton = binding.backContainer
        backButton.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()

        }

    }

    override fun initListener() {
        val playlistId = arguments?.getString("playlistId")
        Log.d("ololo", "Received playlistId: $playlistId")

        if (!playlistId.isNullOrEmpty()) {
            viewModel.getVideo(playlistId).observe(viewLifecycleOwner) { resource ->
                Log.d("ololo", "Status: ${resource.status}, items: ${resource.data?.items?.size}, error: ${resource.message}")

                when (resource.status) {
                    Resource.Status.LOADING -> {
                    }
                    Resource.Status.SUCCESS -> {
                        val playlistList = resource.data?.items ?: emptyList()
                        data.clear()
                        data.addAll(playlistList)
                        adapter.setData(data)
                        Log.d("ololo", "Adapter updated with ${data.size} items")
                    }
                    Resource.Status.ERROR -> {
                        Log.e("ololo", "Error loading videos: ${resource.message}")
                    }
                }
            }
        } else {
            Log.e("ololo", "playlistId is null or empty")
        }
    }

}
