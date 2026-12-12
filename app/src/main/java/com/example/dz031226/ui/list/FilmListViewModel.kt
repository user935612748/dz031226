package com.example.dz031226.ui.list

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dz031226.data.model.Film
import com.example.dz031226.data.repository.FilmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FilmListViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val repository = FilmRepository.getInstance()

    private val year: Int = savedStateHandle.get<Int>("year") ?: -1
    private val ratingFrom: Int = savedStateHandle.get<Int>("ratingFrom") ?: -1
    private val ratingTo: Int = savedStateHandle.get<Int>("ratingTo") ?: -1
    private val keyword: String = savedStateHandle.get<String>("keyword") ?: ""

    private val _films = MutableStateFlow<List<Film>>(emptyList())
    val films: StateFlow<List<Film>> = _films.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadFilms()
    }

    fun loadFilms() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                _films.value = when {
                    keyword.isNotBlank() -> repository.searchFilms(keyword)
                    year <= 0 && ratingFrom <= 0 && ratingTo <= 0 -> repository.getTopFilms()
                    else -> repository.getFilteredFilms(year, ratingFrom, ratingTo)
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Ошибка загрузки"
            } finally {
                _isLoading.value = false
            }
        }
    }
}