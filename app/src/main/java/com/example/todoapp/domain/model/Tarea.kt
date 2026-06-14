package com.example.todoapp.domain.model

/**
 * Modelo de dominio que representa una Tarea.
 * Principio SRP: solo contiene datos de dominio, sin lógica de persistencia.
 */
data class Tarea(
    val id: Long = 0,
    val titulo: String,
    val descripcion: String,
    val completada: Boolean = false,
    val fechaCreacion: Long = System.currentTimeMillis()
)