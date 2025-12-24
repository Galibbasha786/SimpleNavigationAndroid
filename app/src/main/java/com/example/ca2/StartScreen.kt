package com.example.ca2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.ca2.ui.theme.CA2Theme

@Composable
fun StartScreen(nav:NavHostController){
  var Productname by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var msg by remember { mutableStateOf("") }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize().background(Color.Yellow).padding(3.dp)
    ) {
        Text("E-Commerce-Platform")
        OutlinedTextField(
            value = Productname,
            onValueChange = {Productname=it},
            label = {Text("Enter name")}
        )
        OutlinedTextField(
            value = quantity,
            onValueChange = {quantity=it},
            label = {Text("Enter name")}
        )
        Button(onClick = {
            var qunt=quantity.toInt()
            if(qunt<=0){
                msg="Qunatity should be greater than Zero"
            }
            else{
                nav.navigate("display/$Productname/$qunt")
            }
        }) {
            Text("Submit Details")
        }
        Text(msg)
    }
}