package com.example.dz031226.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dz031226.data.model.FilmDetails
import com.example.dz031226.data.repository.FilmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val repository = FilmRepository.getInstance()
    private val filmId: Int = savedStateHandle.get<Int>("filmId") ?: 0

    private val _details = MutableStateFlow<FilmDetails?>(null)
    val details: StateFlow<FilmDetails?> = _details.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadDetails()
    }

    fun loadDetails() {
        if (filmId == 0) {
            _error.value = "filmId не передан"
            return
        }
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                _details.value = repository.getFilmDetails(filmId)
            } catch (e: Exception) {
                _error.value = e.message ?: "Ошибка загрузки"
            } finally {
                _isLoading.value = false
            }
        }
    }
}