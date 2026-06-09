package com.example.todoapp.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.todoapp.ui.screen.FormularioScreen
import com.example.todoapp.ui.screen.TareasCompletadasScreen
import com.example.todoapp.ui.screen.TareasPendientesScreen
import com.example.todoapp.ui.component.navigation.AppNavigationBar
import com.example.todoapp.ui.component.navigation.NavItem


@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Routes.PENDING

    val items = listOf(
        NavItem(Routes.PENDING, "Pendientes", Icons.AutoMirrored.Filled.List),
        NavItem(Routes.COMPLETE, "Finalizadas", Icons.Default.CheckCircle)
    )

    Scaffold(
        bottomBar = {
            AppNavigationBar(
                items = items,
                currentRoute = currentRoute,
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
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
            composable(Routes.PENDING) { TareasPendientesScreen() }
            composable(Routes.COMPLETE) { TareasCompletadasScreen() }
            composable(Routes.FORM) { FormularioScreen() }
        }
    }
}