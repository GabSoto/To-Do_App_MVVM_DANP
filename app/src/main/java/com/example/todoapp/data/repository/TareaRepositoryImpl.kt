package com.example.todoapp.data.repository

import com.example.todoapp.data.local.TareaDao
import com.example.todoapp.data.local.toDomain
import com.example.todoapp.data.local.toEntity
import com.example.todoapp.domain.model.Tarea
import com.example.todoapp.domain.repository.TareaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Implementación concreta del repositorio.
 * Principio DIP: implementa la interfaz del dominio, desacoplando datos de lógica de negocio.
 * Principio OCP: se puede extender (e.g., agregar caché) sin modificar la interfaz.
 */
class TareaRepositoryImpl(
    private val dao: TareaDao
) : TareaRepository {

    override fun obtenerTareasPendientes(): Flow<List<Tarea>> =
        dao.obtenerTareasPendientes().map { entities ->
            entities.map { it.toDomain() }
        }

    override fun obtenerTareasCompletadas(): Flow<List<Tarea>> =
        dao.obtenerTareasCompletadas().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun agregarTarea(tarea: Tarea) {
        dao.insertarTarea(tarea.toEntity())
    }

    override suspend fun marcarComoCompletada(id: Long) {
        dao.marcarComoCompletada(id)
    }

    override suspend fun eliminarTarea(id: Long) {
        dao.eliminarTarea(id)
    }
}