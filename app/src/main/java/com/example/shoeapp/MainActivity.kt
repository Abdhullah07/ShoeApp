package com.example.shoeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.compose.rememberNavController
import com.example.shoeapp.navigation.NavigationGraph
import com.example.shoeapp.ui.theme.ShoeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // 🌗 remember theme toggle
            var isDarkTheme by rememberSaveable { mutableStateOf(false) }

            ShoeAppTheme(darkTheme = isDarkTheme) {
                val navController = rememberNavController()
                NavigationGraph(navController = navController, toggleTheme = {
                    isDarkTheme = !isDarkTheme
                })
            }
        }
    }
}
