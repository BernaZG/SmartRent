package com.example.smartrent.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.smartrent.data.model.Car

@Composable
fun HomeScreen(navController: NavController, cars: List<Car> = sampleCars) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        items(cars) { car ->
            CarRow(car) { navController.navigate("detail/${car.id}") }
        }
    }
}

@Composable
fun CarRow(car: Car, onClick: () -> Unit) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 6.dp)
        .clickable { onClick() }) {
        Row(modifier = Modifier.padding(12.dp)) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(text = "${car.brand} ${car.model}")
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Precio/día: \$${car.pricePerDay}")
            }
        }
    }
}

/** Datos de ejemplo para que la pantalla muestre algo al arrancar */
private val sampleCars = listOf(
    Car(1, "Toyota", "Corolla", 35.0, null, true),
    Car(2, "Nissan", "Versa", 30.0, null, true),
    Car(3, "Chevrolet", "Spark", 25.0, null, true)
)