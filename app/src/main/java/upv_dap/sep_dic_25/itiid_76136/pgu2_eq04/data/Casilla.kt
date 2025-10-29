package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data

data class Casilla(
    val x: Int = 0,
    val y: Int = 0,
    val multiplicadorLetra: Int = 1,
    val multiplicadorPalabra: Int = 1,
    var ficha: Ficha? = null
) {
    constructor() : this(0, 0, 1, 1, null)

    companion object {
        fun crearTableroVacio(): List<List<Casilla>> {
            val tablero = mutableListOf<MutableList<Casilla>>()
            for (i in 0 until 15) {
                val fila = mutableListOf<Casilla>()
                for (j in 0 until 15) {
                    fila.add(Casilla(x = i, y = j))
                }
                tablero.add(fila)
            }
            tablero[7][7] = Casilla(x=7, y=7, multiplicadorPalabra = 2)
            tablero[0][0] = Casilla(x=0, y=0, multiplicadorPalabra = 3)
            tablero[0][7] = Casilla(x=0, y=7, multiplicadorPalabra = 3)
            tablero[7][0] = Casilla(x=7, y=0, multiplicadorPalabra = 3)
            tablero[14][0] = Casilla(x=14, y=0, multiplicadorPalabra = 3)
            tablero[0][14] = Casilla(x=0, y=14, multiplicadorPalabra = 3)
            tablero[14][7] = Casilla(x=14, y=7, multiplicadorPalabra = 3)
            tablero[7][14] = Casilla(x=7, y=14, multiplicadorPalabra = 3)
            tablero[14][14] = Casilla(x=14, y=14, multiplicadorPalabra = 3)

            tablero[1][5] = Casilla(x=1, y=5, multiplicadorLetra = 3)
            tablero[1][9] = Casilla(x=1, y=9, multiplicadorLetra = 3)
            tablero[5][1] = Casilla(x=5, y=1, multiplicadorLetra = 3)
            tablero[5][5] = Casilla(x=5, y=5, multiplicadorLetra = 3)
            tablero[5][9] = Casilla(x=5, y=9, multiplicadorLetra = 3)
            tablero[5][13] = Casilla(x=5, y=13, multiplicadorLetra = 3)
            tablero[9][1] = Casilla(x=9, y=1, multiplicadorLetra = 3)
            tablero[9][5] = Casilla(x=9, y=5, multiplicadorLetra = 3)
            tablero[9][9] = Casilla(x=9, y=9, multiplicadorLetra = 3)
            tablero[9][13] = Casilla(x=9, y=13, multiplicadorLetra = 3)
            tablero[13][5] = Casilla(x=13, y=5, multiplicadorLetra = 3)
            tablero[13][9] = Casilla(x=13, y=9, multiplicadorLetra = 3)

            tablero[1][1] = Casilla(x=1, y=1, multiplicadorPalabra = 2)
            tablero[2][2] = Casilla(x=2, y=2, multiplicadorPalabra = 2)
            tablero[3][3] = Casilla(x=3, y=3, multiplicadorPalabra = 2)
            tablero[4][4] = Casilla(x=4, y=4, multiplicadorPalabra = 2)
            tablero[1][13] = Casilla(x=1, y=13, multiplicadorPalabra = 2)
            tablero[2][12] = Casilla(x=2, y=12, multiplicadorPalabra = 2)
            tablero[3][11] = Casilla(x=3, y=11, multiplicadorPalabra = 2)
            tablero[4][10] = Casilla(x=4, y=10, multiplicadorPalabra = 2)
            tablero[13][1] = Casilla(x=13, y=1, multiplicadorPalabra = 2)
            tablero[12][2] = Casilla(x=12, y=2, multiplicadorPalabra = 2)
            tablero[11][3] = Casilla(x=11, y=3, multiplicadorPalabra = 2)
            tablero[10][4] = Casilla(x=10, y=4, multiplicadorPalabra = 2)
            tablero[13][13] = Casilla(x=13, y=13, multiplicadorPalabra = 2)
            tablero[12][12] = Casilla(x=12, y=12, multiplicadorPalabra = 2)
            tablero[11][11] = Casilla(x=11, y=11, multiplicadorPalabra = 2)
            tablero[10][10] = Casilla(x=10, y=10, multiplicadorPalabra = 2)


            return tablero
        }
    }
}