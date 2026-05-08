package com.example.animaxsearch.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.animaxsearch.data.model.Anime
import com.example.animaxsearch.databinding.ItemAnimeBinding

class AnimeAdapter : RecyclerView.Adapter<AnimeAdapter.AnimeViewHolder>() {

    private var list = listOf<Anime>()

    fun submitList(newList: List<Anime>) {
        list = newList
        notifyDataSetChanged()
    }

    inner class AnimeViewHolder(val binding: ItemAnimeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimeViewHolder {
        val binding = ItemAnimeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AnimeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AnimeViewHolder, position: Int) {
        holder.binding.anime = list[position]
        holder.binding.executePendingBindings()
    }

    override fun getItemCount(): Int = list.size
}