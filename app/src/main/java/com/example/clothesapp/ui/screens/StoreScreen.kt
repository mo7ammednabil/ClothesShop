package com.example.clothesapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.clothesapp.R
import com.example.clothesapp.model.ProductCategory
import com.example.clothesapp.navigation.Screen
import com.example.clothesapp.ui.components.BottomNavBar
import com.example.clothesapp.ui.components.EleganceTopBar
import com.example.clothesapp.ui.components.ProductCard
import com.example.clothesapp.viewmodel.CartViewModel
import com.example.clothesapp.viewmodel.StoreViewModel

/**
 * Main store screen with search, category filters, and a 2-column product grid.
 */
@Composable
fun StoreScreen(
    cartViewModel: CartViewModel,
    onProductClick: (Int) -> Unit,
    onNavigateToCart: () -> Unit
) {
    val storeViewModel: StoreViewModel = viewModel()

    val cartItems       by cartViewModel.cartItems.collectAsState()
    val searchQuery     by storeViewModel.searchQuery.collectAsState()
    val selectedCategory by storeViewModel.selectedCategory.collectAsState()
    val products        by storeViewModel.filteredProducts.collectAsState()

    val cartCount = cartItems.sumOf { it.quantity }

    Scaffold(
        topBar = {
            EleganceTopBar(
                showMenuButton = true,
                onNavIconClick = { /* drawer placeholder */ },
                cartCount      = cartCount,
                onCartClick    = onNavigateToCart
            )
        },
        bottomBar = {
            BottomNavBar(
                currentRoute = Screen.Store.route,
                onHomeClick  = { /* already home */ },
                onCartClick  = onNavigateToCart
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->

        LazyVerticalGrid(
            columns              = GridCells.Fixed(2),
            modifier             = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(
                start = 16.dp,
                top = 0.dp,
                end = 16.dp,
                bottom = 20.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement  = Arrangement.spacedBy(12.dp)
        ) {

            // ── Search bar ────────────────────────────────────────────────────
            item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
                StoreSearchBar(
                    query         = searchQuery,
                    onQueryChange = storeViewModel::onSearchQueryChange,
                    modifier      = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp, bottom = 4.dp)
                )
            }

            // ── Category chips ────────────────────────────────────────────────
            item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
                CategoryFilterRow(
                    selectedCategory = selectedCategory,
                    onCategorySelect = storeViewModel::onCategorySelect
                )
            }

            // ── Product cards ─────────────────────────────────────────────────
            items(products, key = { it.id }) { product ->
                ProductCard(
                    product       = product,
                    onProductClick = { onProductClick(product.id) },
                    onAddToCart   = { cartViewModel.addToCart(product) }
                )
            }
        }
    }
}

// ── Search bar ────────────────────────────────────────────────────────────────

@Composable
private fun StoreSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value             = query,
        onValueChange     = onQueryChange,
        modifier          = modifier,
        singleLine        = true,
        leadingIcon       = {
            Icon(
                imageVector        = Icons.Default.Search,
                contentDescription = null,
                tint               = MaterialTheme.colorScheme.onSurfaceVariant
            )
        },
        placeholder       = {
            Text(
                text  = stringResource(R.string.search_placeholder),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        },
        shape             = RoundedCornerShape(14.dp),
        colors            = TextFieldDefaults.colors(
            focusedContainerColor   = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            focusedIndicatorColor   = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor  = Color.Transparent
        )
    )
}

// ── Category filter chips ─────────────────────────────────────────────────────

@Composable
private fun CategoryFilterRow(
    selectedCategory: ProductCategory,
    onCategorySelect: (ProductCategory) -> Unit
) {
    val categories = ProductCategory.entries

    LazyRow(
        contentPadding        = PaddingValues(horizontal = 0.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories.size) { index ->
            val category   = categories[index]
            val isSelected = category == selectedCategory
            val label      = stringResource(categoryStringRes(category))

            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primary
                        else Color.Transparent
                    )
                    .border(
                        width  = 1.dp,
                        color  = if (isSelected) Color.Transparent
                                 else MaterialTheme.colorScheme.outline,
                        shape  = CircleShape
                    )
                    .clickable { onCategorySelect(category) }
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text      = label,
                    style     = MaterialTheme.typography.labelLarge,
                    fontWeight= FontWeight.Medium,
                    color     = if (isSelected) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}

private fun categoryStringRes(category: ProductCategory): Int = when (category) {
    ProductCategory.ALL   -> R.string.category_all
    ProductCategory.MEN   -> R.string.category_men
    ProductCategory.WOMEN -> R.string.category_women
    ProductCategory.SHOES -> R.string.category_shoes
    ProductCategory.BAGS  -> R.string.category_bags
}
