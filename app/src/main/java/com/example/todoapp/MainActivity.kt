package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todoapp.data.local.TareaDatabase
import com.example.todoapp.data.repository.TareaRepositoryImpl
import com.example.todoapp.domain.usecase.*
import com.example.todoapp.ui.navigation.AppNavGraph
import com.example.todoapp.viewmodel.TareaViewModel
import com.example.todoapp.viewmodel.TareaViewModelFactory
import com.example.todoapp.ui.theme.TaskAppTheme

/**
 * Activity principal.
 * Principio SRP: solo inicializa la app y conecta las dependencias.
 * Principio DIP: construye el grafo de dependencias manualmente (sin DI framework).
 *
 * Nota: En producción se recomienda usar Hilt o Koin para gestionar las dependencias.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Construcción manual del grafo de dependencias
        val database = TareaDatabase.getInstance(applicationContext)
        val repository = TareaRepositoryImpl(database.tareaDao())
        val useCases = TareaUseCases(
            obtenerTareasPendientes = ObtenerTareasPendientesUseCase(repository),
            obtenerTareasCompletadas = ObtenerTareasCompletadasUseCase(repository),
            agregarTarea = AgregarTareaUseCase(repository),
            marcarTareaCompletada = MarcarTareaCompletadaUseCase(repository),
            eliminarTarea = EliminarTareaUseCase(repository)
        )
        val viewModelFactory = TareaViewModelFactory(useCases)

        setContent {
            TaskAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: TareaViewModel = viewModel(factory = viewModelFactory)
                    AppNavGraph(viewModel = viewModel)
                }
            }
        }
    }
}