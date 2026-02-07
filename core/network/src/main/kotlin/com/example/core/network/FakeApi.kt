package com.example.core.network

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeApi @Inject constructor() {

    fun login(username: String, password: String): Boolean {
        return username == "admin" && password == "admin"
    }
}
