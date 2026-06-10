package com.example.clothesapp.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Store  : Screen("store")
    data object Cart   : Screen("cart")
    data object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: Int) = "product_detail/$productId"
    }
}
