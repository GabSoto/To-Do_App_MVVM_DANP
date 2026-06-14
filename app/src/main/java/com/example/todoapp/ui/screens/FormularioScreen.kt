package com.example.todoapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.todoapp.domain.model.TextFieldConfig
import com.example.todoapp.ui.components.CustomTextField
import com.example.todoapp.ui.components.Encabezado
import com.example.todoapp.viewmodel.TareaViewModel

/**
 * Pantalla de formulario para agregar una nueva tarea.
 * Principio SRP: gestiona únicamente la entrada de datos del usuario para crear tareas.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioScreen(
    viewModel: TareaViewModel,
    onTareaAgregada: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Usamos collectAsState() para escuchar el estado reactivo del ViewModel
    val uiState by viewModel.uiState.collectAsState()
    val focusManager = LocalFocusManager.current

    // Estado local exclusivo para el texto de los inputs
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }

    // Manejo del éxito de la operación
    LaunchedEffect(uiState.formularioExitoso) {
        if (uiState.formularioExitoso) {
            viewModel.limpiarFormulario()
            onTareaAgregada()
        }
    }

    // Función auxiliar para cerrar de forma segura limpiando estados previos del VM
    val ejecutarCancelacion = {
        viewModel.limpiarFormulario()
        onTareaAgregada()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        // Encabezado
        Encabezado(
            titulo = "Nueva Tarea",
            subtitulo = "Completa los datos de tu tarea"
        ) {
            IconButton(onClick = ejecutarCancelacion) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "Cerrar",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        HorizontalDivider(
            color = MaterialTheme.colorScheme.outlineVariant,
            thickness = 1.dp,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Campo Título
        CustomTextField(
            value = titulo,
            onValueChange = { titulo = it },
            config = TextFieldConfig(
                label = "Título *",
                placeholder = "¿Qué necesitas hacer?"
            ),
            isError = uiState.tituloError != null,
            errorMessage = uiState.tituloError,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Campo Descripción
        CustomTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            config = TextFieldConfig(
                label = "Descripción",
                placeholder = "Agrega detalles adicionales (opcional)...",
                singleLine = false
            ),
            isError = uiState.descripcionError != null,
            errorMessage = uiState.descripcionError,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 120.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Mostrar error global si existe (Cosas de base de datos o sistema)
        uiState.errorGlobal?.let { error ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = error,
                    modifier = Modifier.padding(12.dp),
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        // Botón Guardar
        Button(
            onClick = {
                focusManager.clearFocus()
                viewModel.agregarTarea(titulo, descripcion)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            enabled = !uiState.isLoading,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = "Guardar Tarea",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Botón Cancelar
        TextButton(
            onClick = ejecutarCancelacion,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text(
                text = "Cancelar",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}