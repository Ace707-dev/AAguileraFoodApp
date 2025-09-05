package com.salle.aaguilerafoodapp.models

data class Category(val name: String, val imageUrl: String)
data class Restaurant(val name: String, val imageUrl: String)
data class FoodItem(val name: String, val rating: Double, val price: Double, val imageUrl: String)