package com.example.todoapp.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.todoapp.domain.model.NavItem
import com.example.todoapp.ui.components.BottomNavBar
import com.example.todoapp.ui.screens.FormularioScreen
import com.example.todoapp.ui.screens.TareasCompletadasScreen
import com.example.todoapp.ui.screens.TareasPendientesScreen
import com.example.todoapp.viewmodel.TareaViewModel

val todoNavItems = listOf(
    NavItem(
        ruta = Routes.PENDING,
        label = "Pendientes",
        iconoActivo = Icons.AutoMirrored.Filled.List,
        iconoInactivo = Icons.AutoMirrored.Outlined.List
    ),
    NavItem(
        ruta = Routes.COMPLETE,
        label = "Completadas",
        iconoActivo = Icons.Filled.CheckCircle,
        iconoInactivo = Icons.Outlined.CheckCircle
    )
)

/**
 * Grafo de navegación principal.
 * Principio SRP: responsable únicamente de la configuración de rutas.
 */
@Composable
fun AppNavGraph(
    viewModel: TareaViewModel,
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            BottomNavBar(
                rutaActual = currentRoute,
                navItems = todoNavItems,
                onItemClick = { selectedItem ->
                    navController.navigate(selectedItem.ruta) {
                        popUpTo(Routes.PENDING) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onFabClick = {
                    navController.navigate(Routes.FORM) {
                        launchSingleTop = true
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.PENDING,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.PENDING) {
                TareasPendientesScreen(viewModel = viewModel)
            }
            composable(Routes.COMPLETE) {
                TareasCompletadasScreen(viewModel = viewModel)
            }
            composable(Routes.FORM) {
                FormularioScreen(
                    viewModel = viewModel,
                    onTareaAgregada = { navController.popBackStack() }
                )
            }
        }
    }
}
