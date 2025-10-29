package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.viewmodel.ScrabbleViewModel
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController, viewModel: ScrabbleViewModel = viewModel()) {
    var gameIdInput by remember { mutableStateOf("") }
    var showInfoDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Scrabble", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = gameIdInput,
            onValueChange = { gameIdInput = it },
            label = { Text("ID del Juego") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val newGameId = gameIdInput.ifBlank { UUID.randomUUID().toString().substring(0, 6).uppercase() }
                viewModel.crearJuego(newGameId)
                navController.navigate("lobby/$newGameId")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Crear Nuevo Juego")
        }
        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (gameIdInput.isNotBlank()) {
                    viewModel.unirseAJuego(gameIdInput)
                    navController.navigate("lobby/$gameIdInput")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = gameIdInput.isNotBlank()
        ) {
            Text("Unirse a Juego Existente")
        }

        Spacer(modifier = Modifier.weight(1f))

        IconButton(
            onClick = { showInfoDialog = true },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Icon(Icons.Filled.Info, contentDescription = "Información", modifier = Modifier.size(36.dp))
        }
    }

    if (showInfoDialog) {
        AlertDialog(
            onDismissRequest = { showInfoDialog = false },
            title = { Text("Integrantes") },
            text = {
                Column {
                    Text("Este proyecto fue desarrollado por:")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("1. MONCADA ORTIZ CARLOS GUILLERMO")
                    Text("2. SALAZAR MIRELES DAVID EDUARDO")
                    Text("3. VARGAS SALDIERNA CARLOS ADRIAN")
                    Text("4. SORIANO FRANCO JOSUE")
                }
            },
            confirmButton = {
                Button(onClick = { showInfoDialog = false }) {
                    Text("Cerrar")
                }
            }
        )
    }
}