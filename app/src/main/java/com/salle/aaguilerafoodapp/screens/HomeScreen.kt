package com.salle.aaguilerafoodapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.salle.aaguilerafoodapp.components.CategoryCard
import com.salle.aaguilerafoodapp.components.FoodCard
import com.salle.aaguilerafoodapp.components.RestaurantCard
import com.salle.aaguilerafoodapp.models.Category
import com.salle.aaguilerafoodapp.models.FoodItem
import com.salle.aaguilerafoodapp.models.Restaurant
import com.salle.aaguilerafoodapp.ui.theme.AAguileraFoodAppTheme

@Composable
fun HomeScreen() {

    val categories = listOf(
        Category("Comida Rapida", com.salle.aaguilerafoodapp.R.drawable.fastfood),
        Category("China", com.salle.aaguilerafoodapp.R.drawable.chinese),
        Category("Italiana", com.salle.aaguilerafoodapp.R.drawable.italian),
        Category("Mexicana", com.salle.aaguilerafoodapp.R.drawable.mexican),
    )

    val restaurants = listOf(
        Restaurant("Burger King", com.salle.aaguilerafoodapp.R.drawable.burgerking),
        Restaurant("McDonald\'s", com.salle.aaguilerafoodapp.R.drawable.mcdonalds),
        Restaurant("KFC", com.salle.aaguilerafoodapp.R.drawable.kfc)
    )

    val foodItems = listOf(
        FoodItem("Whopper", 4.5, 99.8, com.salle.aaguilerafoodapp.R.drawable.whopper),
        FoodItem("Chicken Fries", 4.3, 59.8, com.salle.aaguilerafoodapp.R.drawable.chickenfries),
        FoodItem("Big Mac", 4.6, 79.8, com.salle.aaguilerafoodapp.R.drawable.bigmac),
        FoodItem("McFlurry", 4.7, 49.8, com.salle.aaguilerafoodapp.R.drawable.mcflurry),
        FoodItem("Tacos", 5.0, 15.0, com.salle.aaguilerafoodapp.R.drawable.tacos)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(vertical = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.AccountCircle,
                tint = Color.Red,
                contentDescription = "Profile Icon",
                modifier = Modifier.size(40.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Hola, Andrés",
                style = MaterialTheme.typography.headlineLarge,
            )
            Spacer(Modifier.weight(1f))
            Icon(
                imageVector = Icons.Filled.ExitToApp,
                tint = Color.Red,
                contentDescription = "Close Session Icon",
                modifier = Modifier.size(40.dp)
            )
        }


        Spacer(Modifier.height(16.dp))

        Text(
            text = "Nuestras categorías",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(horizontal = 16.dp) // Add horizontal padding here
        )
        // ContentPadding for LazyRow can be used if cards themselves should not touch the screen edge
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp) // Add padding for items within LazyRow
        ) {
            items(categories) { category ->
                CategoryCard(category = category)
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Busca los mejores restaurantes",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(horizontal = 16.dp) // Add horizontal padding here
        )
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp) // Add padding for items within LazyRow
        ) {
            items(restaurants) { restaurant ->
                RestaurantCard(restaurant = restaurant)
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Nuestras mejores comidas",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(horizontal = 16.dp) // Add horizontal padding here
        )
        Spacer(Modifier.height(8.dp)) // Space after the title
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp) // Add horizontal padding for this Column
                .verticalScroll(rememberScrollState())
        ) {
            foodItems.chunked(2).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rowItems.forEach { foodItem ->
                        FoodCard(
                            foodItem = foodItem,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowItems.size == 1) {
                        Spacer(Modifier.weight(1f))
                    }
                }
                Spacer(Modifier.height(8.dp))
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
