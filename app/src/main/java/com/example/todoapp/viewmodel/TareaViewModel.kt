package com.example.todoapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todoapp.domain.model.Tarea
import com.example.todoapp.domain.usecase.TareaUseCases
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado UI para las pantallas de tareas.
 * Principio SRP: agrupa todo el estado UI en un único objeto inmutable.
 */
data class TareaUiState(
    // Routes.PENDING
    val tareasPendientes: List<Tarea> = emptyList(),

    // Routes.COMPLETE
    val tareasCompletadas: List<Tarea> = emptyList(),

    // Routes.FORM
    val tituloError: String? = null,
    val descripcionError: String? = null,
    val formularioExitoso: Boolean = false,

    val errorGlobal: String? = null,
    val isLoading: Boolean = false,
)

/**
 * ViewModel para la gestión de tareas.
 * Principio SRP: coordina la lógica de presentación usando casos de uso.
 * Principio DIP: depende de la abstracción TareaUseCases, no de implementaciones concretas.
 * Expone el estado mediante StateFlow para una arquitectura reactiva y predecible.
 */
class TareaViewModel(
    private val useCases: TareaUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(TareaUiState())
    val uiState: StateFlow<TareaUiState> = _uiState.asStateFlow()

    init {
        observarTareasPendientes()
        observarTareasCompletadas()
    }

    private fun observarTareasPendientes() {
        viewModelScope.launch {
            useCases.obtenerTareasPendientes().collect { tareas ->
                _uiState.update { it.copy(tareasPendientes = tareas) }
            }
        }
    }

    private fun observarTareasCompletadas() {
        viewModelScope.launch {
            useCases.obtenerTareasCompletadas().collect { tareas ->
                _uiState.update { it.copy(tareasCompletadas = tareas) }
            }
        }
    }

    fun agregarTarea(titulo: String, descripcion: String) {
        _uiState.update { it.copy(tituloError = null, descripcionError = null, errorGlobal = null) }

        if (titulo.isBlank()) {
            _uiState.update { it.copy(tituloError = "El título es obligatorio") }
            return
        }

        if (descripcion.length > 200) {
            _uiState.update { it.copy(descripcionError = "La descripción es muy larga (máx 200 caracteres)") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorGlobal = null) }
            runCatching {
                useCases.agregarTarea(titulo, descripcion)
            }.onSuccess {
                _uiState.update { it.copy(isLoading = false, formularioExitoso = true) }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(isLoading = false, errorGlobal = error.message)
                }
            }
        }
    }

    fun marcarComoCompletada(id: Long) {
        viewModelScope.launch {
            runCatching { useCases.marcarTareaCompletada(id) }
                .onFailure { error ->
                    _uiState.update { it.copy(errorGlobal = error.message) }
                }
        }
    }

    fun eliminarTarea(id: Long) {
        viewModelScope.launch {
            runCatching { useCases.eliminarTarea(id) }
                .onFailure { error ->
                    _uiState.update { it.copy(errorGlobal = error.message) }
                }
        }
    }

    fun limpiarFormulario() {
        _uiState.update { it.copy(formularioExitoso = false, errorGlobal = null) }
    }

    fun limpiarError() {
        _uiState.update { it.copy(errorGlobal = null) }
    }
}

/**
 * Factory para crear el ViewModel con sus dependencias.
 * Principio DIP: inyecta las dependencias desde afuera.
 */
class TareaViewModelFactory(
    private val useCases: TareaUseCases
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TareaViewModel::class.java)) {
            return TareaViewModel(useCases) as T
        }
        throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
    }
}