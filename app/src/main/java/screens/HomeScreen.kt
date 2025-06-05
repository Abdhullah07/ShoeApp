package com.example.shoeapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import android.content.res.Configuration


@Composable
fun ShoeProductCard(
    product: Shoe,
    onAddToCart: () -> Unit,
    onViewDetails: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE) 240.dp else 280.dp),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = product.image),
                    contentDescription = product.name,
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(6.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(product.name, fontSize = 16.sp, style = MaterialTheme.typography.titleMedium)
                Text(product.price, fontSize = 14.sp, color = Color.Black)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Button(
                    onClick = onViewDetails,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    )
                ) {
                    Text(text = "View", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun HomeScreen(navController: NavController) {
    val newArrivals = listOf(
        Shoe("Averin Runner", R.drawable.shoe5, "$129.99", "Designed for speed and all-day comfort"),
        Shoe("Averin Flow", R.drawable.shoe6, "$149.99", "Maximum cushioning with a sleek build"),
        Shoe("Averin Glide", R.drawable.shoe7, "$89.99", "Lightweight, breathable, and urban-ready"),
        Shoe("Averin Core", R.drawable.shoe8, "$109.99", "Bold styling with stable performance")
    )

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF9DBBFA))
            .padding(16.dp)
    ) {
        // ✅ FIXED: Explicitly use the BoxWithConstraints receiver scope
        val screenWidth = this.maxWidth
        val screenHeight = this.maxHeight

        // ✅ RESPONSIVE: More columns in landscape/wider screens
        val columns = when {
            screenWidth > 900.dp -> 4  // Very wide screens (tablets in landscape)
            screenWidth > 600.dp -> 3  // Wide screens (tablets, landscape phones)
            else -> 2               // Normal portrait phones
        }

        Column {
            // ✅ RESPONSIVE LOGO SECTION
            val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
            val logoSize = if (isLandscape) 120.dp else 200.dp
            val headerSpacing = if (isLandscape) 16.dp else 32.dp

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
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
                    // ✅ FIXED: Always show the slogan text
                    Text(
                        text = "Where Comfort Meets Confidence",
                        fontSize = if (isLandscape) 16.sp else 19.sp,
                        modifier = Modifier.offset(y = (-16).dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(headerSpacing))

            Text(
                text = "New Arrivals",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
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