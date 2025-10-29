package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data.Juego
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.viewmodel.ScrabbleViewModel
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.viewmodel.currentUserId

@Composable
fun LobbyScreen(
    gameId: String,
    navController: NavController,
    viewModel: ScrabbleViewModel = viewModel()
) {
    val juego by viewModel.juegoState.collectAsState()
    val jugadorActual by viewModel.jugadorActual.collectAsState()

    LaunchedEffect(gameId) {
        if (viewModel.juegoState.value?.id != gameId) {
            viewModel.unirseAJuego(gameId)
        }
    }

    LaunchedEffect(juego?.estadoJuego) {
        if (juego?.estadoJuego == Juego.EstadoJuego.EN_CURSO) {
            navController.navigate("game/$gameId") {
                popUpTo("lobby/{gameId}") { inclusive = true }
            }
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Sala de Espera - ID: $gameId", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Text("Jugadores conectados:", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            juego?.jugadores?.values?.let { jugadores ->
                items(jugadores.toList()) { jugador ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(0.8f)
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(jugador.nombre)
                            if (jugador.estaListo) {
                                Icon(Icons.Default.Check, contentDescription = "Listo")
                            }
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        val hostId = juego?.hostId
        val esHost = hostId == currentUserId
        val todosListos = juego?.jugadores?.values?.all { it.estaListo } ?: false
        val minJugadores = (juego?.jugadores?.size ?: 0) >= 2


        if (jugadorActual != null && !jugadorActual!!.estaListo) {
            Button(
                onClick = { viewModel.setJugadorListo(gameId, currentUserId, true) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("¡Estoy Listo!")
            }
        } else if (jugadorActual != null && jugadorActual!!.estaListo) {
            Text("Esperando a otros jugadores...", style = MaterialTheme.typography.bodyLarge)
            if (esHost && minJugadores) {
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { viewModel.iniciarJuego(gameId) },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = todosListos
                ) {
                    Text("Iniciar Juego")
                }
            }
        }
    }
}