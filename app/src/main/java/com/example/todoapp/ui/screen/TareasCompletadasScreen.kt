package com.example.todoapp.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todoapp.ui.component.PreviewCardTarea

@Composable
fun TareasCompletadasScreen() {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Tareas Completadas")
        PreviewCardTarea()
    }
}