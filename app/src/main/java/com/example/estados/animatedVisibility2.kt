package com.example.estados

import android.view.View
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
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
import androidx.compose.animation.AnimatedVisibility

@Composable
fun AnimatedVisibility(modifier: Modifier = Modifier){
    var showView by remember { mutableStateOf(true) }
    Column(modifier = Modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(50.dp))
        Button(onClick = { showView=!showView }){ if(showView) Text("Mostrar/Ocultar") }
        Spacer(Modifier.height(50.dp))
        AnimatedVisibility(showView) {
            Box(
                modifier = Modifier.fillMaxWidth().height(150.dp)
                    .background(Color.Red)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AnimatedVisibilityPreview() {

}