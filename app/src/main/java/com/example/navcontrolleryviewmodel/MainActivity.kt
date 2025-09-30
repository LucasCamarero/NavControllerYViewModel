package com.example.navcontrolleryviewmodel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyApp() {
    val navController = rememberNavController()
    val userViewModel: UserViewModel = viewModel()

    // Scaffold envuelve a todo
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Demo Navegación con ViewModel") }
            )
        }
    ) { innerPadding ->   // <- importante, padding para no solapar la barra
        NavHost(
            navController,
            startDestination = "login",
            modifier = Modifier.padding(innerPadding) // <- usamos el padding aquí
        ) {
            composable("login") {
                PantallaLogin(navController, userViewModel)
            }
            composable("bienvenida") {
                PantallaBienvenida(userViewModel)
            }
        }
    }
}

class UserViewModel : ViewModel() {
    // Estado compartido entre pantallas
    var userName by mutableStateOf("")
        private set

    fun setUser(name: String) {
        userName = name
    }
}

