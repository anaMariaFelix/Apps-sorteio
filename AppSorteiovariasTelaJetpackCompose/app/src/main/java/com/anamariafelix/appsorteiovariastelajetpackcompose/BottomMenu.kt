package com.anamariafelix.appsorteiovariastelajetpackcompose

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun BottomMenu(navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(40.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = { navController.navigate("sorteio1") },
            modifier = Modifier.weight(1f)) {
            Text("Sorteio 1",
                fontSize = 18.sp)
        }

        Button(onClick = { navController.navigate("sorteio3") },
            modifier = Modifier.weight(1f)) {
            Text("Sorteio 3",
                fontSize = 18.sp)
        }
    }
}
