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
 * Pantalla de Tareas Completadas.
 * Principio SRP: solo renderiza el listado de tareas ya completadas.
 * Reutiliza los mismos componentes que TareasPendientesScreen (OCP).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TareasCompletadasScreen(
    viewModel: TareaViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // Encabezado
        Encabezado(
            titulo = "Completadas",
            subtitulo = "Tareas finalizadas"
        ) {
            ContadorChip(
                cantidad = uiState.tareasCompletadas.size,
                label = if (uiState.tareasCompletadas.size == 1) "logro" else "logros"
            )
        }

        HorizontalDivider(
            color = MaterialTheme.colorScheme.outlineVariant,
            thickness = 1.dp
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (uiState.tareasCompletadas.isEmpty()) {
            EstadoVacio(
                mensaje = "Aún sin completar",
                submensaje = "Las tareas que marques como\ncompletadas aparecerán aquí."
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(
                    items = uiState.tareasCompletadas,
                    key = { it.id }
                ) { tarea ->
                    TareaCard(
                        tarea = tarea,
                        onCompletar = null,
                        onEliminar = { viewModel.eliminarTarea(tarea.id) }
                    )
                }
            }
        }
    }
}