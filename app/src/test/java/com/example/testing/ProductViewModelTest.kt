package com.example.testing

import com.example.testing.example1.FakeUserRepository
import com.example.testing.example2.FakeProductRepo
import com.example.testing.example2.Product
import com.example.testing.example2.ProductViewModel
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

@OptIn(ExperimentalCoroutinesApi::class)
class ProductViewModelTest {

    private val standardTestDispatcher = StandardTestDispatcher()
    private lateinit var productViewModel: ProductViewModel
    private lateinit var productRepository: FakeProductRepo

    @Before
    fun setUp(){
        Dispatchers.setMain(standardTestDispatcher)
        productRepository = FakeProductRepo()
        productViewModel = ProductViewModel(productRepository)

    }

    @Test
    fun `loadProducts sets isLoading to true initially`() = runTest{
        productViewModel.loadProducts()
        runCurrent()
        assertTrue("isLoading should to be true initially",productViewModel.isLoading)
    }

    @Test
    fun `successful invocation of fetchProducts sets isLoading to false and errorMessage to null`() = runTest {
        productRepository.shouldReturnProducts=true
        productViewModel.loadProducts()
        advanceUntilIdle()
        assertEquals(listOf(Product("1", "Product 1", 10.0), Product("2", "Product 2", 20.0)), productViewModel.productList,"Product list should be same as sample products")
        assertFalse("isLoading should be false after successful invocation",productViewModel.isLoading)
        assertNull(productViewModel.errorMessage,"errorMessage should be null after successful invocation")
    }

    @Test
    fun `fetchProducts throws exception sets isLoading to false and errorMessage to Error`() = runTest {
        productRepository.shouldThrowError=true
        productViewModel.loadProducts()
        advanceUntilIdle()
        assertEquals(emptyList<Product>(),productViewModel.productList,"Product list should be empty in case of Exception")
        assertFalse("isLoading should be false in case of Exception",productViewModel.isLoading)
        assertEquals("Failed to load products",productViewModel.errorMessage,"errorMessage should be same as exception message")
    }

    @Test
    fun `fetchProducts was called once`() = runTest {
        productViewModel.loadProducts()
        advanceUntilIdle()
        assertEquals(1, productRepository.fetchProductsCallCount,"fetchProducts should be called once")
    }

    @After
    fun tearDown(){
        Dispatchers.resetMain()
    }
}