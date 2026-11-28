package com.example.fahreinheit_celsius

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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fahreinheit_celsius.ui.theme.FahreinheitCelsiusTheme
import java.text.DecimalFormat
import kotlin.math.ceil

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FahreinheitCelsiusTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FahrenheitCelsiusScreen(
                        modifier = Modifier.padding(innerPadding)
                    )


                }
            }
        }
    }
}

@Composable
fun FahrenheitCelsiusScreen(
    modifier: Modifier = Modifier
) {
    var showKelvinDialog by remember { mutableStateOf(false)}
    var temperature by remember {
        mutableStateOf("")
    }
    var conversionMode by remember {
        mutableStateOf(0)
    }
    var roundUp by remember{mutableStateOf(false)}
    val temperatureValue: Float? = temperature.toFloatOrNull()
    val result: Float? =
        if (temperatureValue != null) {
            when (conversionMode) {
                0 -> (temperatureValue - 32f) / 1.8f
                1 -> temperatureValue * 1.8f + 32f
                else -> null
            }
        }
        else {
            null
        }
    val displayedResult: Double? =
        if(result != null) {
            if (roundUp) {
                ceil(result.toDouble())
            }
            else {
                result.toDouble()
            }
        }
        else {
            null
        }
    val df = DecimalFormat("#.##")
    val resultText =
        if (displayedResult != null) {
            df.format(displayedResult)
        }
        else {
            ""
        }
        if (result != null) {
            df.format(result)
        }
        else {
            ""
        }
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.padding(8.dp)
    ) {
        Text(
            text = "Fahrenheit/Celsius",
            color = MaterialTheme.colorScheme.primary,
            fontSize = MaterialTheme.typography.titleLarge.fontSize,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = temperature,
            onValueChange = {newValue ->
                temperature = newValue
            },
            label = {
                Text("Temperature")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            )
        )
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = conversionMode == 1,
                onClick = {
                    conversionMode = 1
                }
            )
            Text("Celsius to Fahrenheit")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = conversionMode == 0,
                onClick = {
                    conversionMode = 0
                }
            )
            Text("Fahrenheit to Celsius")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = conversionMode == 2,
                onClick = {
                    showKelvinDialog = true
                    conversionMode = 2
                }
            )
            Text("To Kelvin")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = roundUp,
                onCheckedChange = {newValue: Boolean ->
                    roundUp = newValue
                }
            )
            Text("Round result up to whole degrees")
        }
        Text(text = resultText)
    }
    if (showKelvinDialog) {
        AlertDialog(
            onDismissRequest = {
                showKelvinDialog = false
            },
            title = {
                Text("Kelvin")
            },
            text = {
                Text("Toimintoa ei tueta vielä!")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showKelvinDialog = false
                    }
                ) {
                    Text(text = "OK")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FahreinheitCelsiusTheme {

    }
}