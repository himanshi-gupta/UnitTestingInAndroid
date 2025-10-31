package com.example.testing

import com.example.testing.example1.FakeUserRepository
import com.example.testing.example1.LoginViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {
    private lateinit var userRepository : FakeUserRepository
    private lateinit var loginViewModel : LoginViewModel

    private val standardTestDispatcher = StandardTestDispatcher()


    @Before
    fun setUp(){
        Dispatchers.setMain(standardTestDispatcher)
        userRepository = FakeUserRepository()
        loginViewModel = LoginViewModel(userRepository)
    }

    @Test
    fun `login invocation set loginState to Loading`(){
        loginViewModel.login("username", "password")
        assert(loginViewModel.loginState == "Loading")
    }

    @Test
    fun `Repo returns true sets loginState to Success`() = runTest{
        userRepository.shouldSucceed=true
        loginViewModel.login("username", "password")
        advanceUntilIdle()
        assert(loginViewModel.loginState == "Success")
    }


    @Test
    fun `Repo returns false sets loginsate to Error`() = runTest{
        loginViewModel.login("username","password")
        advanceUntilIdle()
        assert(loginViewModel.loginState == "Error")
    }

    @Test
    fun `Repo login called once`() = runTest{
        loginViewModel.login("username","password")
        advanceUntilIdle()
        assert(userRepository.loginCallCount==1)
    }

    @After
    fun tearDown(){
        Dispatchers.resetMain()
    }
}