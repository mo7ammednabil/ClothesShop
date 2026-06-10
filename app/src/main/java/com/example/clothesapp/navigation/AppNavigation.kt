package com.example.clothesapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.clothesapp.model.DummyData
import com.example.clothesapp.ui.screens.CartScreen
import com.example.clothesapp.ui.screens.ProductDetailScreen
import com.example.clothesapp.ui.screens.SplashScreen
import com.example.clothesapp.ui.screens.StoreScreen
import com.example.clothesapp.viewmodel.CartViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    // Shared ViewModel
    val cartViewModel: CartViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        // Splash Screen
        composable(route = Screen.Splash.route) {
            SplashScreen(
                onNavigateToStore = {
                    navController.navigate(Screen.Store.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // Store Screen
        composable(route = Screen.Store.route) {
            StoreScreen(
                cartViewModel = cartViewModel,
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetail.createRoute(productId))
                },
                onNavigateToCart = {
                    navController.navigate(Screen.Cart.route)
                }
            )
        }

        // Product Detail Screen
        composable(route = Screen.ProductDetail.route) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")?.toIntOrNull()
            val product = DummyData.products.find { it.id == productId }

            if (product != null) {
                ProductDetailScreen(
                    product = product,
                    cartViewModel = cartViewModel,
                    onBack = { navController.navigateUp() },
                    onNavigateToCart = {
                        navController.navigate(Screen.Cart.route)
                    }
                )
            }
        }

        // Cart Screen
        composable(route = Screen.Cart.route) {
            CartScreen(
                cartViewModel = cartViewModel,
                onNavigateToStore = {
                    navController.navigate(Screen.Store.route) {
                        popUpTo(Screen.Store.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
