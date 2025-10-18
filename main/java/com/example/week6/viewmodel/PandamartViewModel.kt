package com.example.week6.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week6.data.FoodData
import com.example.week6.data.GroceryItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PandamartViewModel : ViewModel() {
    private val _groceries = MutableStateFlow<List<GroceryItem>>(emptyList())
    val groceries = _groceries.asStateFlow()

    fun loadGroceries() {
        viewModelScope.launch {
            _groceries.value = FoodData.groceryItems
        }
    }
}