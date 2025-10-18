package com.example.week6.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week6.data.FoodData
import com.example.week6.data.FoodItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FoodDeliveryViewModel : ViewModel() {
    private val _foods = MutableStateFlow<List<FoodItem>>(emptyList())
    val foods = _foods.asStateFlow()

    fun loadFoods() {
        viewModelScope.launch {
            _foods.value = FoodData.foodItems
        }
    }
}