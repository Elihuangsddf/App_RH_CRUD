package com.example.examen2docorte.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    var username by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var passwordVisible by mutableStateOf(false)
        private set

    var selectedLanguage by mutableStateOf("es")
        private set

    var isLoading by mutableStateOf(false)
        private set

    var loginError by mutableStateOf<String?>(null)
        private set

    fun onUsernameChange(value: String) {
        username = value
        loginError = null
    }

    fun onPasswordChange(value: String) {
        password = value
        loginError = null
    }

    fun togglePasswordVisibility() {
        passwordVisible = !passwordVisible
    }

    fun onLanguageChange(langCode: String) {
        selectedLanguage = langCode
    }

    fun onLoginClicked(onSuccess: () -> Unit) {
        if (username.isBlank() || password.isBlank()) {
            loginError = "Completa todos los campos"
            return
        }
        isLoading = true
        loginError = null
        // Simula autenticación — aquí puedes conectar Firebase Auth
        // auth.signInWithEmailAndPassword(username, password)
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            isLoading = false
            onSuccess()
        }, 1200)
    }
}
