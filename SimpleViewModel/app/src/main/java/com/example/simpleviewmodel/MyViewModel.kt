package com.example.simpleviewmodel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MyViewModel : ViewModel() {
    var count by mutableStateOf(0)
        private set
        //Asettaa muuttajan yksityiseksi, muttaminen vain funktion sisältä

    fun increment() {
        count++
    }
}