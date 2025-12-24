package com.example.ca2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun DisplayScreen(name: String?, quantity: Int?){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize().background(Color.Yellow)
    ) {
        Text("Product Name: $name", color = Color.Green, modifier = Modifier.background(Color.Yellow))
        Text("Quantity: $quantity",color = Color.Green, modifier = Modifier.background(Color.Yellow))
    }
}