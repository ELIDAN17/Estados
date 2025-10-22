package com.example.estados
import android.R
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
/*
@Composable
fun MyCrossfade(){
    var currentScreen by remember { mutableStateOf("Bienvenido") }
    Column(modifier = Modifier.fillMaxSize()) {
        Row(modifier = Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly) {
            Text("Bienvenido", modifier = Modifier.clickable{currentScreen = "Bienvenido"})
            Text("Casa", modifier = Modifier.clickable{currentScreen = "Casa"})
        }
        Crossfade(targetState = currentScreen, modifier = Modifier.fillMaxSize()){
            screen -> when(screen){
            "Bienvenido" -> BienvenidoScreen()
            "Casa" -> CasaScreen()
            }
        }
    }
}
@Composable
fun CasaScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(30.dp).background(Color.Green),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text("CASA SCREEN", color = Color.Black)
    }
}
@Composable
fun BienvenidoScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(30.dp).background(Color.Cyan),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text("BIENVENIDO SCREEN", color = Color.Black)
    }
}

@Preview(showBackground = true)
@Composable
fun MyCrossfadePreview() {
    MyCrossfade()
}*/