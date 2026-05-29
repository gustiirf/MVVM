package com.example.mvvm

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mvvm.viewmodel.LoginViewModel

@Composable
fun LoginScreen(viewModel: LoginViewModel) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val loginState by viewModel.loginState.collectAsState()

    // Background Layar (Abu-abu sangat terang biar elegan)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6)),
        contentAlignment = Alignment.Center
    ) {
        // Kotak Melayang (Card)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp), // Jarak dari kanan-kiri layar
            shape = RoundedCornerShape(20.dp), // Sudut membulat
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp), // Efek bayangan
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp), // Jarak di dalam kotak
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Judul
                Text(
                    text = "Welcome Back!",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF1F2937)
                )
                Text(
                    text = "Silakan login ke akun Anda",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 4.dp, bottom = 32.dp)
                )

                // Kolom Username
                OutlinedTextField(
                    value = username,
                    onValueChange = {
                        username = it
                        viewModel.resetState()
                    },
                    label = { Text("Username") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Kolom Password
                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        viewModel.resetState()
                    },
                    label = { Text("Password") },
                    shape = RoundedCornerShape(12.dp),
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        TextButton(onClick = { passwordVisible = !passwordVisible }) {
                            Text(
                                text = if (passwordVisible) "Tutup" else "Lihat",
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Tombol Login
                Button(
                    onClick = { viewModel.login(username, password) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp), // Tombolnya dibikin lebih tebal
                    shape = RoundedCornerShape(12.dp) // Ujung tombol membulat
                ) {
                    Text("LOGIN", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                // Teks Notifikasi (Muncul kalau ada error/sukses)
                if (loginState != null) {
                    Spacer(modifier = Modifier.height(16.dp))
                    val isSuccess = loginState!!.contains("Berhasil")
                    Text(
                        text = loginState!!,
                        color = if (isSuccess) Color(0xFF10B981) else Color(0xFFEF4444),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}