package net.tubalcain.interfacesmultiplataforma.clase09.hora1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Clase 09 · Hora 1 · El perfil solo se conserva en memoria.
data class Perfil(val nombre: String)

internal fun errorNombre(texto: String): String? {
    val n = texto.trim().length
    return when {
        n == 0 -> "Escribe un nombre"
        n < 2 -> "Usa al menos dos caracteres"
        else -> null
    }
}

@Composable
fun EditorPerfil() {
    MaterialTheme {
        PantallaPerfil()
    }
}

@Composable
private fun PantallaPerfil() {
    // Diapositivas 3–4. El campo y la copia confirmada tienen vidas distintas.
    var guardado by remember { mutableStateOf(Perfil("Ana")) }
    var nombre by remember { mutableStateOf(guardado.nombre) }
    var confirmar by remember { mutableStateOf(false) }

    // Estos valores se calculan de nuevo cuando cambia el borrador.
    val limpio = nombre.trim()
    val error = errorNombre(nombre)
    val hayCambios = limpio != guardado.nombre
    val puedeGuardar = error == null && hayCambios

    // Diapositivas 5–8 y 15. Restaurar y Vaciar solo modifican el borrador.
    Scaffold(
        topBar = {
            BarraPerfil(
                onRestaurar = { nombre = guardado.nombre },
                onVaciar = { nombre = "" }
            )
        }
    ) { margen ->
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(margen)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Perfil guardado: ${guardado.nombre}")

            // Diapositivas 9–11. El error siempre se explica con texto.
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                singleLine = true,
                isError = error != null,
                supportingText = { if (error != null) Text(error) }
            )
            Button(enabled = puedeGuardar, onClick = { confirmar = true }) {
                Text("Guardar")
            }
        }
    }

    // Diapositivas 12–13. Solo Confirmar modifica el perfil.
    if (confirmar) {
        DialogoPerfil(
            nuevo = limpio,
            alCancelar = { confirmar = false },
            alAceptar = {
                guardado = guardado.copy(nombre = limpio)
                nombre = guardado.nombre
                confirmar = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BarraPerfil(onRestaurar: () -> Unit, onVaciar: () -> Unit) {
    var abierto by remember { mutableStateOf(false) }
    TopAppBar(
        title = { Text("Editar perfil") },
        actions = {
            Box {
                TextButton(onClick = { abierto = true }) { Text("Opciones") }
                DropdownMenu(
                    expanded = abierto,
                    onDismissRequest = { abierto = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Restaurar") },
                        onClick = {
                            abierto = false
                            onRestaurar()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Vaciar") },
                        onClick = {
                            abierto = false
                            onVaciar()
                        }
                    )
                }
            }
        }
    )
}

@Composable
private fun DialogoPerfil(nuevo: String, alCancelar: () -> Unit, alAceptar: () -> Unit) {
    AlertDialog(
        onDismissRequest = alCancelar,
        title = { Text("¿Guardar cambios?") },
        text = { Text("Nuevo nombre: $nuevo") },
        confirmButton = {
            TextButton(onClick = alAceptar) { Text("Confirmar") }
        },
        dismissButton = {
            TextButton(onClick = alCancelar) { Text("Cancelar") }
        }
    )
}
