package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data.Casilla
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data.Ficha
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data.Juego
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.components.CasillaComposable
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.components.FichaComposable
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.viewmodel.ScrabbleViewModel
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.viewmodel.currentUserId

@Composable
fun GameScreen(gameId: String, viewModel: ScrabbleViewModel) {
    val juego by viewModel.juegoState.collectAsState()
    val jugadorActual by viewModel.jugadorActual.collectAsState()
    val fichasEnManoSeleccionadas by viewModel.fichasEnManoSeleccionadas.collectAsState()

    val fichasEnEsperaDeColocacion = remember { mutableStateMapOf<Pair<Int, Int>, Ficha>() }

    LaunchedEffect(gameId) {
        if (juego?.id != gameId) {
            viewModel.unirseAJuego(gameId)
        }
    }

    if (juego == null || jugadorActual == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
            Text("Cargando juego...", modifier = Modifier.padding(top = 8.dp))
        }
        return
    }

    val jugadoresOrdenados = juego!!.jugadores.values.sortedBy { it.nombre }
    val esTurnoActual = juego!!.turnoActualJugadorId == currentUserId

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Turno de: ${juego!!.jugadores[juego!!.turnoActualJugadorId]?.nombre ?: "Nadie"}",
            style = MaterialTheme.typography.titleLarge
        )
        Text(
            text = "Fichas en bolsa: ${juego!!.bolsaFichas.size}",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            jugadoresOrdenados.forEach { jugador ->
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .padding(4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = jugador.nombre,
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            text = jugador.puntaje.toString() + " pts",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

        TableroScrabble(
            tablero = juego!!.tablero,
            onCasillaClick = { clickedCasilla ->
                if (esTurnoActual && fichasEnManoSeleccionadas.isNotEmpty()) {
                    val fichaParaColocar = fichasEnManoSeleccionadas.first()
                    val pos = Pair(clickedCasilla.x, clickedCasilla.y)
                    if (fichasEnEsperaDeColocacion[pos] == null && clickedCasilla.ficha == null) {
                        fichasEnEsperaDeColocacion[pos] = fichaParaColocar
                    } else if (fichasEnEsperaDeColocacion[pos] != null) {
                        fichasEnEsperaDeColocacion.remove(pos)
                    }
                }
            },
            fichasEnEspera = fichasEnEsperaDeColocacion
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Tus Fichas (${jugadorActual?.nombre})",
            style = MaterialTheme.typography.titleMedium
        )
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .background(Color.LightGray)
                .padding(4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            jugadorActual?.fichasEnMano?.let { fichas ->
                items(fichas) { ficha ->
                    Box(modifier = Modifier
                        .size(48.dp)
                        .clickable(enabled = esTurnoActual) {
                            if (esTurnoActual) {
                                viewModel.toggleFichaSeleccionada(ficha)
                            }
                        }
                    ) {
                        FichaComposable(
                            ficha = ficha,
                            isSelected = fichasEnManoSeleccionadas.contains(ficha)
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {
                    viewModel.colocarPalabra(gameId, fichasEnEsperaDeColocacion.toMap())
                    fichasEnEsperaDeColocacion.clear()
                },
                enabled = esTurnoActual && fichasEnEsperaDeColocacion.isNotEmpty()
            ) {
                Text("Colocar")
            }
            Button(onClick = {  }, enabled = esTurnoActual) {
                Text("Cambiar")
            }
            Button(onClick = {  }, enabled = esTurnoActual) {
                Text("Pasar")
            }
        }
    }
}

@Composable
fun TableroScrabble(
    tablero: List<List<Casilla>>,
    modifier: Modifier = Modifier.fillMaxWidth().aspectRatio(1f),
    onCasillaClick: (Casilla) -> Unit,
    fichasEnEspera: Map<Pair<Int, Int>, Ficha>
) {
    val gridSize = 15

    LazyVerticalGrid(
        columns = GridCells.Fixed(gridSize),
        modifier = modifier.background(Color.DarkGray)
    ) {
        itemsIndexed(tablero.flatten()) { index, casilla ->
            val fila = index / gridSize
            val col = index % gridSize
            val fichaEnEspera = fichasEnEspera[Pair(fila, col)]

            val casillaConFichaTemporal = if (fichaEnEspera != null) {
                casilla.copy(ficha = fichaEnEspera)
            } else {
                casilla
            }

            CasillaComposable(
                casilla = casillaConFichaTemporal,
                onCasillaClick = onCasillaClick
            )
        }
    }
}