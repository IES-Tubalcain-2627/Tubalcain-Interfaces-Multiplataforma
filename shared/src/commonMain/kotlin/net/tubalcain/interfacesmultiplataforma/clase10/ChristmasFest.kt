package net.tubalcain.interfacesmultiplataforma.actividad04

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Actividad 04. Conserva una captura del estado inicial antes de editar.
private const val PRECIO = 12
private data class Reserva(val nombre: String, val entradas: Int)

@Composable
fun ChristmasFest() {
    var nombre by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("1") }
    var reserva by remember { mutableStateOf<Reserva?>(null) }
    var estado by remember { mutableStateOf("") }
    val numero = cantidad.toIntOrNull() ?: 0

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
            Column(Modifier.systemBarsPadding().width(440.dp).padding(8.dp)) {
                Text("Christmas Fest", color = Color(0xFFBBBBBB), fontSize = 12.sp)
                Text("12 € por entrada", color = Color(0xFFBBBBBB), fontSize = 10.sp)
                TextField(value = nombre, onValueChange = { nombre = it })
                TextField(value = cantidad, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), onValueChange = { cantidad = it })
                Text("Total: ${numero.toLong() * PRECIO} €", fontSize = 11.sp)
                Row {
                    Button(onClick = {
                        reserva = Reserva(nombre, numero)
                        estado = if (numero == 0) "Error 001" else ""
                    }) { Text("OK") }
                    Button(onClick = {
                        reserva = null
                        nombre = ""
                        cantidad = "1"
                        estado = ""
                    }) { Text("X") }
                }
                Text(estado, color = Color.Red)
                if (reserva != null) Text("●", color = Color.Green)
            }
        }
    }
}
