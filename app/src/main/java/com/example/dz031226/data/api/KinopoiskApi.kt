package com.example.dz031226.data.api

import com.example.dz031226.data.model.FilmDetails
import com.example.dz031226.data.model.FilmSearchResponse
import com.example.dz031226.data.model.FilmsResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface KinopoiskApi {

    @GET("api/v2.2/films/top")
    suspend fun getTopFilms(
        @Query("type") type: String = "TOP_100_POPULAR_FILMS",
        @Query("page") page: Int = 1
    ): FilmsResponse

    @GET("api/v2.2/films")
    suspend fun getFilteredFilms(
        @Query("yearFrom") yearFrom: Int? = null,
        @Query("yearTo") yearTo: Int? = null,
        @Query("ratingFrom") ratingFrom: Int? = null,
        @Query("ratingTo") ratingTo: Int? = null,
        @Query("order") order: String = "RATING",
        @Query("type") type: String = "ALL",
        @Query("page") page: Int = 1
    ): FilmSearchResponse

    @GET("api/v2.2/films/{id}")
    suspend fun getFilmDetails(
        @Path("id") filmId: Int
    ): FilmDetails

    @GET("api/v2.1/films/search-by-keyword")
    suspend fun searchFilms(
        @Query("keyword") keyword: String,
        @Query("page") page: Int = 1
    ): FilmsResponse
}