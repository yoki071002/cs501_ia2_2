package com.example.ia2_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ia2_2.ui.theme.Ia2_2Theme
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ia2_2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier=Modifier.padding(innerPadding)) {
                        ToggleCardScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun ToggleCard(modifier: Modifier=Modifier){
    // message details & control the state
    var isToggled by rememberSaveable { mutableStateOf(false) }
    val message = "Ca va?"
    val joke = "Life is pain au chocolat"
    val currentMessage = if (isToggled) joke else message

    Card(
        modifier = modifier
            .size(250.dp, 150.dp)
            .clickable {
                isToggled = !isToggled
            }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = currentMessage,
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun ToggleCardScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ToggleCard()
    }
}

@Preview(showBackground=true)
@Composable
fun ToggleCardScreenPreview() {
    Ia2_2Theme{
        ToggleCardScreen()
    }
}