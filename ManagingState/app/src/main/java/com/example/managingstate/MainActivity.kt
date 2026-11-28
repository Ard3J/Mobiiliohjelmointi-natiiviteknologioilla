package com.example.managingstate

import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.managingstate.ui.theme.ManagingStateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyComponent()
//            ManagingStateTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//               }
//            }
        }
    }
}

@Composable
fun MyComponent() {
    //var count: Int = 0;
    var count1 by remember { mutableStateOf(0) }
    var count2 = remember { mutableIntStateOf(0) }
    var count3 = rememberSaveable() {mutableStateOf(0)}

    Log.d("Initial count", count1.toString())
    Button(
        modifier = Modifier.padding(all = 40.dp).fillMaxWidth(),
        onClick = {
            //count1++
            //count2.value++
            count3.value++
            Log.d("Click count", count1.toString())
        }
    ) {
        //Text("Count $count1")
        //Text("Count ${count2.value}")
        Text("Count ${count3.value}")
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
    ManagingStateTheme {
        MyComponent()
        //Greeting("Android")
    }
}