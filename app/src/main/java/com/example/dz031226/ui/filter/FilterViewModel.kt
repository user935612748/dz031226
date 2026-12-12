package com.example.dz031226.ui.filter

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FilterViewModel : ViewModel() {

    private val _years = MutableStateFlow(DEFAULT_YEARS)
    val years: StateFlow<List<String>> = _years.asStateFlow()

    private val _selectedYear = MutableStateFlow(DEFAULT_YEARS.first())
    val selectedYear: StateFlow<String> = _selectedYear.asStateFlow()

    private val _ratings = MutableStateFlow(DEFAULT_RATINGS)
    val ratings: StateFlow<List<String>> = _ratings.asStateFlow()

    private val _selectedRating = MutableStateFlow(DEFAULT_RATINGS.first())
    val selectedRating: StateFlow<String> = _selectedRating.asStateFlow()

    fun selectYear(year: String) {
        _selectedYear.value = year
    }

    fun selectRating(rating: String) {
        _selectedRating.value = rating
    }

    fun getSelectedYearInt(): Int =
        _selectedYear.value.toIntOrNull() ?: -1

    fun getSelectedRatingFrom(): Int {
        val parts = _selectedRating.value.split("-")
        return parts.getOrNull(0)?.toIntOrNull() ?: -1
    }

    fun getSelectedRatingTo(): Int {
        val parts = _selectedRating.value.split("-")
        return parts.getOrNull(1)?.toIntOrNull() ?: -1
    }

    companion object {
        val DEFAULT_YEARS = listOf("Все годы", "2024", "2023", "2022", "2021", "2020")
        val DEFAULT_RATINGS = listOf("Любой рейтинг", "8-9", "7-8", "6-7", "5-6")
    }
}