package com.example.clothesapp.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.clothesapp.R
import com.example.clothesapp.navigation.Screen

/**
 * Bottom navigation bar with Home and Cart tabs.
 *
 * @param currentRoute  Active route string (use Screen.X.route constants).
 * @param onHomeClick   Navigate to Store screen.
 * @param onCartClick   Navigate to Cart screen.
 */
@Composable
fun BottomNavBar(
    currentRoute: String,
    onHomeClick: () -> Unit,
    onCartClick: () -> Unit
) {
    val isHome = currentRoute == Screen.Store.route
    val isCart = currentRoute == Screen.Cart.route

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp
    ) {
        NavigationBarItem(
            selected  = isHome,
            onClick   = onHomeClick,
            icon      = {
                Icon(
                    imageVector = if (isHome) Icons.Filled.Home else Icons.Outlined.Home,
                    contentDescription = null
                )
            },
            label     = { Text(stringResource(R.string.nav_home)) },
            colors    = navItemColors()
        )
        NavigationBarItem(
            selected  = isCart,
            onClick   = onCartClick,
            icon      = {
                Icon(
                    imageVector = if (isCart) Icons.Filled.ShoppingBag else Icons.Outlined.ShoppingBag,
                    contentDescription = null
                )
            },
            label     = { Text(stringResource(R.string.nav_cart)) },
            colors    = navItemColors()
        )
    }
}

@Composable
private fun navItemColors() = NavigationBarItemDefaults.colors(
    selectedIconColor   = MaterialTheme.colorScheme.onBackground,
    selectedTextColor   = MaterialTheme.colorScheme.onBackground,
    indicatorColor      = MaterialTheme.colorScheme.primaryContainer,
    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
)
