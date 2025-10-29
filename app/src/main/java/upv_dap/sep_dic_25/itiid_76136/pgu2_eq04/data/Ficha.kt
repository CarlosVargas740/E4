package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data

data class Ficha(
    val letra: String = " ",
    val valor: Int = 0,
    val esComodin: Boolean = false
) {
    constructor() : this(" ", 0, false)

    companion object {
        fun obtenerFichasIniciales(): List<Ficha> {
            val fichas = mutableListOf<Ficha>()
            repeat(12) { fichas.add(Ficha("A", 1)) }
            repeat(12) { fichas.add(Ficha("E", 1)) }
            repeat(9) { fichas.add(Ficha("O", 1)) }
            repeat(6) { fichas.add(Ficha("I", 1)) }
            repeat(6) { fichas.add(Ficha("S", 1)) }
            repeat(5) { fichas.add(Ficha("N", 1)) }
            repeat(5) { fichas.add(Ficha("R", 1)) }
            repeat(5) { fichas.add(Ficha("U", 1)) }
            repeat(5) { fichas.add(Ficha("D", 2)) }
            repeat(4) { fichas.add(Ficha("L", 1)) }
            repeat(4) { fichas.add(Ficha("T", 1)) }
            repeat(4) { fichas.add(Ficha("C", 3)) }
            repeat(3) { fichas.add(Ficha("M", 3)) }
            repeat(2) { fichas.add(Ficha("P", 3)) }
            repeat(2) { fichas.add(Ficha("B", 3)) }
            repeat(2) { fichas.add(Ficha("G", 2)) }
            repeat(2) { fichas.add(Ficha("H", 4)) }
            fichas.add(Ficha("F", 4))
            fichas.add(Ficha("V", 4))
            fichas.add(Ficha("Y", 4))
            fichas.add(Ficha("Q", 5))
            fichas.add(Ficha("K", 8))
            fichas.add(Ficha("W", 8))
            fichas.add(Ficha("X", 8))
            fichas.add(Ficha("Z", 10))
            repeat(2) { fichas.add(Ficha(" ", 0, true)) }

            return fichas.shuffled()
        }
    }
}