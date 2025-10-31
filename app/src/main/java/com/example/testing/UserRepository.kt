package com.example.testing

interface UserRepository {
    suspend fun login(username: String, password: String): Boolean
}
