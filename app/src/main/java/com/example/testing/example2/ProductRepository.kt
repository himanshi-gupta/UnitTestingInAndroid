package com.example.testing.example2

interface ProductRepository {
    suspend fun fetchProducts(): List<Product>
}
