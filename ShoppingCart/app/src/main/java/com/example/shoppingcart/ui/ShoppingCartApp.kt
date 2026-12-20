package com.example.shoppingcart.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.shoppingcart.CartScreen
import com.example.shoppingcart.ShoppingCartScreen
import com.example.shoppingcart.ui.screens.InfoScreen
import com.example.shoppingcart.ui.viewmodel.ShoppingCartViewModel

@Composable
fun ShoppingCartApp(modifier: Modifier) {

    val cartViewModel: ShoppingCartViewModel = viewModel()

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination= "home"
    ) {
        composable(route = "home") {
            ShoppingCartScreen(
                navController = navController,
                modifier = modifier,
                cartViewModel = cartViewModel
            )
        }
        composable(route = "cart") {
//            route = "cart/{coffeeCount}/{milkCount}/{totalPrice}",
//            arguments = listOf(
//                navArgument("coffeeCount") {
//                    type = NavType.IntType
//                },
//                navArgument("milkCount") {
//                    type = NavType.IntType
//                },
//                navArgument("totalPrice") {
//                    type = NavType.FloatType
//                }
//            )) {
//                backstackEntry: NavBackStackEntry ->
//            val coffeeCount:Int = backstackEntry.arguments?.getInt("coffeeCount") ?: 0
//            val milkCount:Int = backstackEntry.arguments?.getInt("milkCount") ?: 0
//            val totalPrice:Float = backstackEntry.arguments?.getFloat("totalPrice") ?: 0f
//            val coffeeCount:String? = backstackEntry.arguments?.getString("coffeeCount")
//            val milkCount:String? = backstackEntry.arguments?.getString("milkCount")
//            val totalPrice:String? = backstackEntry.arguments?.getString("totalPrice")
            CartScreen(
                navController = navController,
                modifier = modifier,
                cartViewModel = cartViewModel
//                coffeeCount = coffeeCount,
//                milkCount = milkCount,
//                totalPrice = totalPrice
            )
        }
        composable(route = "info") {
            InfoScreen(
                navController = navController,
                modifier = modifier,
                cartViewModel = cartViewModel
            )
        }
    }
}