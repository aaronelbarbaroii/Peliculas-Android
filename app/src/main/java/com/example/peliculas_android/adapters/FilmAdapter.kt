package com.example.peliculas_android.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.peliculas_android.data.Film
import com.example.peliculas_android.databinding.ItemFilmBinding
import com.squareup.picasso.Picasso

class FilmAdapter (var items: List<Film>, val onClickListener: (Int) -> Unit
) : RecyclerView.Adapter<FilmViewHolder>() {

    // Cual es la vista para los elementos
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemFilmBinding.inflate(layoutInflater, parent, false)
        return FilmViewHolder(binding)
    }

    // Cuales son los datos para el elemento
    override fun onBindViewHolder(holder: FilmViewHolder, position: Int) {
        val item = items[position]
        holder.render(item)
        holder.itemView.setOnClickListener {
            onClickListener(position)
        }
    }

    // Cuantos elementos se quieren listar?
    override fun getItemCount(): Int {
        return items.size
    }

    fun updateItems(items: List<Film>) {
        this.items = items
        notifyDataSetChanged()
    }
}

class FilmViewHolder(val binding: ItemFilmBinding) : RecyclerView.ViewHolder(binding.root) {

    fun render(film: Film) {
        binding.titleTextView.text = film.title
        binding.anioTextView.text = film.year
        Picasso.get().load(film.poster).into(binding.imageView)




    }
}