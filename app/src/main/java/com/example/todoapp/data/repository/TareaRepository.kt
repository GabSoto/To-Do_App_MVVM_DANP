package com.example.todoapp.data.repository

import com.example.todoapp.data.model.Tarea

class TareaRepository {
    private val _tareas = mutableListOf<Tarea>()

    fun obtenerTareas(): List<Tarea> {
        return _tareas.toList()
    }

    fun agregarTarea(tarea: Tarea) {
        _tareas.add(tarea)
    }

    fun actualizarEstadoTarea(id: Int, esCompletada: Boolean) {
        val index = _tareas.indexOfFirst { it.id == id }
        if (index != -1) {
            val tarea = _tareas[index]
            _tareas[index] = tarea.copy(esCompletada = esCompletada)
        }
    }
}