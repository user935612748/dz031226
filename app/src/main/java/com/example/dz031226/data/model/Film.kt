package com.example.dz031226.data.model

import com.google.gson.annotations.SerializedName

data class FilmsResponse(
    @SerializedName("films") val films: List<Film> = emptyList()
)

data class Film(
    @SerializedName("filmId") val filmId: Int,
    @SerializedName("nameRu") val nameRu: String? = null,
    @SerializedName("nameEn") val nameEn: String? = null,
    @SerializedName("year") val year: String? = null,
    @SerializedName("posterUrl") val posterUrl: String? = null,
    @SerializedName("posterUrlPreview") val posterUrlPreview: String? = null,
    @SerializedName("rating") val rating: String? = null,
    @SerializedName("genres") val genres: List<Genre>? = null
) {
    val displayName: String
        get() = nameRu ?: nameEn ?: "Без названия"
}

data class Genre(
    @SerializedName("genre") val genre: String? = null
)