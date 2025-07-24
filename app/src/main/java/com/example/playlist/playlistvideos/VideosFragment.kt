package com.example.playlist.playlistvideos

import PlaylistItem
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.example.playlist.base.BaseFragment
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
        val backButton = binding.backContainer
        backButton.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()

        }

    }

    override fun initListener() {
        val bundle = arguments
        if (bundle != null) {
            val playlistId = bundle.getString("playlistId")
            viewModel.getVideo(playlistId!!).observe(viewLifecycleOwner) { videos ->
                val playlistList = videos.items
                data.clear()
                data.addAll(playlistList)
                adapter.setData(data)
            }
        }
    }
}
