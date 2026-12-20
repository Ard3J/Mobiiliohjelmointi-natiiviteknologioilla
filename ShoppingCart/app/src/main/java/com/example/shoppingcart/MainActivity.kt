package com.example.shoppingcart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.shoppingcart.ui.theme.ShoppingCartTheme

import com.example.shoppingcart.ui.ShoppingCartApp
import com.example.shoppingcart.ui.components.CoffeeItem
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.shoppingcart.model.Product
import com.example.shoppingcart.ui.viewmodel.ShoppingCartViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShoppingCartTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ShoppingCartApp(
                        modifier = Modifier.fillMaxSize()
                    )
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
            }
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(product.title)
            Text("Price: ${product.price}")
        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    cartViewModel: ShoppingCartViewModel,
    navController: NavController,
    modifier: Modifier,
//    coffeeCount: Int,
//    milkCount: Int,
//    totalPrice: Float
    ) {

    //val totalItems: Int = coffeeCount + milkCount
    //val coffeePrice: Double = coffeeCount * 5.0
    //val milkPrice: Double = milkCount * 1.5

    val coffeeCount = cartViewModel.coffeeCount
    val milkCount = cartViewModel.milkCount
    val totalPrice = cartViewModel.totalPrice
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {
                            //navController.popBackStack()
                            navController.navigateUp()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Text("Shopping")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Shopping cart details")
            Button(
                onClick = {
                    navController.navigate(("home"))
                }
            ) {
                Text("Return to home")
            }
            Button(
                onClick = {
                    navController.popBackStack()
                }
            ) {
                Text("Pop back stack")
            }
//            Text("Coffee: $coffeeCount")
            CoffeeItem(
                price = cartViewModel.coffeePrice,
                coffeeCount = coffeeCount,
                onCoffeeCountChange = { newCount ->
                    cartViewModel.changeCoffeeCount(newCount)
                }
            )
            Text("Milk: $milkCount")
            Text("Total price: $totalPrice €")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingCartScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    cartViewModel: ShoppingCartViewModel
) {
    //var deliveryPrice by remember { mutableDoubleStateOf(0.0) }
    val deliveryPrice = cartViewModel.deliveryPrice
    //var coffeeCount by rememberSaveable() { mutableIntStateOf(0) }
    val coffeeCount = cartViewModel.coffeeCount
    //var milkCount by rememberSaveable() { mutableIntStateOf(0) }
    val milkCount = cartViewModel.milkCount
    // val subtotal = coffeeCount * 5.0 + milkCount * 1.5
    val subtotal = cartViewModel.subtotal
    //var totalPrice by remember { mutableDoubleStateOf(0.0) }
    val totalPrice = cartViewModel.totalPrice

    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Open menu"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            expanded = !expanded
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MoreVert,
                            contentDescription = "Open submenu"
                        )
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = {
                            expanded = false
                        }
                    ) {
                        DropdownMenuItem(
                            text = {
                                Text("Shopping cart")
                            },
                            onClick = {
                                expanded = false
                                navController.navigate(
//                                    "cart/$coffeeCount/$milkCount/$totalPrice"
                                    "cart"
                                )
                            }
                        )
                        DropdownMenuItem(
                            text = {
                                Text("Info")
                            },
                            onClick = {
                                expanded = false
                                navController.navigate("info")
                            }
                        )
                    }
                },
                title = {
                    Text("Shopping")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Ostoskorisovellus",
                style = MaterialTheme.typography.headlineMedium
            )
            CoffeeItem(
                price = cartViewModel.coffeePrice,
                coffeeCount = coffeeCount,
                onCoffeeCountChange = { newCount ->
                    //coffeeCount = newCount
                    //cartViewModel.coffeeCount = newCount
                    cartViewModel.changeCoffeeCount(newCount)
                }
            )
            MilkItem(
                price = cartViewModel.milkPrice,
                milkCount = milkCount,
                onMilkCountChange = { newCount ->
                    //milkCount = newCount
                    cartViewModel.changeMilkCount(newCount)
                }
            )
            Text("Ostoskorin välisumma: %.2f e".format(subtotal))

            DeliverySelector(
                selectedText = cartViewModel.selectedDelivery,
                onDeliveryChange = { option ->
                    //deliveryPrice = newValue
                    cartViewModel.changeDelivery(option)
                }
            )
            Text("Toimitus: %.2f e".format(deliveryPrice))
            Button(
                onClick = {
                    //coffeeCount = 0
                    //cartViewModel.coffeeCount = 0
                    //cartViewModel.changeCoffeeCount(0)
                    cartViewModel.clearCart()
                    //milkCount = 0
                    //cartViewModel.milkCount = 0
                }
            ) {
                Text("Tyhjennä ostoskori")
            }
            CalculateTotal(
//                subtotal = subtotal,
//                deliveryPrice = deliveryPrice,
//                onResulChange = { newResult ->
//                   totalPrice = newResult
//                }
                onCalculate = {
                    cartViewModel.calculateTotal()
                }
            )
            Text(
                text = "Loppusumma: %.2f e".format(totalPrice),
                style = MaterialTheme.typography.titleLarge
            )
            Button(
                onClick = {
                    navController.navigate(
//                        "cart/$coffeeCount/$milkCount/$totalPrice"
                        "cart"
                    )
                }
            ) {
                Text("View shopping cart")
            }
            Button(
                onClick = {
                    cartViewModel.loadProducts()
                },
                enabled = !cartViewModel.isLoading
            ) {
                Text("Load products")
            }
            //Text(cartViewModel.productInfo)
            Text("Products: ${cartViewModel.products.size}")

            if(cartViewModel.errorMessage != null) {
                Text(
                    text = cartViewModel.errorMessage ?: "",
                    color = MaterialTheme.colorScheme.error
                )
            }

            if(cartViewModel.isLoading && cartViewModel.products.isEmpty()) {
                CircularProgressIndicator()
            } else {

                PullToRefreshBox(
                    isRefreshing = cartViewModel.isLoading,
                    onRefresh = {
                        cartViewModel.loadProducts()
                    },
                    modifier = Modifier.weight(1f)
                ) {
//            cartViewModel.products.forEach { product ->
//                Text("${product.title}: ${product.price}")
//            }
                    LazyColumn(
                        //weight antoi erroria PullToRefreshBox lisäämisen jälkeen.
                        //Toimii ilmankin sitä. Syyksi arvelen sitä että
                        //PullToRefreshBox:sa on jo samanlainen modifier ja
                        //modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(cartViewModel.products) {product ->
                        //Text("${product.title}: ${product.price}")
                        ProductCard(product = product)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CalculateTotal(
    onCalculate: () -> Unit
//    subtotal: Double,
//    deliveryPrice: Double,
//    onResulChange: (Double) -> Unit
) {
    Button(
        onClick = {
            //val result = subtotal + deliveryPrice
            //onResulChange(result)
            onCalculate()
        }
    ) {
        Text("Laske loppusumma")
    }
}
@Composable
fun DeliverySelector(
    selectedText: String,
    onDeliveryChange: (String) -> Unit
) {
    var expanded by remember {
        mutableStateOf(false)
    }
//    var selectedText by remember {
//        mutableStateOf("Nouto")
//    }

    val deliveryOptions = listOf(
        "Nouto",
        "Normaali toimitus",
        "Pikatoimitus"
    )
    Column{
        Button(
            onClick = {
                expanded = true
            }
        ) {
            Text(selectedText)
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {
            deliveryOptions.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(option)
                    },
                    onClick = {
//                        val price = when(option) {
//                            "Nouto"->  0.0
//                            "Normaali toimitus" -> 4.9
//                            "Pikatoimitus" -> 9.9
//                            else -> 0.0
//                        }
                        onDeliveryChange(option)
                    //    selectedText = option
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun MilkItem(
    price: Double,
    milkCount : Int, onMilkCountChange: (Int) -> Unit
) {
//    var count by remember {
//        mutableIntStateOf(0)
//    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        //Text("Maito 1,50e")
        Text("Maito %.2f e".format(price))
        Text("Määrä: $milkCount")
        Button(onClick = {
            onMilkCountChange(milkCount + 1)
        })
        //count++
        {
            Text("+")
        }
        Button( onClick = {
            onMilkCountChange(milkCount - 1)
        },
            enabled = milkCount > 0)
        //count++
        {
            Text("-")
        }
    }
}


//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ShoppingCartTheme {
        ShoppingCartApp(modifier = Modifier)
        //Greeting("Android")
    }
}