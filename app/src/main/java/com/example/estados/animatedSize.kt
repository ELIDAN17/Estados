package com.example.estados

import androidx.compose.animation.animateColorAsState // Importación CLAVE para la animación
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateOffsetAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun follAnimateAsState(modifier: Modifier = Modifier) {
    var isSelected by remember { mutableStateOf(false) }
    val animatedColor by animateColorAsState(
        targetValue = if (isSelected) Color.Red else Color.Blue,
        animationSpec = tween(durationMillis = 1000)
    )
    val animatedSize by animateDpAsState(targetValue = if (isSelected)
    300.dp else 150.dp)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        Spacer(Modifier.height(32.dp))
        Button(
            onClick = { isSelected = !isSelected }
        ) {
            Text(text = if (isSelected) "Deseleccionar" else "Seleccionar")
        }
        Spacer(Modifier.height(32.dp))
        Box(
            modifier = Modifier
                .size(150.dp)
                .background(animatedColor)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun follAnimateAsStatePreview() {
    follAnimateAsState()
}