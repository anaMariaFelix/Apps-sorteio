package com.anamariafelix.appsorteiovariastelajetpackcompose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Sorteio3Screen() {

    val participantes = listOf(
        "Ana", "João", "Andrey", "Ismael","Luana","Welligton",
        "Manuela","Francisco","Andre","Fernanda","Arnaldo","Gildo",
        "Gilmar","Antonio","Maria","Rita"
    )

    var vencedores by remember { mutableStateOf(listOf<String>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Sorteio 3 Colocações", fontSize = 28.sp, color = Color(0xFF7C4DFF), fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))

        Text(
            "Competição com top 3.",
            fontSize = 17.sp,
            color = Color(0xFF7C4DFF),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp)) // 🔥 espaço entre os textos

        Text(
            "Lista de Participantes",
            fontSize = 20.sp,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(Color(0xFFF3EFFF))
                .padding(15.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(participantes.joinToString("\n"), fontSize = 18.sp)
        }

        Spacer(Modifier.height(15.dp))

        Text(
            "A premiação segue a ordem: 1º lugar, 2º lugar e 3º lugar.",
            fontSize = 15.sp,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                vencedores = participantes.shuffled().take(3)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .clip(RoundedCornerShape(12.dp))
        ) {
            Text("Sortear 3 vencedores",
                fontSize = 20.sp)
        }

        Spacer(Modifier.height(20.dp))

        if (vencedores.isNotEmpty()) {
            Text(
                "Vencedores:", fontSize = 20.sp, modifier = Modifier.padding(bottom = 8.dp), textAlign = TextAlign.Center)

            Column(
                modifier = Modifier
                    .wrapContentWidth()
                    .padding(horizontal = 8.dp),
                horizontalAlignment = Alignment.Start
            ) {
                vencedores.forEachIndexed { index, nome ->
                    Row(
                        modifier = Modifier.wrapContentWidth().padding(vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "${index + 1}º:", fontSize = 22.sp, color = Color(0xFF7C4DFF), modifier = Modifier.width(40.dp)
                        )
                        Text(
                            nome, fontSize = 22.sp, color = Color(0xFF7C4DFF)
                        )
                    }
                }
            }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Sorteio3ScreenPreview() {
    Sorteio3Screen()
}

