package com.example.smartrent.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DetailScreen(navController: NavController, carId: Int?) {
    var carTitle by remember { mutableStateOf("Cargando...") }

    // Placeholder: en la siguiente iteración conectaremos con ViewModel/DB
    LaunchedEffect(carId) {
        carTitle = carId?.let { "Auto #$it (detalle)" } ?: "Auto no encontrado"
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = carTitle)
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { carId?.let { navController.navigate("rent/$it") } }) {
            Text("Reservar")
        }
    }
}