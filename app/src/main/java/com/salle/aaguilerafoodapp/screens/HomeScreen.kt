package com.salle.aaguilerafoodapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.salle.aaguilerafoodapp.components.CategoryCard
import com.salle.aaguilerafoodapp.components.FoodCard
import com.salle.aaguilerafoodapp.components.RestaurantCard
import com.salle.aaguilerafoodapp.models.Category
import com.salle.aaguilerafoodapp.models.FoodItem
import com.salle.aaguilerafoodapp.models.Restaurant
import com.salle.aaguilerafoodapp.ui.theme.AAguileraFoodAppTheme// Asegúrate de tener tu tema personalizado

@Composable
fun HomeScreen() {
    // Datos de ejemplo con URLs de imágenes. ¡Reemplázalas con tus imágenes reales!
    val categories = listOf(
        Category("Comida Rapida", "https://i.imgur.com/GzBfHjV.png"), // Ejemplo: hamburguesa para Fast Food
        Category("China", "https://i.imgur.com/uR1k3b1.png"), // Ejemplo: comida china
        Category("Italiana", "https://i.imgur.com/K5b9u6q.png")  // Ejemplo: pizza para Italian
    )

    val restaurants = listOf(
        Restaurant("Burger King", "https://i.imgur.com/lM5zD1L.png"),
        Restaurant("McDonald's", "https://i.imgur.com/Qh13V9b.png"),
        Restaurant("KFC", "https://i.imgur.com/w1i4n1G.png")
    )

    val foodItems = listOf(
        FoodItem("Whopper", 4.5, 99.8, "https://i.imgur.com/g71bN1S.png"),
        FoodItem("Chicken Fries", 4.3, 59.8, "https://i.imgur.com/z4D6X2L.png"),
        FoodItem("Big Mac", 4.6, 79.8, "https://i.imgur.com/eBw1M8g.png"),
        FoodItem("McFlurry", 4.7, 49.8, "https://i.imgur.com/L4R6mFv.png"),
    )

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
    ) {
        Text(text = "Hola, Andrés", style = MaterialTheme.typography.headlineLarge) // Cambié Andrés a Daniel

        Spacer(Modifier.height(16.dp))

        Text(text = "Nuestras categorías", style = MaterialTheme.typography.titleMedium)
        LazyRow(modifier = Modifier.fillMaxWidth()) {
            items(categories) { category ->
                CategoryCard(category = category)
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(text = "Busca los mejores restaurantes", style = MaterialTheme.typography.titleMedium)
        LazyRow(modifier = Modifier.fillMaxWidth()) {
            items(restaurants) { restaurant ->
                RestaurantCard(restaurant = restaurant)
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(text = "Nuestras mejores comidas", style = MaterialTheme.typography.titleMedium)
        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            items(foodItems) { foodItem ->
                FoodCard(foodItem = foodItem)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    AAguileraFoodAppTheme {
        HomeScreen()
    }
}