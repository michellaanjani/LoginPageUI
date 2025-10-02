package com.mobile.login

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
// Import yang diperlukan
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.rememberCoroutineScope // PENTING: Untuk scope di Snackbar
import kotlinx.coroutines.launch // PENTING: Untuk menjalankan scope.launch

// Hapus atau abaikan: import android.widget.Toast (karena tidak dipakai)

import com.mobile.login.ui.theme.LoginTheme // Sesuaikan nama tema Anda


// --- 1. Main Activity ---
class MainActivity : ComponentActivity() {
    // ... (Kode onCreate tetap sama)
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
    // Definisi Kredensial yang Benar (String Comparable)
    val VALID_USERNAME = "myusername"
    val VALID_PASSWORD = "mypass"

    // State untuk inputan
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    // State untuk Snackbar (pop-up notifikasi)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    // Karena Anda tidak memakai Toast, baris ini bisa dipertahankan atau dihapus
    // val context = LocalContext.current

    // Scaffold: Menyediakan struktur dasar UI, termasuk tempat untuk Snackbar
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                // ... (Input dan Tombol tetap sama)
                Text(
                    text = "Login",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 48.dp)
                )

                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    label = { Text("Username") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Username Icon") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Password Icon") },
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        TextButton(
                            onClick = { passwordVisible = !passwordVisible },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(text = if (passwordVisible) "HIDE" else "SHOW", fontWeight = FontWeight.Bold)
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(32.dp))

                // --- Tombol Login dengan Logika Perbandingan String ---
                Button(
                    onClick = {
                        if (username == VALID_USERNAME && password == VALID_PASSWORD) {
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    message = "Berhasil Login! Selamat datang, ${username}!",
                                    duration = SnackbarDuration.Short
                                )
                            }
                        } else {
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    message = "Gagal Login! Username atau Password salah.",
                                    duration = SnackbarDuration.Indefinite,
                                    actionLabel = "Tutup"
                                )
                            }
                        }
                    },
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
}

// --- 3. Fungsi Preview ---
@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    LoginTheme {
        LoginScreen()
    }
}
