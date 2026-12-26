package com.example.myapplication.ui.login

import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    var showError = false
        private set

    fun login(username: String, password: String): Boolean {
        // Demo only: a real app verifies the login on a server.
        val success = username.trim() == "admin" && password == "12345"
        showError = !success
        return success
    }
}