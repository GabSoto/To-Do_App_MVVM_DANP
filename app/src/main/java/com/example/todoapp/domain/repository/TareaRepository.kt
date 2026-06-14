package com.example.todoapp.domain.repository

import com.example.todoapp.domain.model.Tarea
import kotlinx.coroutines.flow.Flow

/**
 * Interfaz del repositorio de Tareas.
 * Principio DIP: las capas superiores dependen de esta abstracción, no de implementaciones.
 * Principio ISP: interfaz específica con solo las operaciones necesarias.
 */
interface TareaRepository {
    fun obtenerTareasPendientes(): Flow<List<Tarea>>
    fun obtenerTareasCompletadas(): Flow<List<Tarea>>
    suspend fun agregarTarea(tarea: Tarea)
    suspend fun marcarComoCompletada(id: Long)
    suspend fun eliminarTarea(id: Long)
}