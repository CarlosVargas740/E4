package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data.Casilla
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data.Ficha

@Composable
fun CasillaComposable(
    casilla: Casilla,
    modifier: Modifier = Modifier,
    onCasillaClick: (Casilla) -> Unit = {}
) {
    val backgroundColor = when {
        casilla.ficha != null -> Color.LightGray
        casilla.multiplicadorPalabra == 3 -> Color(0xFFC00000)
        casilla.multiplicadorPalabra == 2 -> Color(0xFFD97272)
        casilla.multiplicadorLetra == 3 -> Color(0xFF0070C0)
        casilla.multiplicadorLetra == 2 -> Color(0xFF72A8D9)
        casilla.x == 7 && casilla.y == 7 -> Color(0xFFFFD700)
        else -> Color(0xFFEDE0B4)
    }

    val textColor = when {
        casilla.multiplicadorPalabra == 3 || casilla.multiplicadorLetra == 3 -> Color.White
        else -> Color.DarkGray
    }

    val labelText = when {
        casilla.x == 7 && casilla.y == 7 && casilla.ficha == null -> "★"
        casilla.multiplicadorPalabra == 3 -> "3x Palabra"
        casilla.multiplicadorPalabra == 2 -> "2x Palabra"
        casilla.multiplicadorLetra == 3 -> "3x Letra"
        casilla.multiplicadorLetra == 2 -> "2x Letra"
        else -> ""
    }

    Box(
        modifier = modifier
            .aspectRatio(1f) // Para que sea cuadrada
            .border(BorderStroke(0.5.dp, Color.Gray))
            .background(backgroundColor)
            .clickable { onCasillaClick(casilla) },
        contentAlignment = Alignment.Center
    ) {
        if (casilla.ficha != null) {
            FichaComposable(ficha = casilla.ficha!!)
        } else {
            Text(
                text = labelText,
                color = textColor,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCasillaComposable() {
    MaterialTheme {
        CasillaComposable(casilla = Casilla(multiplicadorPalabra = 2))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCasillaConFicha() {
    MaterialTheme {
        CasillaComposable(casilla = Casilla(ficha = Ficha("A", 1)))
    }
}