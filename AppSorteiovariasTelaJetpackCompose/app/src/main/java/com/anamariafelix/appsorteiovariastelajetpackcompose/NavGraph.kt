package com.anamariafelix.appsorteiovariastelajetpackcompose


import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavGraph(navController: NavHostController, paddingValues: PaddingValues) {
    NavHost(
        navController = navController,
        startDestination = "sorteio1",
        modifier = Modifier.padding(paddingValues)
    ) {

        composable("sorteio1") {
            Sorteio1Screen()
        }

        composable("sorteio3") {
            Sorteio3Screen()
        }
    }
}
