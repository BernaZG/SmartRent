package com.example.smartrent.ui.rent

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.smartrent.data.model.Rental

@Composable
fun RentScreen(navController: NavController, carId: Int?) {
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var userName by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Formulario de Renta")
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = startDate, onValueChange = { startDate = it }, label = { Text("Fecha inicio (YYYY-MM-DD)") })
        OutlinedTextField(value = endDate, onValueChange = { endDate = it }, label = { Text("Fecha fin (YYYY-MM-DD)") })
        OutlinedTextField(value = userName, onValueChange = { userName = it }, label = { Text("Tu nombre") })

        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = {
            // Placeholder: guardado real lo haremos con ViewModel/Repository/Room
            val rental = carId?.let { Rental(carId = it, userName = userName, startDate = startDate, endDate = endDate) }
            navController.popBackStack("home", false)
        }) {
            Text("Confirmar Reserva")
        }
    }
}