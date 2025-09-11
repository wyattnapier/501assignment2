package com.example.assign2_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.assign2_1.ui.theme.Assign2_1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assign2_1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding).fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally) {
                        ColorCard(
                            color = Color.Red,
                            label = "Red",
                            modifier = Modifier.padding(2.dp).size(100.dp)
                        )
                        ColorCard(
                            color = Color.Green,
                            label = "Green",
                            modifier = Modifier.padding(16.dp, 8.dp).size(50.dp)
                                .border(width = 1.dp, color = Color.Black)
                        )
                        ColorCard(
                            color = Color.Blue, label = "Blue", modifier = Modifier.clip(
                                RoundedCornerShape(16.dp)
                            )
                        )
                    }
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
    Box(modifier = modifier.background(color = color).padding(2.dp).size(50.dp), contentAlignment = Alignment.Center) {
        Text(text=label)
    }
}

@Preview(showBackground = true)
@Composable
fun TestColorCard() {
    Column(modifier = Modifier.padding(8.dp).fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally) {
        ColorCard(
            color = Color.Red,
            label = "Red",
            modifier = Modifier.padding(2.dp).size(100.dp)
        )
        ColorCard(
            color = Color.Green,
            label = "Green",
            modifier = Modifier.padding(16.dp, 20.dp).size(50.dp)
                .border(width = 1.dp, color = Color.Black)
        )
        ColorCard(
            color = Color.Blue, label = "Blue", modifier = Modifier.clip(
                RoundedCornerShape(16.dp)
            )
        )
    }
}