package com.salle.aaguilerafoodapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen() {
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
    ) {

        Text(text = "Hola, Andrés", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))

        Text(text = "Nuestras categorías", style = MaterialTheme.typography.titleMedium)
        LazyRow {
            items(listOf("Comida casera", "Comida china", "Comida italiana")) { category ->
                CategoryCard(category)
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(text = "Busca los mejores restaurantes", style = MaterialTheme.typography.titleMedium)
        LazyRow {
            items(listOf("Burger King", "McDonald's", "KFC")) { restaurant ->
                RestaurantCard(restaurant)
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(text = "Nuestras mejores comidas", style = MaterialTheme.typography.titleMedium)
        LazyColumn {
            items(
                listOf(
                    FoodItem("Whopper", 4.5, 99.8),
                    FoodItem("Chicken Fries", 4.3, 59.8),
                    FoodItem("Big Mac", 4.6, 79.8),
                    FoodItem("McFlurry", 4.7, 49.8),
                )
            ) { food ->
                FoodCard(food)
            }
        }
    }
}
@Composable
fun CategoryCard(name: String) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .size(80.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(name)
        }
    }
}

@Composable
fun RestaurantCard(name: String) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .size(100.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(name)
        }
    }
}

data class FoodItem(val name: String, val rating: Double, val price: Double)

@Composable
fun FoodCard(food: FoodItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(modifier = Modifier
                .size(64.dp)
                .background(Color.Gray))

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(food.name, style = MaterialTheme.typography.titleMedium)
                Text("⭐ ${food.rating}", style = MaterialTheme.typography.bodyMedium)
            }

            Text("$${food.price}", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    MaterialTheme {
        HomeScreen()
    }
}
