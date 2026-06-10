package com.example.clothesapp.model

import com.example.clothesapp.R

object DummyData {

    val products: List<Product> = listOf(
        Product(
            id = 1,
            name = "Urban Vest Outfit",
            price = 189.0,
            description = "A contemporary urban look featuring a sleek multi-pocket cargo vest layered over a premium oversized cream hoodie. Paired with tailored wide-leg charcoal trousers and clean white sneakers, this ensemble defines modern street sophistication.",
            imageRes = R.drawable.man,
            category = ProductCategory.MEN,
            variant = "Size M",
            rating = 4.6f
        ),
        Product(
            id = 2,
            name = "Atelier Loafers",
            price = 250.0,
            description = "Handcrafted from the finest Italian full-grain leather, these sophisticated slip-on loafers feature a streamlined silhouette with a subtle block heel. A timeless footwear staple that transitions effortlessly from boardroom meetings to evening outings.",
            imageRes = R.drawable.shows,
            category = ProductCategory.SHOES,
            variant = "Size 39",
            rating = 4.8f
        ),
        Product(
            id = 3,
            name = "Stella Maris Handbag",
            price = 420.0,
            description = "A timeless silhouette crafted from premium cream leather. This elegant handbag features hand-stitched detailing and a sophisticated gold-tone clasp, making it the perfect accessory for the modern woman.",
            imageRes = R.drawable.bag,
            category = ProductCategory.BAGS,
            variant = "Cream Leather",
            rating = 4.9f
        )
    )

    val initialCartItems: List<CartItem> = listOf(
        CartItem(product = products[2], quantity = 1), // Stella Maris Handbag
        CartItem(product = products[1], quantity = 1)  // Atelier Loafers
    )
}
