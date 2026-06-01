package ni.edu.uam.materiasapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ni.edu.uam.materiasapp.data.model.Materia
import ni.edu.uam.materiasapp.viewModel.MateriaViewModel
import ni.edu.uam.materiasapp.viewModel.UiState

@Composable
fun MateriaScreen(
    materiaViewModel: MateriaViewModel = viewModel()
) {
    val uiState by materiaViewModel.uiState.collectAsState()

    Scaffold { paddingValues ->
        when (val state = uiState) {
            is UiState.Loading -> {
                LoadingContent(paddingValues)
            }

            is UiState.Success -> {
                MateriasContent(
                    materias = state.materias,
                    paddingValues = paddingValues
                )
            }

            is UiState.Error -> {
                ErrorContent(
                    message = state.message,
                    paddingValues = paddingValues
                )
            }
        }
    }
}

@Composable
fun LoadingContent(paddingValues: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator()
        Text(
            text = "Cargando materias...",
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}

@Composable
fun MateriasContent(
    materias: List<Materia>,
    paddingValues: PaddingValues
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Lista de materias",
                style = MaterialTheme.typography.headlineSmall
            )
        }

        items(materias) { materia ->
            MateriaCard(materia = materia)
        }
    }
}

@Composable
fun MateriaCard(materia: Materia) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = materia.nombre,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = materia.descripcion,
                modifier = Modifier.padding(top = 4.dp)
            )

            Text(
                text = "Créditos: ${materia.creditos}",
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun ErrorContent(
    message: String,
    paddingValues: PaddingValues
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.error
        )
    }
}