package com.salle.aaguilerafoodapp.models

data class Category(val name: String, val image: Int)
data class Restaurant(val name: String, val image: Int)
data class FoodItem(val name: String, val rating: Double, val price: Double, val image: Int)