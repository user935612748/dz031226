package com.example.dz031226.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.dz031226.R
import com.example.dz031226.data.model.Film
import com.example.dz031226.databinding.ItemFilmBinding

class FilmAdapter(
    private val onClick: (Film) -> Unit
) : ListAdapter<Film, FilmAdapter.FilmViewHolder>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmViewHolder {
        val binding = ItemFilmBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FilmViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FilmViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class FilmViewHolder(
        private val binding: ItemFilmBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(film: Film) {
            binding.titleText.text = film.displayName
            binding.yearText.text = film.year ?: "—"
            binding.ratingText.text = film.rating ?: "—"
            binding.posterImage.load(film.posterUrlPreview ?: film.posterUrl) {
                crossfade(true)
                placeholder(R.drawable.ic_placeholder)
                error(R.drawable.ic_placeholder)
            }
            binding.root.setOnClickListener { onClick(film) }
        }
    }

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<Film>() {
            override fun areItemsTheSame(oldItem: Film, newItem: Film) =
                oldItem.filmId == newItem.filmId

            override fun areContentsTheSame(oldItem: Film, newItem: Film) =
                oldItem == newItem
        }
    }
}