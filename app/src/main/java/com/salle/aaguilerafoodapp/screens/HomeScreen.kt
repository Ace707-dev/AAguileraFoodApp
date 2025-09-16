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
        Category("Comida Rapida", "https://drive.google.com/file/d/1O1BnMNWw7bMyo6d8vW9UwfBRvkZuQZyP/view?usp=sharing"),
        Category("China", "https://drive.google.com/file/d/1fr16kNc1jv3RZUxOaVHTWgai1NPMTDW9/view?usp=sharing"),
        Category("Italiana", "https://drive.google.com/file/d/1Zu-_3nSI53P7tTcWse9mh6OT5LC_Hxe5/view?usp=sharing"),
        Category("Mexicana", "https://drive.google.com/file/d/1yETucUjPr345Tdj2WxSTNavIVPRK8qDb/view?usp=sharing"),
        Category("Japonesa", "https://drive.google.com/file/d/1vaie69zyC6diIuT4z00GW9_NG5j-6im7/view?usp=sharing")
    )

    val restaurants = listOf(
        Restaurant("Burger King", "https://drive.google.com/file/d/1QDcbZXL4pRLsUaJX6V77IQsTEwvsCh0u/view?usp=sharing"),
        Restaurant("McDonald\'s", "https://drive.google.com/file/d/1RoCDCBc6EkJ7uk3VByIDJWrjbsEWStO7/view?usp=sharing"),
        Restaurant("KFC", "https://drive.google.com/file/d/1T3uJASpDvpBYCNLX2fEpyosWIp_V2bqF/view?usp=sharing"),
        Restaurant("Pizza Hut", "https://drive.google.com/file/d/1FYluq3u1_gYTkTbnk231ouyPYUVjz9f2/view?usp=sharing"),
        Restaurant("Taco Bell", "https://drive.google.com/file/d/1__1n4ajUNtTjVerhlvxhY6J0t6FerdND/view?usp=sharing")
    )

    val foodItems = listOf(
        FoodItem("Whopper", 4.5, 99.8, "https://drive.google.com/file/d/1YA_mhpFXIFD0WCfyGzDmKzRmI1IOCqEd/view?usp=sharing"),
        FoodItem("Chicken Fries", 4.3, 59.8, "https://drive.google.com/file/d/1hgT4gnvfvixNvOFmQzrPqOtR02X4Tthd/view?usp=sharing"),
        FoodItem("Big Mac", 4.6, 79.8, "https://drive.google.com/file/d/1IjSj-zN33gddrruNaSt_rPoeO0smFZRp/view?usp=sharing"),
        FoodItem("McFlurry", 4.7, 49.8, "https://drive.google.com/file/d/1lO9-AB3xnMWQBdudjYKjw7yuzpnF3KK3/view?usp=sharing"),
        FoodItem("Tacos", 5.0, 15.0, "https://drive.google.com/file/d/1_bhDuUcsT3wwVkHAf7Z1dIwoH6069MKx/view?usp=sharing")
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
            modifier = Modifier.padding(horizontal = 16.dp) 
        )
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(categories) { category ->
                CategoryCard(category = category)
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Busca los mejores restaurantes",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(restaurants) { restaurant ->
                RestaurantCard(restaurant = restaurant)
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Nuestras mejores comidas",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(8.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp) 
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
