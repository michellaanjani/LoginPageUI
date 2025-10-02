package com.mobile.login

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.* // Semua komponen Material3
import androidx.compose.runtime.* // State management
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mobile.login.ui.theme.LoginTheme // Sesuaikan nama tema Anda

// --- 1. Main Activity ---
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Menggunakan tema aplikasi Anda
            LoginTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LoginScreen()
                }
            }
        }
    }
}

// --- 2. Halaman Login (Composable Function) ---
@Composable
fun LoginScreen() {
    // State untuk inputan
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    // State untuk mengontrol apakah password terlihat (true) atau disembunyikan (false).
    var passwordVisible by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            // --- H1 Title: Login ---
            Text(
                text = "Login",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            // --- Input Box Username ---
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Username") },
                leadingIcon = {
                    // Menggunakan ikon dasar Person
                    Icon(Icons.Default.Person, contentDescription = "Username Icon")
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- Input Box Password ---
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                leadingIcon = {
                    // Menggunakan ikon dasar Lock
                    Icon(Icons.Default.Lock, contentDescription = "Password Icon")
                },
                // Poin Kunci: Tentukan tampilan visual (tersembunyi atau terlihat)
                visualTransformation = if (passwordVisible) {
                    VisualTransformation.None // Teks terlihat
                } else {
                    PasswordVisualTransformation() // Teks tersembunyi (titik-titik)
                },
                // Poin Kunci: Tombol Toggle menggunakan TEXT (minimalisir library)
                trailingIcon = {
                    // TextButton yang sangat ringan
                    TextButton(
                        onClick = { passwordVisible = !passwordVisible }, // Toggle state
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        // Tampilkan Teks "SHOW" atau "HIDE"
                        Text(
                            text = if (passwordVisible) "HIDE" else "SHOW",
                            // Menggunakan warna yang kontras
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            // --- Tombol Login ---
            Button(
                onClick = { /* Lakukan aksi Login */ },
                enabled = username.isNotBlank() && password.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("LOGIN", fontSize = 16.sp)
            }
        }
    }
}

// --- 3. Fungsi Preview ---
@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    LoginTheme {
        LoginScreen()
    }
}