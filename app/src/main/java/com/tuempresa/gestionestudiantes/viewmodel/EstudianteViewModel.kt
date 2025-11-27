package com.tuempresa.gestionestudiantes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuempresa.gestionestudiantes.api.RetrofitClient
import com.tuempresa.gestionestudiantes.model.Estudiante
import com.tuempresa.gestionestudiantes.model.EstudianteRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EstudianteViewModel : ViewModel() {

    private val _estudiantes = MutableStateFlow<List<Estudiante>>(emptyList())
    val estudiantes: StateFlow<List<Estudiante>> = _estudiantes.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        cargarEstudiantes()
    }

    fun cargarEstudiantes() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val response = RetrofitClient.apiService.getEstudiantes()
                if (response.isSuccessful) {
                    _estudiantes.value = response.body() ?: emptyList()
                } else {
                    _errorMessage.value = "Error al cargar estudiantes: ${response.code()}"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error de conexión: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun crearEstudiante(estudiante: EstudianteRequest, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val response = RetrofitClient.apiService.createEstudiante(estudiante)
                if (response.isSuccessful) {
                    cargarEstudiantes() // Recargar lista
                    onSuccess()
                } else {
                    _errorMessage.value = "Error al crear estudiante: ${response.code()}"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error de conexión: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun actualizarEstudiante(id: Int, estudiante: EstudianteRequest, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val response = RetrofitClient.apiService.updateEstudiante(id, estudiante)
                if (response.isSuccessful) {
                    cargarEstudiantes() // Recargar lista
                    onSuccess()
                } else {
                    _errorMessage.value = "Error al actualizar estudiante: ${response.code()}"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error de conexión: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun eliminarEstudiante(id: Int, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val response = RetrofitClient.apiService.deleteEstudiante(id)
                if (response.isSuccessful) {
                    cargarEstudiantes() // Recargar lista
                    onSuccess()
                } else {
                    _errorMessage.value = "Error al eliminar estudiante: ${response.code()}"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error de conexión: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}