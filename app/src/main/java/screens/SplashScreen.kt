package com.example.shoeapp.screens

import android.os.Handler
import android.os.Looper
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.shoeapp.R
import com.example.shoeapp.navigation.Screen
import kotlinx.coroutines.delay
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background


@Composable
fun SplashScreen(navController: NavController) {
    // Launch effect to navigate after 3 seconds
    LaunchedEffect(true) {
        delay(3000)
        navController.navigate(Screen.Login.route) {
            popUpTo(0) // clears splash from backstack
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF9DBBFA)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Shoe Logo",
            modifier = Modifier.size(280.dp)
        )
    }
}
