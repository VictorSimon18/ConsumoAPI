package com.victor.consumoapi

import android.os.Bundle
import android.view.View
import android.widget.SearchView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var searchView: SearchView
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvMensaje: TextView
    private lateinit var adapter: AnimeAdapter
    private lateinit var apiService: JikanApi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inicializar vistas
        searchView = findViewById(R.id.searchView)
        recyclerView = findViewById(R.id.recyclerView)
        tvMensaje = findViewById(R.id.tvMensaje)

        // Configurar Retrofit con la base URL de la API de Jikan (MyAnimeList)
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.jikan.moe/v4/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        apiService = retrofit.create(JikanApi::class.java)

        // Configurar RecyclerView con scroll horizontal
        adapter = AnimeAdapter(mutableListOf())
        recyclerView.layoutManager = LinearLayoutManager(
            this, LinearLayoutManager.HORIZONTAL, false
        )
        recyclerView.adapter = adapter

        // Configurar SearchView para buscar al enviar la consulta
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrBlank()) {
                    buscarAnimes(query.trim())
                }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                return false
            }
        })
    }

    /**
     * Realiza la búsqueda de animes a través de una corrutina.
     * Utiliza Dispatchers.IO para la llamada de red y Dispatchers.Main
     * para actualizar la interfaz con los resultados.
     */
    private fun buscarAnimes(nombre: String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = apiService.buscarAnimes(nombre)

                withContext(Dispatchers.Main) {
                    if (response.data.isNotEmpty()) {
                        adapter.updateData(response.data)
                        recyclerView.visibility = View.VISIBLE
                        tvMensaje.visibility = View.GONE
                    } else {
                        recyclerView.visibility = View.GONE
                        tvMensaje.visibility = View.VISIBLE
                        tvMensaje.text = "No se encontraron resultados"
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    recyclerView.visibility = View.GONE
                    tvMensaje.visibility = View.VISIBLE
                    tvMensaje.text = "No se encontraron resultados"
                    Toast.makeText(
                        this@MainActivity,
                        "Error: ${e.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}
