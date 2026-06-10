package com.example.clothesapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.clothesapp.model.CartItem
import com.example.clothesapp.model.DummyData
import com.example.clothesapp.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CartViewModel : ViewModel() {

    private val _cartItems = MutableStateFlow<List<CartItem>>(DummyData.initialCartItems)
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    // ── Computed helpers (called from composables during recomposition) ──────

    fun getCartItemCount(): Int = _cartItems.value.sumOf { it.quantity }

    fun getSubtotal(): Double = _cartItems.value.sumOf { it.product.price * it.quantity }

    fun getTotal(): Double = getSubtotal() // Shipping is FREE

    fun isInCart(productId: Int): Boolean =
        _cartItems.value.any { it.product.id == productId }

    // ── Mutations ─────────────────────────────────────────────────────────────

    fun addToCart(product: Product) {
        val current = _cartItems.value.toMutableList()
        val idx     = current.indexOfFirst { it.product.id == product.id }
        if (idx >= 0) {
            current[idx] = current[idx].copy(quantity = current[idx].quantity + 1)
        } else {
            current.add(CartItem(product = product, quantity = 1))
        }
        _cartItems.value = current
    }

    fun incrementQuantity(productId: Int) = updateCart { list ->
        val idx = list.indexOfFirst { it.product.id == productId }
        if (idx >= 0) list[idx] = list[idx].copy(quantity = list[idx].quantity + 1)
    }

    fun decrementQuantity(productId: Int) = updateCart { list ->
        val idx = list.indexOfFirst { it.product.id == productId }
        if (idx >= 0) {
            if (list[idx].quantity > 1) {
                list[idx] = list[idx].copy(quantity = list[idx].quantity - 1)
            } else {
                list.removeAt(idx)
            }
        }
    }

    fun removeFromCart(productId: Int) {
        _cartItems.value = _cartItems.value.filter { it.product.id != productId }
    }

    private fun updateCart(action: (MutableList<CartItem>) -> Unit) {
        val mutable = _cartItems.value.toMutableList()
        action(mutable)
        _cartItems.value = mutable
    }
}
