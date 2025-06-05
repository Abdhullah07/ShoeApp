package com.example.shoeapp.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.shoeapp.R
import com.example.shoeapp.navigation.Screen
import androidx.compose.foundation.layout.size




// Updated data class to support either vector icon or drawable image
data class BottomNavItem(
    val route: String,
    val icon: ImageVector? = null,
    val label: String,
    val imageRes: Int? = null
)

// Updated item list with shop icon as drawable image
val bottomNavItems = listOf(
    BottomNavItem(Screen.Home.route, Icons.Default.Home, "Home"),
    BottomNavItem(Screen.Shop.route, label = "Shop", imageRes = R.drawable.ic_store),
    BottomNavItem(Screen.Cart.route, Icons.Default.ShoppingCart, "Cart"),
    BottomNavItem(Screen.Profile.route, Icons.Default.Person, "Profile")
)

@Composable
fun MainScreen(
    navController: NavController,
    currentRoute: String,
    content: @Composable () -> Unit
) {
    Scaffold(
        bottomBar = {
            if (currentRoute in bottomNavItems.map { it.route }) {
                NavigationBar {
                    val currentBackStack = navController.currentBackStackEntryAsState().value
                    val current = currentBackStack?.destination?.route

                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            icon = {
                                if (item.icon != null) {
                                    Icon(item.icon, contentDescription = item.label)
                                } else if (item.imageRes != null) {
                                    Icon(
                                        painter = painterResource(id = item.imageRes),
                                        contentDescription = item.label,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            },
                            label = { Text(item.label) },
                            selected = current == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        },
        content = { innerPadding: PaddingValues ->
            Surface(modifier = Modifier.padding(innerPadding)) {
                content()
            }
        }
    )
}
