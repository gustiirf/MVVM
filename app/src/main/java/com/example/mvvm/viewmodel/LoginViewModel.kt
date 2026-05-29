package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvm.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: UserRepository) : ViewModel() {

    // Menyimpan status login untuk ditampilkan di layar
    private val _loginState = MutableStateFlow<String?>(null)
    val loginState: StateFlow<String?> = _loginState.asStateFlow()

    fun login(username: String, passwordHash: String) {
        if (username.isBlank() || passwordHash.isBlank()) {
            _loginState.value = "Username atau password tidak boleh kosong!"
            return
        }

        viewModelScope.launch {
            // Ngecek ke database lewat repository
            val user = repository.login(username, passwordHash)
            if (user != null) {
                _loginState.value = "Login Berhasil! 🎉"
            } else {
                _loginState.value = "Username atau Password Salah! ❌"
            }
        }
    }

    // Untuk mereset pesan saat user ngetik ulang
    fun resetState() {
        _loginState.value = null
    }
}