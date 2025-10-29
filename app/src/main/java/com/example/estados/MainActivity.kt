package com.example.estados

import android.R.attr.button
import android.R.attr.value
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.estados.ui.theme.EstadosTheme
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { EstadosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    InfiniteTransition()
                }
            }
        }

    }
}



/*
@Composable
fun MyCenter() {
    var nombreText by remember { mutableStateOf("") }
    var dniText by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = nombreText,
            onValueChange = { newValue ->
                nombreText = newValue.replace("\n","")
            },
            label = { Text("Ingresar su nombre") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(onDone = {
                val focusMaanager = null
                focusMaanager.clearFocus()
            })
        )

        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = dniText,
            onValueChange = { newValue ->
                val filteredValue = newValue.filter { it.isDigit() }
                if (filteredValue.length <= 8) {
                    dniText = filteredValue
                }
            },
            label = { Text("Ingresar DNI (8 dígitos)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            trailingIcon = {
                Text(text = "${dniText.length} / 8")
            }
        )
    }
}

private fun Nothing?.clearFocus() {
    TODO("Not yet implemented")
}*/

/*
fun MyTextField(modifier: Modifier = Modifier){
    Column(modifier = modifier) { /*
        var myText by remember { mutableStateOf("") }
        TextField(value=myText, onValueChange = {myText =
        if(it.contains("a")){it.replace(oldValue = "a",
            newValue = "")}
        else{it}
        }, label = {Text("ingrese su nombre")})
        */
        var myText by remember { mutableStateOf("") }
        TextField(value = myText, onValueChange = {myText=it},
            label = {Text("ingresar su nombre")})
    }
}*/

/*
@Composable
fun ToDoListExample(){
    val taskList = rememberSaveable { mutableStateListOf("Tarea 1") }
    Column (Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = {
                val newTaskId = taskList.size + 1
                taskList.add("Tarea $newTaskId")
            }
        ) { Text(text = "Agregar") }
        taskList.forEach { task -> Text(text = task) }
    }
}*/
//@Preview(showBackground = true)
//@Composable
//fun ToDoListExamplePreview() {
  //  EstadosTheme { MyAnimatedVisibility() }
//}




/*
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EstadosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    StateExample()
                }
            }
        }
    }
}

@Composable
fun StateExample(){
    var cont by rememberSaveable{ mutableStateOf(0) }

    Column (
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { cont += 1 }) {
            Text(text = "Pulsar")
        }
        Text(text = "ha sido pulsado $cont veces")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EstadosTheme {
        StateExample()
    }
}*/