package com.example.estados

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState // Importación CLAVE para la animación
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateOffsetAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AnimateContentSize(modifier: Modifier = Modifier){
    var expanded:Boolean by remember { mutableStateOf(false) }
    Box(Modifier.fillMaxWidth().background(Color.Red).animateContentSize().height(if (expanded) 400.dp else 200.dp)
        .clickable{expanded=!expanded}, contentAlignment = Alignment.Center){ Text("Hola") }
}

@Preview(showBackground = true)
@Composable
fun FullAnimateContenSizetPreview() {
    AnimateContentSize()
}