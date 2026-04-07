package com.example.danza.presentation.ui


import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.danza.presentation.viewmodel.ProgresoUiState
import com.example.danza.presentation.viewmodel.ProgresoViewModel

@Composable
fun ProgresoScreen(
    viewModel: ProgresoViewModel = hiltViewModel(),
    estudianteId: String = "estudiante_123"
) {
    // La UI observa los cambios del ViewModel [cite: 74, 97]
    val state by viewModel.uiState.collectAsState()

    // Solicitamos los datos al iniciar la pantalla
    // LaunchedEffect(Unit) { viewModel.cargarProgreso(estudianteId) }

    when (state) {
        is ProgresoUiState.Loading -> {
            CircularProgressIndicator()
            Text("Cargando historial de danza...")
        }
        is ProgresoUiState.Empty -> {
            Text((state as ProgresoUiState.Empty).mensaje) // Muestra mensaje de vacío [cite: 96]
        }
        is ProgresoUiState.Success -> {
            val datos = (state as ProgresoUiState.Success).datos
            // Aquí iría un LazyColumn o RecyclerView mostrando los datos
            Text("Mostrando ${datos.size} registros de retroalimentación")
        }
        is ProgresoUiState.Error -> {
            Text("Ocurrió un error: ${(state as ProgresoUiState.Error).mensaje}")
        }
    }
}