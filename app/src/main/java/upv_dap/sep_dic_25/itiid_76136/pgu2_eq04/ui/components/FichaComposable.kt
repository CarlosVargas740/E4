package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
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
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.data.Ficha

@Composable
fun FichaComposable(
    ficha: Ficha,
    modifier: Modifier = Modifier,
    isSelected: Boolean = false
) {
    val backgroundColor = if (ficha.esComodin) Color(0xFFD9D9D9) else Color(0xFFFFFDD0)
    val borderColor = if (isSelected) Color.Blue else Color.Black
    val borderWidth = if (isSelected) 2.dp else 1.dp

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(2.dp)
            .background(backgroundColor, RoundedCornerShape(4.dp))
            .border(BorderStroke(borderWidth, borderColor), RoundedCornerShape(4.dp))
            .wrapContentSize(Alignment.Center)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text(
                text = if (ficha.esComodin) "?" else ficha.letra,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            if (!ficha.esComodin && ficha.valor > 0) {
                Text(
                    text = ficha.valor.toString(),
                    fontSize = 8.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.DarkGray,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFichaComposable() {
    MaterialTheme {
        FichaComposable(ficha = Ficha("A", 1))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFichaComodin() {
    MaterialTheme {
        FichaComposable(ficha = Ficha(esComodin = true))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFichaSeleccionada() {
    MaterialTheme {
        FichaComposable(ficha = Ficha("B", 3), isSelected = true)
    }
}