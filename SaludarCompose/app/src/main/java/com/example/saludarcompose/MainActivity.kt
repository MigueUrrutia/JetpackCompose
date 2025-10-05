package com.example.saludadorcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SaludadorApp()
                }
            }
        }
    }
}

@Composable
fun SaludadorApp() {
    var nombre by remember { mutableStateOf(TextFieldValue("")) }
    var mostrarSaludo by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Bienvenido al saludador", fontSize = 22.sp)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Escribe tu nombre") }
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = { mostrarSaludo = true }) {
            Text("Saludar")
        }

        Spacer(Modifier.height(20.dp))

        if (mostrarSaludo) {
            if (nombre.text.isNotEmpty()) {
                Text("¡Hola, ${nombre.text}!", fontSize = 26.sp, color = MaterialTheme.colorScheme.primary)
            } else {
                Text("Por favor, escribe tu nombre.", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSaludadorApp() {
    MaterialTheme {
        SaludadorApp()
    }
}
