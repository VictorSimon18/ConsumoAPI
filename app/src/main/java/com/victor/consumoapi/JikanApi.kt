package com.victor.consumoapi

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Interfaz que define los endpoints de la API de Jikan (MyAnimeList)
 * para ser utilizada por Retrofit.
 *
 * Base URL: https://api.jikan.moe/v4/
 */
interface JikanApi {

    /**
     * Busca animes por nombre.
     * Endpoint: GET /anime?q={query}
     *
     * @param query Nombre o parte del nombre del anime a buscar.
     * @return Objeto JikanResponse con la lista de animes encontrados.
     */
    @GET("anime")
    suspend fun buscarAnimes(@Query("q") query: String): JikanResponse
}
