package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data

data class Juego(
    val id: String = "",
    val jugadores: Map<String, Jugador> = emptyMap(),
    val tablero: List<List<Casilla>> = Casilla.crearTableroVacio(),
    val bolsaFichas: List<Ficha> = Ficha.obtenerFichasIniciales(),
    val turnoActualJugadorId: String = "",
    val estadoJuego: EstadoJuego = EstadoJuego.ESPERANDO_JUGADORES,
    val ultimaPalabraJugada: String? = null,
    val ultimoPuntajeObtenido: Int? = null,
    val hostId: String = ""
) {
    constructor() : this(
        "", emptyMap(), Casilla.crearTableroVacio(),
        Ficha.obtenerFichasIniciales(), "", EstadoJuego.ESPERANDO_JUGADORES, null, null, ""
    )

    enum class EstadoJuego {
        ESPERANDO_JUGADORES,
        EN_CURSO,
        FINALIZADO
    }
}