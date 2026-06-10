package com.example.clothesapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.clothesapp.model.DummyData
import com.example.clothesapp.model.Product
import com.example.clothesapp.model.ProductCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class StoreViewModel : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow(ProductCategory.ALL)
    val selectedCategory: StateFlow<ProductCategory> = _selectedCategory.asStateFlow()

    private val _filteredProducts = MutableStateFlow(DummyData.products)
    val filteredProducts: StateFlow<List<Product>> = _filteredProducts.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        applyFilters()
    }

    fun onCategorySelect(category: ProductCategory) {
        _selectedCategory.value = category
        applyFilters()
    }

    private fun applyFilters() {
        val query    = _searchQuery.value
        val category = _selectedCategory.value
        _filteredProducts.value = DummyData.products.filter { product ->
            val matchesCategory = category == ProductCategory.ALL || product.category == category
            val matchesSearch   = query.isBlank() || product.name.contains(query, ignoreCase = true)
            matchesCategory && matchesSearch
        }
    }
}
