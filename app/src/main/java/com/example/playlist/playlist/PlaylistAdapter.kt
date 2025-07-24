package com.example.playlist.playlist

import Playlist
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.bumptech.glide.Glide
import com.example.playlist.databinding.ItemPlaylistBinding

class PlaylistAdapter(private val onItemClick: (Playlist) -> Unit) :
    Adapter<PlaylistAdapter.PlaylistViewHolder>() {

    val items = mutableListOf<Playlist>()
    private var isExpanded = false

    fun setData(newList: List<Playlist>) {
        items.clear()
        items.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaylistViewHolder {
        return PlaylistViewHolder(
            ItemPlaylistBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: PlaylistViewHolder, position: Int) {
        holder.bind(items[position])

    }

    override fun getItemCount(): Int = items.size

    inner class PlaylistViewHolder(private val binding: ItemPlaylistBinding) :
        ViewHolder(binding.root) {
        fun bind(bind: Playlist) {
            val title = bind.snippet?.title
            binding.title.text = title
            binding.title.setOnClickListener {
                isExpanded = !isExpanded
                if (isExpanded) {
                    binding.title.maxLines = Int.MAX_VALUE
                } else {
                    binding.title.maxLines = 2
                }
            }
            val count = bind.contentDetails?.itemCount ?: 0
            binding.pageInfo.text = "$count videos"
            Glide.with(binding.imageView.context)
                .load(bind.snippet?.thumbnails?.medium?.url)
                .into(binding.imageView)

            binding.root.setOnClickListener {
                onItemClick(bind)
            }
        }

    }

}
