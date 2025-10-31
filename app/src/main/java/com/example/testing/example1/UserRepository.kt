package com.example.testing.example1

interface UserRepository {
    suspend fun login(username: String, password: String): Boolean
}