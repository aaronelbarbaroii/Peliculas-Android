package com.example.peliculas_android.activities

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.peliculas_android.R
import com.example.peliculas_android.data.Film
import com.example.peliculas_android.data.FilmService
import com.example.peliculas_android.databinding.ActivityDetailBinding
import com.squareup.picasso.Picasso
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DetailActivity : AppCompatActivity() {

    lateinit var binding: ActivityDetailBinding
    lateinit var film: Film

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val id = intent.getStringExtra("FILM_ID")!!

        getFilm(id)

    }

    fun loadData(){
        supportActionBar?.title = film.title

        binding.yearTextView.text = film.year
        binding.synopsisTextView.text = film.synopsis
        binding.durationTextView.text = film.duration
        binding.directorTextView.text = film.director
        binding.genreTextView.text = film.genre
        binding.countryTextView.text = film.country

        Picasso.get().load(film.poster).into(binding.imageView)


    }

    fun getFilm(id: String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val service = FilmService.getInstace()
                film = service.getFilmById(id)
                Log.i("FILM", id)
                CoroutineScope(Dispatchers.Main).launch {
                    loadData()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}