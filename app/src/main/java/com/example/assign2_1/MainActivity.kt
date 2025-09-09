package com.example.assign2_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.assign2_1.ui.theme.Assign2_1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assign2_1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ColorCard(color = Color.Red, label = "Red")
                    ColorCard(color = Color.Green, label = "Green")
                    ColorCard(color = Color.Blue, label = "Blue")
                }
            }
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
    Assign2_1Theme {
        Greeting("Android")
    }
}

@Composable
fun ColorCard(color: Color, label: String, modifier: Modifier = Modifier) {
    Box(modifier = modifier.background(color = color), contentAlignment = Alignment.Center) {
        Text(text=label)
    }
}

@Preview(showBackground = true)
@Composable
fun TestColorCard() {
    ColorCard(color = Color.Red, label = "Red")
}