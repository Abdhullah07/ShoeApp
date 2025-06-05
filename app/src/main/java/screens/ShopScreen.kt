package com.example.shoeapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.shoeapp.R
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background


data class Shoe(
    val name: String,
    val image: Int,
    val price: String,
    val description: String
)

@Composable
fun ShopScreen(navController: NavController, cartViewModel: CartViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val products = listOf(
        Shoe("Averin Air Max", R.drawable.shoe1, "129.99", "Soft, comfy, and built to move."),
        Shoe("Averin Ultraboost", R.drawable.shoe2, "149.99", "Responsive midsole and snug fit for running."),
        Shoe("Averin Rider", R.drawable.shoe3, "89.99", "Retro style with modern comfort for daily wear."),
        Shoe("Averin Classic", R.drawable.shoe4, "109.99", "Classic look, perfect for casual outings."),
        Shoe("Averin Runner", R.drawable.shoe5, "29.99", "Designed for speed and all-day comfort"),
        Shoe("Averin Flow", R.drawable.shoe6, "149.99", "Maximum cushioning with a sleek build"),
        Shoe("Averin Glide", R.drawable.shoe7, "89.99", "Lightweight, breathable, and urban-ready"),
        Shoe("Averin Core", R.drawable.shoe8, "109.99", "Bold styling with stable performance")

    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF9DBBFA))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(products.size) { index ->
            ShoeCard(
                product = products[index],
                onAddToCart = { cartViewModel.addToCart(products[index]) },
                onClickDetail = {
                    navController.navigate(
                        "details/${products[index].name}/${products[index].image}/${products[index].price}/${products[index].description}"
                    )
                }
            )
        }
    }
}

@Composable
fun ShoeCard(product: Shoe, onAddToCart: () -> Unit, onClickDetail: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClickDetail() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White // ✅ sets the background of the card to white
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(id = product.image),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally

            ) {
                Text(
                    product.name,
                    fontSize = 20.sp,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    "$${product.price}",
                    fontSize = 16.sp,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(onClick = onAddToCart) {
                    Text("Add to Cart")
                }

                Button(
                    onClick = { /* Buy Now click - optional */ },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    )
                ) {
                    Text("Buy Now")
                }
            }
        }
    }
}
