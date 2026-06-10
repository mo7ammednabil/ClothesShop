package com.example.clothesapp.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Badge
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clothesapp.R

/**
 * Reusable top app bar used across all screens.
 *
 * @param showBackButton   Show a back arrow (ProductDetail screen).
 * @param showMenuButton   Show a hamburger menu icon (Store / Cart screens).
 * @param onNavIconClick   Callback for the left navigation icon.
 * @param cartCount        Number badge to show on the cart icon (0 = hidden).
 * @param onCartClick      Callback when the cart icon is tapped.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EleganceTopBar(
    showBackButton: Boolean = false,
    showMenuButton: Boolean = false,
    onNavIconClick: () -> Unit = {},
    cartCount: Int = 0,
    onCartClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = stringResource(R.string.brand_name),
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                letterSpacing = 5.sp
            )
        },
        navigationIcon = {
            when {
                showBackButton -> IconButton(onClick = onNavIconClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back)
                    )
                }
                showMenuButton -> IconButton(onClick = onNavIconClick) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = stringResource(R.string.cd_menu)
                    )
                }
            }
        },
        actions = {
            Box {
                IconButton(onClick = onCartClick) {
                    Icon(
                        imageVector = Icons.Outlined.ShoppingBag,
                        contentDescription = stringResource(R.string.cd_cart),
                        modifier = Modifier.size(24.dp)
                    )
                }
                if (cartCount > 0) {
                    Badge(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 6.dp, end = 6.dp)
                    ) {
                        Text(
                            text = cartCount.coerceAtMost(99).toString(),
                            fontSize = 9.sp
                        )
                    }
                }
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor        = MaterialTheme.colorScheme.background,
            titleContentColor     = MaterialTheme.colorScheme.onBackground,
            navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
            actionIconContentColor     = MaterialTheme.colorScheme.onBackground
        )
    )
}
