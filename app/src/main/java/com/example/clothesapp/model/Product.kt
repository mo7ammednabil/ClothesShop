package com.example.clothesapp.model

import androidx.annotation.DrawableRes

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String,
    @DrawableRes val imageRes: Int,
    val category: ProductCategory,
    val variant: String? = null,
    val rating: Float = 4.5f
)

enum class ProductCategory {
    ALL, MEN, WOMEN, SHOES, BAGS
}
