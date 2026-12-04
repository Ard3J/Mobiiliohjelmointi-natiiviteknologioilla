package com.example.shoppingcart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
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
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavHost
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.shoppingcart.ui.theme.ShoppingCartTheme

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
                }
//            }
        }
    }
}

@Composable
fun ShoppingCartApp(modifier: Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination= "home"
    ) {
        composable(route = "home") {
            ShoppingCartScreen(
                navController = navController,
                modifier = modifier
            )
        }
        composable(
            route = "cart/{coffeeCount}/{milkCount}/{totalPrice}",
            arguments = listOf(
                navArgument("coffeeCount") {
                    type = NavType.IntType
                },
                navArgument("milkCount") {
                    type = NavType.IntType
                },
                navArgument("totalPrice") {
                    type = NavType.FloatType
                }
            )) {
            backstackEntry: NavBackStackEntry ->
            val coffeeCount:Int = backstackEntry.arguments?.getInt("coffeeCount") ?: 0
            val milkCount:Int = backstackEntry.arguments?.getInt("milkCount") ?: 0
            val totalPrice:Float = backstackEntry.arguments?.getFloat("totalPrice") ?: 0f
//            val coffeeCount:String? = backstackEntry.arguments?.getString("coffeeCount")
//            val milkCount:String? = backstackEntry.arguments?.getString("milkCount")
//            val totalPrice:String? = backstackEntry.arguments?.getString("totalPrice")
            CartScreen(
                navController = navController,
                modifier = modifier,
                coffeeCount = coffeeCount,
                milkCount = milkCount,
                totalPrice = totalPrice
            )
        }
        composable(route = "info") {
            InfoScreen(
                navController = navController,
                modifier = modifier
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoScreen(
    navController: NavController,
    modifier: Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text("Info")
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.navigateUp()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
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
            Text("Shopping Cart Application")
            Text("Version 1.0")
            Text("This application demonstrates navigation")
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    navController: NavController,
    modifier: Modifier,
    coffeeCount: Int,
    milkCount: Int,
    totalPrice: Float) {

    val totalItems: Int = coffeeCount + milkCount
    val coffeePrice: Double = coffeeCount * 5.0
    val milkPrice: Double = milkCount * 1.5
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
            Text("Coffee: $coffeeCount")
            Text("Milk: $milkCount")
            Text("Total price: $totalPrice €")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingCartScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    var deliveryPrice by remember { mutableDoubleStateOf(0.0) }
    var coffeeCount by rememberSaveable() { mutableIntStateOf(0) }
    var milkCount by rememberSaveable() { mutableIntStateOf(0) }
    val subtotal = coffeeCount * 5.0 + milkCount * 1.5
    var totalPrice by remember { mutableDoubleStateOf(0.0) }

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
                                    "cart/$coffeeCount/$milkCount/$totalPrice"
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
                coffeeCount = coffeeCount,
                onCoffeeCountChange = { newCount ->
                    coffeeCount = newCount
                }
            )
            MilkItem(
                milkCount = milkCount,
                onMilkCountChange = { newCount ->
                    milkCount = newCount
                }
            )
            Text("Ostoskorin välisumma: %.2f e".format(subtotal))

            DeliverySelector(
                onDeliveryPriceChange = { newValue ->
                    deliveryPrice = newValue
                }
            )
            Text("Toimitus: %.2f e".format(deliveryPrice))
            Button(
                onClick = {
                    coffeeCount = 0
                    milkCount = 0
                }
            ) {
                Text("Tyhjennä ostoskori")
            }
            CalculateTotal(
                subtotal = subtotal,
                deliveryPrice = deliveryPrice,
                onResulChange = { newResult ->
                    totalPrice = newResult
                }
            )
            Text(
                text = "Loppusumma: %.2f e".format(totalPrice),
                style = MaterialTheme.typography.titleLarge
            )
            Button(
                onClick = {
                    navController.navigate("cart/$coffeeCount/$milkCount/$totalPrice")
                }
            ) {
                Text("View shopping cart")
            }
        }
    }
}

@Composable
fun CalculateTotal(
    subtotal: Double,
    deliveryPrice: Double,
    onResulChange: (Double) -> Unit
) {
    Button(
        onClick = {
            val result = subtotal + deliveryPrice
            onResulChange(result)
        }
    ) {
        Text("Laske loppusumma")
    }
}
@Composable
fun DeliverySelector(
    onDeliveryPriceChange: (Double) -> Unit
) {
    var expanded by remember {
        mutableStateOf(false)
    }
    var selectedText by remember {
        mutableStateOf("Nouto")
    }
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
                        val price = when(option) {
                            "Nouto"->  0.0
                            "Normaali toimitus" -> 4.9
                            "Pikatoimitus" -> 9.9
                            else -> 0.0
                        }
                        onDeliveryPriceChange(price)
                        selectedText = option
                        expanded = false
                    }
                )
            }
        }
    }
}
@Composable
fun CoffeeItem(
    coffeeCount : Int, onCoffeeCountChange: (Int) -> Unit
) {
//    var count by remember {
//        mutableIntStateOf(0)
//    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Kahvi 5,00e")
        Text("Määrä: $coffeeCount")
        Button( onClick = {
            onCoffeeCountChange(coffeeCount + 1)})
            //count++
        {
            Text("+")
        }
        Button( onClick = {
            onCoffeeCountChange(coffeeCount - 1)
        },
            enabled = coffeeCount > 0)
        //count++
        {
            Text("-")
        }
    }
}
@Composable
fun MilkItem(
    milkCount : Int, onMilkCountChange: (Int) -> Unit
) {
//    var count by remember {
//        mutableIntStateOf(0)
//    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Maito 1,50e")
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