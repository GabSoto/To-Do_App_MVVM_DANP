package com.example.todoapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para persistencia.
 * Principio SRP: responsable únicamente del mapeo a base de datos.
 * Separada del modelo de dominio (no mezcla responsabilidades de BD con lógica de negocio).
 */
@Entity(tableName = "tareas")
data class TareaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val titulo: String,
    val descripcion: String,
    val completada: Boolean = false,
    val fechaCreacion: Long = System.currentTimeMillis()
)
