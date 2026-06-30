package com.example.recompositionapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.recompositionapp.screens.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable("home") {
            HomeScreen(navController)
        }

        composable("cart") {
            CartScreen(navController)
        }

        composable("profile") {
            ProfileScreen()
        }

        composable("checkout") {
            CheckoutScreen(navController)
        }
    }
}