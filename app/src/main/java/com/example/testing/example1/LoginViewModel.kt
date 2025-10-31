package com.example.testing.example1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testing.example1.UserRepository
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: UserRepository): ViewModel() {

    var loginState: String = "Idle"
        private set

    fun login(username: String, password: String) {
        loginState = "Loading"
        viewModelScope.launch {
            val success = repository.login(username, password)
            loginState = if (success) "Success" else "Error"
        }
    }
}
