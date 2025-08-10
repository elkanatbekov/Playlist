package com.example.playlist.playlist

import PlaylistEntity
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.bumptech.glide.Glide
import com.example.playlist.databinding.ItemPlaylistBinding

class PlaylistAdapter(private val onItemClick: (PlaylistEntity) -> Unit) :
    Adapter<PlaylistAdapter.PlaylistViewHolder>() {

    val items = mutableListOf<PlaylistEntity>()
    private var listener: ((PlaylistEntity) -> Unit)? = null

    fun setOnItemClickListener(listener: (PlaylistEntity) -> Unit) {
        this.listener = listener
    }


    fun setData(newList: List<PlaylistEntity>) {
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
        holder.itemView.setOnClickListener {
            listener?.invoke(items[position])
        }
    }

    override fun getItemCount(): Int = items.size


    inner class PlaylistViewHolder(private val binding: ItemPlaylistBinding) :
        ViewHolder(binding.root) {

        private var isExpanded = false

        fun bind(playlist: PlaylistEntity) {
            Log.d(
                "PlaylistAdapter",
                "Binding playlist id=${playlist.id}, title=${playlist.snippet_title}, thumbnail=${playlist.snippet_thumbnailUrl}, count=${playlist.content_itemCount}"
            )
            binding.title.text = playlist.snippet_title

            binding.title.setOnClickListener {
                isExpanded = !isExpanded
                binding.title.maxLines = if (isExpanded) Int.MAX_VALUE else 2
            }

            val count = playlist.content_itemCount ?: 0
            binding.pageInfo.text = "$count videos"
            Log.d("ololo1", "URL: ${playlist.snippet_thumbnailUrl}")
            Glide.with(binding.imageView.context)
                .load(playlist.snippet_thumbnailUrl)
                .into(binding.imageView)
            Log.d("ololo", "URL: ${playlist.snippet_thumbnailUrl}")

            binding.root.setOnClickListener {
                onItemClick(playlist)
            }
        }
    }

}
