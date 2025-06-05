package com.example.shoeapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.shoeapp.screens.*

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object Home : Screen("home")
    object Shop : Screen("shop")
    object Cart : Screen("cart")
    object Profile : Screen("profile")
}

@Composable
fun NavigationGraph(navController: NavHostController, toggleTheme: () -> Unit)
 {
    // ✅ ViewModel must be created inside the @Composable function
    val cartViewModel: CartViewModel = viewModel()

    NavHost(navController, startDestination = Screen.Splash.route) {

        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(
            "details/{name}/{image}/{price}/{desc}",
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val image = backStackEntry.arguments?.getString("image")?.toIntOrNull() ?: 0
            val price = backStackEntry.arguments?.getString("price") ?: ""
            val desc = backStackEntry.arguments?.getString("desc") ?: ""

            ShoeDetailScreen(navController, name, image, price, desc)
        }

        // Auth Screens
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.Signup.route) {
            SignupScreen(navController)
        }

        // Main Screens
        composable(Screen.Home.route) {
            MainScreen(navController, Screen.Home.route) {
                HomeScreen(navController)
            }
        }

        composable(Screen.Shop.route) {
            MainScreen(navController, Screen.Shop.route) {
                ShopScreen(navController, cartViewModel)
            }
        }
        composable(Screen.Cart.route) {
            MainScreen(navController, Screen.Cart.route) {
                CartScreen(navController, cartViewModel)
            }
        }
        composable(Screen.Profile.route) {
            MainScreen(navController, Screen.Profile.route) {
                ProfileScreen(navController, toggleTheme)
            }
        }
    }
}
