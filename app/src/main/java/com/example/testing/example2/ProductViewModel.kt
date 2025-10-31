package com.example.testing.example2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ProductViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    var productList: List<Product> = emptyList()
        private set

    var isLoading: Boolean = false
        private set

    var errorMessage: String? = null
        private set

    fun loadProducts() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                val products = repository.fetchProducts()
                productList = products
            } catch (e: Exception) {
                errorMessage = "Failed to load products"
            } finally {
                isLoading = false
            }
        }
    }
}
