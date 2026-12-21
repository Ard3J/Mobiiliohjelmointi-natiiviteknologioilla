package com.example.viikkotehtava5

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class BMIViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
        private set
    var weightInput by mutableStateOf("")
        private set
    val height: Float
        get() = heightInput.toFloatOrNull() ?: 0.0f
    val weight: Float
        get() = weightInput.toFloatOrNull() ?: 0.0f
    val bmi: Float
        get() = if (weight > 0 && height > 0) weight / (height * height) else 0.0f
    val formatter = DecimalFormat("0.00")
    val bmiFormatted: String
        get() = formatter.format(bmi)

    fun setHeight(value: String) {
        heightInput = value.replace(',', '.')
    }
    fun setWeight(value: String) {
        weightInput = value.replace(',', '.')
    }
}