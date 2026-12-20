package com.example.shoppingcart.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppingcart.model.Product
import com.example.shoppingcart.model.ProductModel
import com.example.shoppingcart.model.ShoppingCartModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.CancellationException

class ShoppingCartViewModel: ViewModel() {

    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)

    private val productModel = ProductModel()

//    var productInfo by mutableStateOf("No product data")
//        private set
    var products by mutableStateOf<List<Product>>(emptyList())
        private set

    val model = ShoppingCartModel()
    var coffeeCount by mutableStateOf(0)
        private set
    var milkCount by mutableStateOf(0)
        private set

    val subtotal: Double
//        get() = coffeeCount * 5.0 + milkCount * 1.5
        get() = model.calculateSubTotal(
            coffeeCount,
            milkCount
        )

    var selectedDelivery by mutableStateOf("Nouto")
        private set

    val deliveryPrice: Double
//        get() = when (selectedDelivery) {
//            "Nouto"->  0.0
//            "Normaali toimitus" -> 4.9
//            "Pikatoimitus" -> 9.9
//            else -> 0.0
//        }
        get() = model.getDeliveryPrice(
            selectedDelivery
        )

    val coffeePrice: Double
        get() = model.coffeePrice

    val milkPrice: Double
        get() = model.milkPrice

    var totalPrice by mutableStateOf(0.0)
        private set

    fun loadProducts() {

        if(isLoading) return

        viewModelScope.launch {
            //delay(3000)
            //productInfo = "Products loaded"
            //productInfo = productModel.getProducts()
            isLoading = true
            errorMessage= null
            try {
                products = productModel.getProducts()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errorMessage = "Loading products failed"
            } finally {
                isLoading = false
            }
        }
    }
    fun calculateTotal() {
//        totalPrice = subtotal + deliveryPrice
        totalPrice = model.calculateTotal(
            coffeeCount,
            milkCount,
            selectedDelivery
        )
    }
    fun changeDelivery(option: String) {
        selectedDelivery = option
    }
    fun changeCoffeeCount(newCount: Int) {
        //coffeeCount = newCount.coerceAtLeast(0)
        coffeeCount = model.validateCont(newCount)
    }

    fun changeMilkCount(newCount: Int) {
       // milkCount = newCount.coerceAtLeast(0)
        milkCount = model.validateCont(newCount)
    }

    fun clearCart() {
        coffeeCount = 0
        milkCount = 0
    }
}