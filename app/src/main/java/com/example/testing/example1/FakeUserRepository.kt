package com.example.testing.example1

class FakeUserRepository : UserRepository {
    var shouldSucceed = false
    var loginCallCount = 0

    override suspend fun login(username: String, password: String): Boolean {
        loginCallCount++
        return shouldSucceed
    }
}