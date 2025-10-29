package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data.Ficha
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data.Juego
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data.Jugador
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

val currentUserId = "user_${(0..1000).random()}"
val currentUserName = "Jugador ${currentUserId.substringAfter('_')}"


class ScrabbleViewModel : ViewModel() {

    private val database = FirebaseDatabase.getInstance().reference

    private val _juegoState = MutableStateFlow<Juego?>(null)
    val juegoState: StateFlow<Juego?> = _juegoState

    private val _jugadorActual = MutableStateFlow<Jugador?>(null)
    val jugadorActual: StateFlow<Jugador?> = _jugadorActual

    private val _fichasEnManoSeleccionadas = MutableStateFlow<List<Ficha>>(emptyList())
    val fichasEnManoSeleccionadas: StateFlow<List<Ficha>> = _fichasEnManoSeleccionadas

    private var juegoRef = database.child("juegos")
    private var juegoListener: ValueEventListener? = null


    fun crearJuego(gameId: String) {
        viewModelScope.launch {
            val nuevoJuego = Juego(
                id = gameId,
                hostId = currentUserId,
                estadoJuego = Juego.EstadoJuego.ESPERANDO_JUGADORES
            )
            val hostJugador = Jugador(id = currentUserId, nombre = currentUserName, estaListo = false)
            val jugadoresMap = mapOf(currentUserId to hostJugador)
            val juegoConHost = nuevoJuego.copy(jugadores = jugadoresMap)

            juegoRef.child(gameId).setValue(juegoConHost)
                .addOnSuccessListener {
                    _juegoState.value = juegoConHost
                    escucharCambiosJuego(gameId)
                }
                .addOnFailureListener {
                }
        }
    }

    fun unirseAJuego(gameId: String) {
        viewModelScope.launch {
            juegoRef.child(gameId).get().addOnSuccessListener { dataSnapshot ->
                val juegoExistente = dataSnapshot.getValue(Juego::class.java)
                if (juegoExistente != null && juegoExistente.jugadores.size < 4) {
                    val nuevoJugador = Jugador(id = currentUserId, nombre = currentUserName, estaListo = false)
                    val jugadoresActualizados = juegoExistente.jugadores.toMutableMap()
                    jugadoresActualizados[currentUserId] = nuevoJugador
                    val juegoActualizado = juegoExistente.copy(jugadores = jugadoresActualizados)

                    juegoRef.child(gameId).setValue(juegoActualizado)
                        .addOnSuccessListener {
                            _juegoState.value = juegoActualizado
                            escucharCambiosJuego(gameId)
                        }
                        .addOnFailureListener {
                        }
                } else {
                }
            }.addOnFailureListener {
            }
        }
    }

    private fun escucharCambiosJuego(gameId: String) {
        juegoListener?.let { juegoRef.child(gameId).removeEventListener(it) }

        juegoListener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val juego = snapshot.getValue(Juego::class.java)
                _juegoState.value = juego
                _jugadorActual.value = juego?.jugadores?.get(currentUserId)
            }

            override fun onCancelled(error: DatabaseError) {
            }
        }
        juegoRef.child(gameId).addValueEventListener(juegoListener!!)
    }

    fun setJugadorListo(gameId: String, jugadorId: String, estaListo: Boolean) {
        viewModelScope.launch {
            juegoRef.child(gameId).child("jugadores").child(jugadorId).child("estaListo").setValue(estaListo)
        }
    }

    fun iniciarJuego(gameId: String) {
        viewModelScope.launch {
            val juego = _juegoState.value ?: return@launch
            if (juego.estadoJuego == Juego.EstadoJuego.ESPERANDO_JUGADORES && juego.jugadores.size > 1 && juego.jugadores.all { it.value.estaListo }) {
                var bolsaFichas = Ficha.obtenerFichasIniciales().toMutableList()
                val jugadoresActualizados = juego.jugadores.toMutableMap()

                jugadoresActualizados.forEach { (id, jugador) ->
                    val fichasJugador = mutableListOf<Ficha>()
                    repeat(7) {
                        if (bolsaFichas.isNotEmpty()) {
                            fichasJugador.add(bolsaFichas.removeAt(0))
                        }
                    }
                    jugadoresActualizados[id] = jugador.copy(fichasEnMano = fichasJugador)
                }

                val primerTurnoId = jugadoresActualizados.keys.random()

                val juegoIniciado = juego.copy(
                    estadoJuego = Juego.EstadoJuego.EN_CURSO,
                    bolsaFichas = bolsaFichas,
                    jugadores = jugadoresActualizados,
                    turnoActualJugadorId = primerTurnoId
                )

                juegoRef.child(gameId).setValue(juegoIniciado)
                    .addOnSuccessListener {}
                    .addOnFailureListener {}
            }
        }
    }

    fun toggleFichaSeleccionada(ficha: Ficha) {
        val currentSelections = _fichasEnManoSeleccionadas.value.toMutableList()
        if (currentSelections.contains(ficha)) {
            currentSelections.remove(ficha)
        } else {
            currentSelections.add(ficha)
        }
        _fichasEnManoSeleccionadas.value = currentSelections
    }

    fun colocarPalabra(gameId: String, palabrasPropuestas: Map<Pair<Int,Int>, Ficha>) {
        viewModelScope.launch {
            val juego = _juegoState.value ?: return@launch
            val jugador = _jugadorActual.value ?: return@launch

            if (juego.turnoActualJugadorId != jugador.id) {
                return@launch
            }

            val tableroActualizado = juego.tablero.toMutableList().map { it.toMutableList() }
            val fichasUsadas = mutableListOf<Ficha>()

            palabrasPropuestas.forEach { (pos, ficha) ->
                tableroActualizado[pos.first][pos.second].ficha = ficha
                fichasUsadas.add(ficha)
            }

            val manoActualizada = jugador.fichasEnMano.toMutableList()
            fichasUsadas.forEach { fichaUsada ->
                val index = manoActualizada.indexOfFirst { it == fichaUsada }
                if (index != -1) {
                    manoActualizada.removeAt(index)
                }
            }

            val bolsaActualizada = juego.bolsaFichas.toMutableList()
            val nuevasFichas = mutableListOf<Ficha>()
            repeat(fichasUsadas.size) {
                if (bolsaActualizada.isNotEmpty()) {
                    nuevasFichas.add(bolsaActualizada.removeAt(0))
                }
            }
            manoActualizada.addAll(nuevasFichas)

            val nuevoPuntaje = jugador.puntaje + 10

            val jugadoresActualizados = juego.jugadores.toMutableMap()
            jugadoresActualizados[jugador.id] = jugador.copy(
                fichasEnMano = manoActualizada,
                puntaje = nuevoPuntaje
            )

            val siguienteJugadorId = getSiguienteJugadorId(juego.jugadores.keys.toList(), jugador.id)

            val juegoActualizado = juego.copy(
                tablero = tableroActualizado,
                bolsaFichas = bolsaActualizada,
                jugadores = jugadoresActualizados,
                turnoActualJugadorId = siguienteJugadorId,
                ultimaPalabraJugada = palabrasPropuestas.values.joinToString("") { it.letra.toString() },
                ultimoPuntajeObtenido = 10
            )

            juegoRef.child(gameId).setValue(juegoActualizado)
        }
    }

    private fun getSiguienteJugadorId(jugadorIds: List<String>, actualJugadorId: String): String {
        val currentIndex = jugadorIds.indexOf(actualJugadorId)
        val nextIndex = (currentIndex + 1) % jugadorIds.size
        return jugadorIds[nextIndex]
    }


    override fun onCleared() {
        super.onCleared()
        val gameId = _juegoState.value?.id
        if (gameId != null && juegoListener != null) {
            juegoRef.child(gameId).removeEventListener(juegoListener!!)
        }
    }
}