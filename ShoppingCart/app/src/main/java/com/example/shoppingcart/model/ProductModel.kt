package com.example.shoppingcart.model

import kotlinx.coroutines.delay

class ProductModel {
    suspend fun getProducts(): List<Product> {
        delay(3000)
//        return listOf(
//            Product(id = 1, title = "Coffee", price = 3.50),
//            Product(id = 2, title = "Milk", price = 1.80)
//        )
        return RetrofitClient.api.getProducts()
    }
}