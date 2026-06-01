package ni.edu.uam.materiasapp.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ni.edu.uam.materiasapp.data.model.Materia
import ni.edu.uam.materiasapp.data.remote.RetrofitClient

sealed class UiState {
    object Loading : UiState()
    data class Success(val materias: List<Materia>) : UiState()
    data class Error(val message: String) : UiState()
}

class MateriaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        cargarMaterias()
    }

    private fun cargarMaterias() {
        viewModelScope.launch {
            try {
                val materias = RetrofitClient.api.getMaterias()
                _uiState.value = UiState.Success(materias)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(
                    "No se pudo conectar con el servidor.\n" +
                            "Verifique que la API esté activa y que el dispositivo esté en la misma red WiFi."
                )
            }
        }
    }
}