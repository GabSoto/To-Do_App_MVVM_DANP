package com.example.todoapp.domain.model

import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Modelo de ítem para la barra de navegación.
 * Principio SRP: solo describe la configuración de un ítem de nav.
 */
data class NavItem(
    val ruta: String,
    val label: String,
    val iconoActivo: ImageVector,
    val iconoInactivo: ImageVector
)
