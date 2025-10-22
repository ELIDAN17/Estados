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

@Composable
fun AnimatedVisibility(showView: View){
            Box(modifier = Modifier.fillMaxSize().height(150.dp)
                .background(Color.Red))
}

@Preview(showBackground = true)
@Composable
fun AnimatedVisibilityPreview() {
    AnimatedVisibility(
        showView = TODO()
    )
}