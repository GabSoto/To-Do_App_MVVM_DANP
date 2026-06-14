package com.example.todoapp.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * DAO de Room para acceso a datos de Tareas.
 * Principio SRP: responsable solo del acceso a la base de datos.
 * Principio ISP: expone solo las operaciones necesarias.
 */
@Dao
interface TareaDao {

    @Query("SELECT * FROM tareas WHERE completada = 0 ORDER BY fechaCreacion DESC")
    fun obtenerTareasPendientes(): Flow<List<TareaEntity>>

    @Query("SELECT * FROM tareas WHERE completada = 1 ORDER BY fechaCreacion DESC")
    fun obtenerTareasCompletadas(): Flow<List<TareaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTarea(tarea: TareaEntity)

    @Query("UPDATE tareas SET completada = 1 WHERE id = :id")
    suspend fun marcarComoCompletada(id: Long)

    @Query("DELETE FROM tareas WHERE id = :id")
    suspend fun eliminarTarea(id: Long)
}