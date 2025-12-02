package com.anamariafelix.appsorteiovariastelajetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                bottomBar = {
                    BottomMenu(navController)
                }
            ) { padding ->
                Surface(modifier = Modifier.fillMaxSize()) {
                    NavGraph(navController = navController, paddingValues = padding)
                }
            }
        }
    }
}
