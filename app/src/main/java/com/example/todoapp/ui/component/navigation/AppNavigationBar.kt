package com.example.todoapp.ui.component.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview

data class NavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

@Composable
fun AppNavigationBar(
    items: List<NavItem>,
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = currentRoute == item.route,
                onClick = { onNavigate(item.route) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAppNavigationBar() {
    val testItems = listOf(
        NavItem("pendientes", "Pendientes", Icons.AutoMirrored.Filled.List),
        NavItem("completadas", "Finalizadas", Icons.Default.CheckCircle)
    )

    AppNavigationBar(
        items = testItems,
        currentRoute = "pendientes",
        onNavigate = {}
    )
}