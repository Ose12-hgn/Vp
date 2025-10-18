package com.example.week6.data

import com.example.week6.R

object FoodData {
    val foodItems = listOf(
        FoodItem(1, "Zinger Burger", "2$", R.drawable.foto9),
        FoodItem(2, "Creamy Cupcake", "3$", R.drawable.foto14),
        FoodItem(3, "Tomatto Soup", "2$", R.drawable.foto2),
        FoodItem(4, "Sub Sandwich", "5$", R.drawable.foto16),
        FoodItem(5, "Sweet Macarons", "5$", R.drawable.foto15),
        FoodItem(6, "Cheese Pizza", "8$", R.drawable.foto7),
        FoodItem(7, "Ice Cream", "4$", R.drawable.foto10),
        FoodItem(8, "Roll Paratha", "3$", R.drawable.foto5)
    )

    val groceryItems = listOf(
        GroceryItem(1, "Fresh Peach", "9$", R.drawable.foto11),
        GroceryItem(2, "Avocado", "7$", R.drawable.foto12),
        GroceryItem(3, "Pineapple", "5$", R.drawable.foto3),
        GroceryItem(4, "Fresh Broccoli", "3$", R.drawable.foto6),
        GroceryItem(5, "Healthy Salad", "6$", R.drawable.foto8)
    )
}