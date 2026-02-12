package com.victor.consumoapi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso

/**
 * Adapter para el RecyclerView que muestra la lista de animes.
 * Recibe una lista mutable de Anime y se encarga de bindear
 * los datos de cada anime a su correspondiente vista (item_anime).
 */
class AnimeAdapter(private val animes: MutableList<Anime>) :
    RecyclerView.Adapter<AnimeAdapter.AnimeViewHolder>() {

    /**
     * ViewHolder que mantiene las referencias a las vistas de cada ítem.
     * Evita llamadas repetidas a findViewById mejorando el rendimiento.
     */
    class AnimeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivAnime: ImageView = itemView.findViewById(R.id.ivAnime)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvScoreEpisodes: TextView = itemView.findViewById(R.id.tvScoreEpisodes)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val tvGenres: TextView = itemView.findViewById(R.id.tvGenres)
    }

    /**
     * Infla el layout item_anime para crear un nuevo ViewHolder.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_anime, parent, false)
        return AnimeViewHolder(view)
    }

    /**
     * Asigna los datos del anime en la posición indicada a las vistas del ViewHolder.
     * - Carga la imagen con Picasso.
     * - Muestra título, puntuación + episodios, y estado.
     * - Extrae los nombres de los géneros del array y los muestra como lista.
     */
    override fun onBindViewHolder(holder: AnimeViewHolder, position: Int) {
        val anime = animes[position]

        // Cargar imagen con Picasso
        Picasso.get()
            .load(anime.images.jpg.largeImageUrl)
            .placeholder(R.drawable.ic_launcher_foreground)
            .error(R.drawable.ic_launcher_foreground)
            .into(holder.ivAnime)

        // Dato 1: Título
        holder.tvTitle.text = anime.title

        // Dato 2: Puntuación y número de episodios
        val score = anime.score?.toString() ?: "N/A"
        val episodes = anime.episodes?.toString() ?: "?"
        holder.tvScoreEpisodes.text = "⭐ $score  |  $episodes episodios"

        // Dato 3: Estado de emisión
        holder.tvStatus.text = anime.status ?: "Desconocido"

        // Lista de géneros (extraída del array de objetos Genre del JSON)
        // Cada objeto Genre tiene un campo "name" que mostramos separado por comas
        if (anime.genres.isNotEmpty()) {
            val genreNames = anime.genres.map { it.name }
            holder.tvGenres.text = genreNames.joinToString(", ")
        } else {
            holder.tvGenres.text = "Sin géneros"
        }
    }

    override fun getItemCount(): Int = animes.size

    /**
     * Actualiza la lista de animes del adapter y notifica al RecyclerView.
     */
    fun updateData(newAnimes: List<Anime>) {
        animes.clear()
        animes.addAll(newAnimes)
        notifyDataSetChanged()
    }
}
