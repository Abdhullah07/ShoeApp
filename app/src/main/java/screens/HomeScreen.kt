package com.example.shoeapp.screens

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.shoeapp.R
import com.example.shoeapp.model.Shoe

@Composable
fun ShoeProductCard(
    product: Shoe,
    onAddToCart: () -> Unit,
    onViewDetails: () -> Unit
) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(
                if (isLandscape) 280.dp else 300.dp // Increased landscape height
            ),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(if (isLandscape) 8.dp else 12.dp), // Reduced padding in landscape
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Image section with proper sizing
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (isLandscape) 160.dp else 140.dp) // Adjusted image height
                    .clip(MaterialTheme.shapes.medium),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = product.image),
                    contentDescription = product.name,
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(4.dp),
                    contentScale = ContentScale.Fit
                )
            }

            // Text section with flexible spacing
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    product.name,
                    fontSize = if (isLandscape) 14.sp else 16.sp, // Smaller text in landscape
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = if (isLandscape) 1 else 2 // Limit lines in landscape
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "$${product.price}",
                    fontSize = if (isLandscape) 12.sp else 14.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Button section - always visible
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = onViewDetails,
                    modifier = Modifier
                        .fillMaxWidth(if (isLandscape) 0.8f else 0.6f)
                        .height(if (isLandscape) 36.dp else 40.dp), // Smaller button in landscape
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF3E5A9E),
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "View",
                        fontSize = if (isLandscape) 11.sp else 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun HomeScreen(navController: NavController) {
    val newArrivals = listOf(
        Shoe("Averin Runner", R.drawable.shoe5, "129.99", "Designed for speed and all-day comfort"),
        Shoe("Averin Flow", R.drawable.shoe6, "149.99", "Maximum cushioning with a sleek build"),
        Shoe("Averin Glide", R.drawable.shoe7, "89.99", "Lightweight, breathable, and urban-ready"),
        Shoe("Averin Core", R.drawable.shoe8, "109.99", "Bold styling with stable performance")
    )

    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(if (isLandscape) 8.dp else 16.dp) // Reduced padding in landscape
    ) {
        val screenWidth = this.maxWidth
        val columns = when {
            screenWidth > 900.dp -> if (isLandscape) 5 else 4 // More columns in landscape
            screenWidth > 600.dp -> if (isLandscape) 4 else 3
            else -> if (isLandscape) 3 else 2 // 3 columns in landscape, 2 in portrait
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .then(
                    if (isLandscape) {
                        Modifier.verticalScroll(rememberScrollState()) // Make scrollable in landscape
                    } else {
                        Modifier
                    }
                )
        ) {
            val logoSize = if (isLandscape) 190.dp else 200.dp
            val headerSpacing = if (isLandscape) 8.dp else 32.dp

            // Header section - Always vertical layout
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = if (isLandscape) 2.dp else 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = R.drawable.logo),
                        contentDescription = "Logo",
                        modifier = Modifier
                            .size(logoSize)
                            .clip(MaterialTheme.shapes.medium),
                        contentScale = ContentScale.Fit
                    )
                    Text(
                        text = "Where Comfort Meets Confidence",
                        fontSize = if (isLandscape) 18.sp else 19.sp,
                        modifier = Modifier.offset(y = if (isLandscape) (-8).dp else (-16).dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            Spacer(modifier = Modifier.height(headerSpacing))

            Text(
                text = "New Arrivals",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp),
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = if (isLandscape) 18.sp else 22.sp
            )

            Spacer(modifier = Modifier.height(if (isLandscape) 8.dp else 12.dp))

            // Grid section
            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                verticalArrangement = Arrangement.spacedBy(if (isLandscape) 12.dp else 16.dp),
                horizontalArrangement = Arrangement.spacedBy(if (isLandscape) 8.dp else 16.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .then(
                        if (isLandscape) {
                            Modifier.height(400.dp) // Fixed height in landscape to prevent scrolling issues
                        } else {
                            Modifier.fillMaxSize()
                        }
                    )
            ) {
                items(newArrivals) { product ->
                    ShoeProductCard(
                        product = product,
                        onAddToCart = { /* Optional */ },
                        onViewDetails = {
                            navController.navigate(
                                "details/${product.name}/${product.image}/${product.price}/${product.desc}"
                            )
                        }
                    )
                }
            }
        }
    }
}