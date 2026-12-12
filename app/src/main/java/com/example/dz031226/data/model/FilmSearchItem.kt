package com.example.dz031226.data.model

import com.google.gson.annotations.SerializedName


data class FilmSearchResponse(
    @SerializedName("total") val total: Int = 0,
    @SerializedName("totalPages") val totalPages: Int = 0,
    @SerializedName("items") val items: List<FilmSearchItem> = emptyList()
)

data class FilmSearchItem(
    @SerializedName("kinopoiskId") val kinopoiskId: Int,
    @SerializedName("nameRu") val nameRu: String? = null,
    @SerializedName("nameEn") val nameEn: String? = null,
    @SerializedName("year") val year: Int? = null,
    @SerializedName("ratingKinopoisk") val ratingKinopoisk: Double? = null,
    @SerializedName("posterUrl") val posterUrl: String? = null,
    @SerializedName("posterUrlPreview") val posterUrlPreview: String? = null
) {
    fun toFilm(): Film = Film(
        filmId = kinopoiskId,
        nameRu = nameRu,
        nameEn = nameEn,
        year = year?.toString(),
        rating = ratingKinopoisk?.toString(),
        posterUrl = posterUrl,
        posterUrlPreview = posterUrlPreview
    )
}