package com.example.todoapp.data.local

import com.example.todoapp.domain.model.Tarea

/**
 * Mapper entre entidades de base de datos y modelos de dominio.
 * Principio SRP: responsable únicamente de la transformación de datos entre capas.
 * Principio OCP: extender con nuevos mappers sin modificar los existentes.
 */
fun TareaEntity.toDomain(): Tarea = Tarea(
    id = id,
    titulo = titulo,
    descripcion = descripcion,
    completada = completada,
    fechaCreacion = fechaCreacion
)

fun Tarea.toEntity(): TareaEntity = TareaEntity(
    id = id,
    titulo = titulo,
    descripcion = descripcion,
    completada = completada,
    fechaCreacion = fechaCreacion
)
