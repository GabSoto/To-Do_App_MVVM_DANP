package com.example.todoapp.domain.usecase

import com.example.todoapp.domain.model.Tarea
import com.example.todoapp.domain.repository.TareaRepository
import kotlinx.coroutines.flow.Flow

/**
 * Caso de uso: Obtener tareas pendientes.
 * Principio SRP: una sola responsabilidad por clase.
 */
class ObtenerTareasPendientesUseCase(private val repository: TareaRepository) {
    operator fun invoke(): Flow<List<Tarea>> = repository.obtenerTareasPendientes()
}

/**
 * Caso de uso: Obtener tareas completadas.
 */
class ObtenerTareasCompletadasUseCase(private val repository: TareaRepository) {
    operator fun invoke(): Flow<List<Tarea>> = repository.obtenerTareasCompletadas()
}

/**
 * Caso de uso: Agregar una nueva tarea con validación.
 * Principio SRP: contiene la lógica de negocio para agregar tareas.
 */
class AgregarTareaUseCase(private val repository: TareaRepository) {
    suspend operator fun invoke(titulo: String, descripcion: String) {
        require(titulo.isNotBlank()) { "El título no puede estar vacío" }
        val tarea = Tarea(
            titulo = titulo.trim(),
            descripcion = descripcion.trim()
        )
        repository.agregarTarea(tarea)
    }
}

/**
 * Caso de uso: Marcar una tarea como completada.
 */
class MarcarTareaCompletadaUseCase(private val repository: TareaRepository) {
    suspend operator fun invoke(id: Long) = repository.marcarComoCompletada(id)
}

/**
 * Caso de uso: Eliminar una tarea.
 */
class EliminarTareaUseCase(private val repository: TareaRepository) {
    suspend operator fun invoke(id: Long) = repository.eliminarTarea(id)
}

/**
 * Agrupa todos los casos de uso relacionados con Tareas.
 * Facilita la inyección en el ViewModel sin violar SRP.
 */
data class TareaUseCases(
    val obtenerTareasPendientes: ObtenerTareasPendientesUseCase,
    val obtenerTareasCompletadas: ObtenerTareasCompletadasUseCase,
    val agregarTarea: AgregarTareaUseCase,
    val marcarTareaCompletada: MarcarTareaCompletadaUseCase,
    val eliminarTarea: EliminarTareaUseCase
)