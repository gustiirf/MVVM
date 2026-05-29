package com.example.mvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.example.mvvm.data.AppDatabase
import com.example.mvvm.data.UserEntity
import com.example.mvvm.repository.UserRepository
import com.example.mvvm.ui.theme.MVVMTheme
import com.example.mvvm.viewmodel.LoginViewModel
import com.example.mvvm.viewmodel.LoginViewModelFactory
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Nyalain Mesin Database Room dengan mode santai (allowMainThreadQueries)
        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "login_database"
        )
            .allowMainThreadQueries() // <-- INI KUNCI JALAN NINJANYA
            .build()

        // 2. Bikin Repository
        val repository = UserRepository(database.userDao())

        // 3. Bikin Akun Dummy ke Database ("admin", "12345")
        lifecycleScope.launch {
            repository.insertDummyUser(UserEntity(username = "admin", passwordHash = "12345"))
        }

        // 4. Bikin ViewModel pakai Factory
        val factory = LoginViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[LoginViewModel::class.java]

        setContent {
            MVVMTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LoginScreen(viewModel = viewModel)
                }
            }
        }
    }
}