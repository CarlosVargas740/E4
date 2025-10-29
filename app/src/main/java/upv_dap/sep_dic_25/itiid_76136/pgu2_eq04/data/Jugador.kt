package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data

data class Jugador(
    val id: String = "",
    val nombre: String = "Jugador Anónimo",
    val puntaje: Int = 0,
    val fichasEnMano: List<Ficha> = emptyList(),
    val estaListo: Boolean = false
) {
    constructor() : this("", "", 0, emptyList(), false)
}