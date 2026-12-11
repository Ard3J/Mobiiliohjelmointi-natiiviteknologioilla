package com.example.shoppingcart.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ShoppingCartViewModel: ViewModel() {
    var coffeeCount by mutableStateOf(0)
        private set
    var milkCount by mutableStateOf(0)

    fun changeCoffeeCount(newCount: Int) {
        coffeeCount = newCount.coerceAtLeast(0)
    }

    fun clearCart() {
        coffeeCount = 0
    }
}