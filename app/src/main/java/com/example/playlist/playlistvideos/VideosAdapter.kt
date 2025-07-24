package com.example.playlist.playlistvideos

import PlaylistItem
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.bumptech.glide.Glide
import com.example.playlist.databinding.ItemVideoBinding
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

class VideosAdapter : Adapter<VideosAdapter.VideosViewHolder>() {

    val data = mutableListOf<PlaylistItem>()

    fun setData(newList: List<PlaylistItem>) {
        data.clear()
        data.addAll(newList)
        notifyDataSetChanged()
    }

    fun formatDate(dateString: String): String {
        return try {
            val zonedDateTime = ZonedDateTime.parse(dateString)
            val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
            zonedDateTime.format(formatter)
        } catch (e: Exception) {
            dateString
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideosViewHolder {
        return VideosViewHolder(
            ItemVideoBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int = data.size


    override fun onBindViewHolder(holder: VideosViewHolder, position: Int) {
        holder.bind(data[position])
    }

    inner class VideosViewHolder(private val binding: ItemVideoBinding) : ViewHolder(binding.root) {
        fun bind(bind: PlaylistItem) {
            binding.title.text = bind.snippet?.title
            binding.time.text = formatDate(bind.snippet?.publishedAt ?: "")
            Glide.with(binding.imageView)
                .load(bind.snippet?.thumbnails?.medium?.url)
                .into(binding.imageView)
        }

    }
}