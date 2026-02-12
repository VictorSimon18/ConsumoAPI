package com.victor.consumoapi

import com.google.gson.annotations.SerializedName

/**
 * Clase que representa la respuesta completa de la API de Jikan (MyAnimeList).
 * El campo "data" contiene la lista de animes encontrados.
 */
data class JikanResponse(
    @SerializedName("data") val data: List<Anime>
)

/**
 * Clase que representa un anime.
 * Incluye datos como título, puntuación, número de episodios, estado,
 * imágenes y una lista de géneros (array del JSON).
 */
data class Anime(
    @SerializedName("mal_id") val malId: Int,
    @SerializedName("title") val title: String,
    @SerializedName("score") val score: Double?,
    @SerializedName("episodes") val episodes: Int?,
    @SerializedName("status") val status: String?,
    @SerializedName("images") val images: AnimeImages,
    @SerializedName("genres") val genres: List<Genre>
)

/**
 * Clase que contiene los distintos formatos de imagen del anime.
 */
data class AnimeImages(
    @SerializedName("jpg") val jpg: Jpg
)

/**
 * Clase que contiene las URLs de las imágenes en formato JPG.
 */
data class Jpg(
    @SerializedName("large_image_url") val largeImageUrl: String
)

/**
 * Clase que representa un género del anime.
 * Los géneros forman un array dentro del JSON de respuesta,
 * cumpliendo el requisito de mostrar una lista de elementos de un array.
 */
data class Genre(
    @SerializedName("mal_id") val malId: Int,
    @SerializedName("name") val name: String
)
