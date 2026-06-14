package com.example.todoapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todoapp.ui.components.ContadorChip
import com.example.todoapp.ui.components.Encabezado
import com.example.todoapp.ui.components.EstadoVacio
import com.example.todoapp.ui.components.TareaCard
import com.example.todoapp.viewmodel.TareaViewModel

/**
 * Pantalla de Tareas Pendientes.
 * Principio SRP: solo se encarga de la presentación de tareas pendientes.
 * Principio DIP: depende de TareaViewModel (abstracción) en lugar de casos de uso directos.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TareasPendientesScreen(
    viewModel: TareaViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    // Mostrar error si existe
    uiState.errorGlobal?.let { error ->
        LaunchedEffect(error) {
            viewModel.limpiarError()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // Encabezado
        Encabezado(
            titulo = "Mis Tareas",
            subtitulo = "Pendientes de completar"
        ) {
            ContadorChip(
                cantidad = uiState.tareasPendientes.size,
                label = if (uiState.tareasPendientes.size == 1) "tarea" else "tareas"
            )
        }

        HorizontalDivider(
            color = MaterialTheme.colorScheme.outlineVariant,
            thickness = 1.dp
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (uiState.tareasPendientes.isEmpty()) {
            EstadoVacio(
                mensaje = "¡Todo al día! 🎉",
                submensaje = "No tienes tareas pendientes.\nPresiona + para agregar una."
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(
                    items = uiState.tareasPendientes,
                    key = { it.id }
                ) { tarea ->
                    TareaCard(
                        tarea = tarea,
                        onCompletar = { viewModel.marcarComoCompletada(tarea.id) },
                        onEliminar = { viewModel.eliminarTarea(tarea.id) }
                    )
                }
            }
        }
    }
}