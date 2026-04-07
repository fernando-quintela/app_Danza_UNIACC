package com.example.danza.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.danza.domain.model.RetroalimentacionArtistica
import com.example.danza.domain.repository.DanzaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

// Estados de la UI [cite: 95, 96, 97]
sealed class ProgresoUiState {
    object Loading : ProgresoUiState()
    data class Success(val datos: List<RetroalimentacionArtistica>) : ProgresoUiState()
    data class Empty(val mensaje: String) : ProgresoUiState()
    data class Error(val mensaje: String) : ProgresoUiState()
}

@HiltViewModel
class ProgresoViewModel @Inject constructor(
    private val repository: DanzaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProgresoUiState>(ProgresoUiState.Loading)
    val uiState: StateFlow<ProgresoUiState> = _uiState // La UI observa esto

    fun cargarProgreso(estudianteId: String) {
        // Lanzamos la corrutina en IO para operaciones de datos [cite: 92]
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = ProgresoUiState.Loading

            repository.getProgresoHistorico(estudianteId)
                .catch { e ->
                    _uiState.value = ProgresoUiState.Error(e.message ?: "Error desconocido")
                }
                .collect { progreso ->
                    if (progreso.isEmpty()) {
                        // Reacción si aún no hay datos [cite: 95, 96]
                        _uiState.value = ProgresoUiState.Empty("Aún no hay datos descargados o registrados en danza contemporánea.")
                    } else {
                        _uiState.value = ProgresoUiState.Success(progreso)
                    }
                }
        }
    }
}