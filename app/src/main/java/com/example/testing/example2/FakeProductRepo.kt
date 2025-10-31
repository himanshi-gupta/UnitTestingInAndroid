package com.example.testing.example2

import kotlinx.coroutines.delay

class FakeProductRepo : ProductRepository {

    var shouldReturnProducts = false
    var shouldThrowError = false
    var fetchProductsCallCount = 0
    val sampleProducts = listOf<Product>(Product("1", "Product 1", 10.0), Product("2", "Product 2", 20.0))


    override suspend fun fetchProducts(): List<Product> {
        fetchProductsCallCount++
        delay(1000)
        if (shouldThrowError) {
            throw Exception()
        }
        return if(shouldReturnProducts) sampleProducts else emptyList()
    }
}