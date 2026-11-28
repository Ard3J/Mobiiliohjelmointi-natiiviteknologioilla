package com.example.viikkotehtava2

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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.viikkotehtava2.ui.theme.Viikkotehtava2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Viikkotehtava2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ElectricityPrice(modifier = Modifier.padding(innerPadding))
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
                }
            }
        }
    }
}
@Composable
fun ElectricityPrice(
    modifier: Modifier = Modifier
) {
    var input: String by remember { mutableStateOf("") }
    val kilowats = input.toFloatOrNull() ?: 0.0f
    var pricePerKW by remember { mutableFloatStateOf(0.25f) }
    var checked by remember { mutableStateOf(false) }
    val totalPrice =
        if (checked) {
            (kilowats * pricePerKW) * 1.1
        } else {
            (kilowats * pricePerKW) * 1.24
        }

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp)
    ) {
        Text(
            text = "Cost of electricity"
        )
        OutlinedTextField(
            value = input,
            onValueChange = {input = it.replace(',', '.')},
            label = {Text(text = "Consumption in kWh")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Text(text = "Price/kWh: $pricePerKW")
        Slider(
            value = pricePerKW,
            onValueChange = {pricePerKW = it},
            valueRange = 0f .. 1f,
            steps = 99
        )
        Row(
            modifier = Modifier,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = {checked = it}
            )
            Text(text = "VAT 10%")
        }
        //Text(text = "Total price: %.2f".format(totalPrice))
        Surface(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            shape = RectangleShape,
            color = Color.Blue,
            contentColor = Color.White
        ){
            Text(
                modifier= Modifier.padding(12.dp),
                text = "%.2f".format(totalPrice)
            )
        }

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Viikkotehtava2Theme {
        ElectricityPrice()
        //Greeting("Android")
    }
}