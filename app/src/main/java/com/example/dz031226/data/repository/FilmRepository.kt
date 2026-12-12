package com.example.dz031226.data.repository

import com.example.dz031226.data.api.KinopoiskApi
import com.example.dz031226.data.api.RetrofitClient
import com.example.dz031226.data.model.Film
import com.example.dz031226.data.model.FilmDetails

class FilmRepository(
    private val api: KinopoiskApi = RetrofitClient.api
) {

    suspend fun getTopFilms(page: Int = 1): List<Film> =
        api.getTopFilms(page = page).films

    suspend fun getFilteredFilms(
        year: Int = -1,
        ratingFrom: Int = -1,
        ratingTo: Int = -1,
        page: Int = 1
    ): List<Film> {
        val response = api.getFilteredFilms(
            yearFrom = year.takeIf { it > 0 },
            yearTo = year.takeIf { it > 0 },
            ratingFrom = ratingFrom.takeIf { it > 0 },
            ratingTo = ratingTo.takeIf { it > 0 },
            order = "NUM_VOTE",
            type = "ALL",
            page = page
        )
        return response.items.map { it.toFilm() }
    }

    suspend fun getFilmDetails(id: Int): FilmDetails =
        api.getFilmDetails(filmId = id)

    suspend fun searchFilms(keyword: String, page: Int = 1): List<Film> =
        api.searchFilms(keyword, page).films
    companion object {
        @Volatile
        private var instance: FilmRepository? = null

        fun getInstance(): FilmRepository =
            instance ?: synchronized(this) {
                instance ?: FilmRepository().also { instance = it }
            }
    }
}