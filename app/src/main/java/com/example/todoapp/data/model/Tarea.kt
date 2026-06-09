package com.example.todoapp.data.model

data class Tarea(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val esCompletada: Boolean = false
)