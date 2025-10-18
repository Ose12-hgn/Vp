package com.example.week6.data

import androidx.annotation.DrawableRes

data class FoodItem(
    val id: Int,
    val name: String,
    val price: String,
    @DrawableRes val imageResId: Int
)

data class GroceryItem(
    val id: Int,
    val name: String,
    val price: String,
    @DrawableRes val imageResId: Int
)