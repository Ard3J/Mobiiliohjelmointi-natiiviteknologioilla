package com.example.milestokilometers

import android.inputmethodservice.Keyboard
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.milestokilometers.ui.theme.MilesToKilometersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MilesToKilometersTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MilesToKilometersScreen(
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}

@Composable
fun MilesToKilometersScreen(
    modifier: Modifier = Modifier
) {
    var milesText by remember {
        mutableStateOf("")
    }
    val miles: Double? = milesText.toDoubleOrNull()
    val kilometers: Double? =
        if (miles != null && miles > 0.0) {
            miles * 1.609
        } else {
            null
        }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.heading),
            style = MaterialTheme.typography.titleLarge
        )
        OutlinedTextField(
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            singleLine = true,
            value = milesText,
            onValueChange = {newValue: String -> milesText = newValue},
            label = {
                Text(text = stringResource(R.string.miles_label))
            },
            modifier = Modifier.fillMaxWidth()
        )
        if (kilometers != null) {
            Text(
                text = "%.2f".format(kilometers),
                style = MaterialTheme.typography.bodyLarge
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
    MilesToKilometersTheme {
        Greeting("Android")
    }
}