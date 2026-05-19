package com.example.examen2.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen2.data.Character
import com.example.examen2.network.BobBurgersApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BobBurgersViewModel : ViewModel() {

    private val _characters = MutableStateFlow<List<Character>>(emptyList())
    val characters: StateFlow<List<Character>> = _characters.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        getCharacters()
    }

    fun getCharacters() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                // Hacemos la petición al API oficial
                val response = BobBurgersApi.service.getCharacters(limit = 500)
                _characters.value = response
            } catch (e: Exception) {
                // Capturamos el error detallado para mostrarlo en la UI
                _error.value = "Error de conexión: ${e.localizedMessage ?: "No se pudo conectar con el servidor"}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
