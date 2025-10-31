package com.example.testing

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {
    private lateinit var userRepository : UserRepository
    private lateinit var loginViewModel : LoginViewModel

    private val standardTestDispatcher = StandardTestDispatcher()


    @Before
    fun setUp(){
        Dispatchers.setMain(standardTestDispatcher)
        userRepository = mock(UserRepository::class.java)
        loginViewModel = LoginViewModel(userRepository)
    }

    @Test
    fun `login invocation set loginState to Loading`(){
        loginViewModel.login("username", "password")
        assert(loginViewModel.loginState == "Loading")
    }

    @Test
    fun `Repo returns true sets loginState to Success`() = runTest{
        whenever(userRepository.login("username", "password")).thenReturn(true)
        loginViewModel.login("username", "password")
        advanceUntilIdle()
        assert(loginViewModel.loginState == "Success")
    }


    @Test
    fun `Repo returns false sets loginsate to Error`() = runTest{
        whenever(userRepository.login("username","password")).thenReturn(false)
        loginViewModel.login("username","password")
        advanceUntilIdle()
        assert(loginViewModel.loginState == "Error")
    }

    @Test
    fun `Repo login called once`() = runTest{
        runBlocking(){
            whenever(userRepository.login("username","password")).thenReturn(true)
        }
        loginViewModel.login("username","password")
        advanceUntilIdle()
        verify(userRepository, times(1)).login("username","password")
    }
}