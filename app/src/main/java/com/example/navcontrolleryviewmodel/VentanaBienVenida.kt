package com.example.navcontrolleryviewmodel

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun PantallaBienvenida(userViewModel: UserViewModel) {
    // Recuperamos el nombre desde el ViewModel
    val nombre = userViewModel.userName

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text("¡Bienvenido, $nombre!")
    }
}