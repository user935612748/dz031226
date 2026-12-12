package com.example.dz031226.data.model

import com.google.gson.annotations.SerializedName

data class FilmDetails(
    @SerializedName("kinopoiskId") val kinopoiskId: Int,
    @SerializedName("nameRu") val nameRu: String? = null,
    @SerializedName("nameEn") val nameEn: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("year") val year: Int? = null,
    @SerializedName("ratingKinopoisk") val ratingKinopoisk: Double? = null,
    @SerializedName("posterUrl") val posterUrl: String? = null,
    @SerializedName("genres") val genres: List<NamedItem>? = null,
    @SerializedName("countries") val countries: List<NamedItem>? = null
) {
    val displayName: String
        get() = nameRu ?: nameEn ?: "Без названия"

    val genresText: String
        get() = genres?.joinToString(", ") { it.name ?: "" } ?: "—"

    val countriesText: String
        get() = countries?.joinToString(", ") { it.name ?: "" } ?: "—"
}

data class NamedItem(
    @SerializedName("genre") val genre: String? = null,
    @SerializedName("country") val country: String? = null
) {
    val name: String?
        get() = genre ?: country
}