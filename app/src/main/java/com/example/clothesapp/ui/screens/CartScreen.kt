package com.example.clothesapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.clothesapp.R
import com.example.clothesapp.navigation.Screen
import com.example.clothesapp.ui.components.BottomNavBar
import com.example.clothesapp.ui.components.CartItemRow
import com.example.clothesapp.ui.components.EleganceTopBar
import com.example.clothesapp.viewmodel.CartViewModel

/**
 * Cart screen: list of cart items, order summary with subtotal / shipping / total,
 * and a "Proceed to Checkout" CTA button.
 */
@Composable
fun CartScreen(
    cartViewModel: CartViewModel,
    onNavigateToStore: () -> Unit
) {
    val cartItems by cartViewModel.cartItems.collectAsState()
    val cartCount  = cartItems.sumOf { it.quantity }
    val subtotal   = cartItems.sumOf { it.product.price * it.quantity }
    val total      = subtotal   // Shipping FREE

    Scaffold(
        topBar = {
            EleganceTopBar(
                showMenuButton = true,
                onNavIconClick = { /* drawer placeholder */ },
                cartCount      = cartCount,
                onCartClick    = { /* already on cart */ }
            )
        },
        bottomBar = {
            BottomNavBar(
                currentRoute = Screen.Cart.route,
                onHomeClick  = onNavigateToStore,
                onCartClick  = { /* already on cart */ }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->

        LazyColumn(
            modifier              = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding        = androidx.compose.foundation.layout.PaddingValues(
                horizontal = 16.dp, vertical = 12.dp
            ),
            verticalArrangement   = Arrangement.spacedBy(12.dp)
        ) {

            // ── Header ────────────────────────────────────────────────────────
            item {
                Row(
                    modifier              = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Text(
                        text       = stringResource(R.string.your_cart),
                        style      = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text  = "$cartCount ${stringResource(R.string.items)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // ── Cart item rows ────────────────────────────────────────────────
            items(cartItems, key = { it.product.id }) { cartItem ->
                CartItemRow(
                    cartItem    = cartItem,
                    onIncrement = { cartViewModel.incrementQuantity(cartItem.product.id) },
                    onDecrement = { cartViewModel.decrementQuantity(cartItem.product.id) },
                    onRemove    = { cartViewModel.removeFromCart(cartItem.product.id) }
                )
            }

            // ── Spacer between items and summary ──────────────────────────────
            item { Spacer(Modifier.height(8.dp)) }

            // ── Order summary ─────────────────────────────────────────────────
            item {
                OrderSummaryCard(
                    subtotal = subtotal,
                    total    = total
                )
            }
        }
    }
}

// ── Order Summary card ────────────────────────────────────────────────────────

@Composable
private fun OrderSummaryCard(
    subtotal: Double,
    total: Double,
    modifier: Modifier = Modifier
) {
    Card(
        modifier  = modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(20.dp),
        colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(
                text       = stringResource(R.string.order_summary),
                style      = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(Modifier.height(16.dp))

            // Subtotal
            SummaryRow(
                label = stringResource(R.string.subtotal),
                value = "$%.2f".format(subtotal)
            )

            Spacer(Modifier.height(12.dp))

            // Shipping
            SummaryRow(
                label     = stringResource(R.string.shipping),
                value     = stringResource(R.string.shipping_free),
                valueColor = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outline)
            Spacer(Modifier.height(16.dp))

            // Total
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text(
                    text       = stringResource(R.string.total),
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text       = "$%.2f".format(total),
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(20.dp))

            // Checkout button
            Button(
                onClick  = { /* UI-only MVP */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape    = RoundedCornerShape(30.dp),
                colors   = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor   = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(
                    text       = stringResource(R.string.proceed_to_checkout),
                    style      = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.width(8.dp))
                Icon(
                    imageVector        = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier           = Modifier.size(18.dp)
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text      = stringResource(R.string.secure_checkout_note),
                style     = MaterialTheme.typography.bodySmall,
                color     = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier  = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun SummaryRow(
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onBackground,
    modifier: Modifier = Modifier
) {
    Row(
        modifier              = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Text(
            text  = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text  = value,
            style = MaterialTheme.typography.bodyMedium,
            color = valueColor
        )
    }
}
