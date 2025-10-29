package com.example.peliculas_android.activities

import android.content.Intent
import android.opengl.Matrix
import android.os.Bundle
import android.util.Log
import android.view.Menu
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.peliculas_android.R
import com.example.peliculas_android.adapters.FilmAdapter
import com.example.peliculas_android.data.Film
import com.example.peliculas_android.data.FilmService
import com.example.peliculas_android.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    lateinit var adapter: FilmAdapter

    var filmList: List<Film> = emptyList()
    var nameText: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        adapter = FilmAdapter(filmList) { position ->
            val film = filmList[position]
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("FILM_ID", film.id)
            startActivity(intent)
        }

        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)


        binding.searchImageView.setOnClickListener {
            nameText = binding.nameFilmEditText.text.toString()
            filmList(nameText)
        }

    }





    fun filmList(nameText: String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val service = FilmService.getInstace()

                filmList = service.getAllPicturesByName(nameText).result
                Log.i("FILM", "$filmList")

                CoroutineScope(Dispatchers.Main).launch {
                    adapter.updateItems(filmList)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}