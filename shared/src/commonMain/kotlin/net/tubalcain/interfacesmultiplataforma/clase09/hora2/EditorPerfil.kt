package net.tubalcain.interfacesmultiplataforma.clase09.hora2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.ImeAction

// Clase 09 · Hora 2 · El perfil solo se conserva en memoria.
data class Perfil(val nombre: String)

internal fun errorNombre(texto: String): String? {
    val n = texto.trim().length
    return when {
        n == 0 -> "Escribe un nombre"
        n < 2 -> "Usa al menos dos caracteres"
        n > 20 -> "Máximo 20 caracteres"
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
    var anterior by remember { mutableStateOf<Perfil?>(null) }

    // Estos valores se calculan de nuevo cuando cambia el borrador.
    val limpio = nombre.trim()
    val error = errorNombre(nombre)
    val hayCambios = limpio != guardado.nombre
    val puedeGuardar = error == null && hayCambios

    // Diapositivas 17–22. El botón y la tecla Hecho comparten la acción.
    val longitud = limpio.length
    val ayuda = error ?: "$longitud de 20 caracteres"
    val pedirConfirmacion: () -> Unit = {
        if (puedeGuardar) confirmar = true
    }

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
                supportingText = { Text(ayuda) },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { pedirConfirmacion() })
            )
            Button(enabled = puedeGuardar, onClick = pedirConfirmacion) {
                Text("Guardar")
            }

            // Diapositivas 24–26. Deshacer solo está disponible sin borrador pendiente.
            anterior?.let { previo ->
                Card(Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Guardado: ${guardado.nombre}", Modifier.weight(1f))
                        TextButton(
                            // Se compara el valor literal para proteger también los espacios.
                            enabled = nombre == guardado.nombre,
                            onClick = {
                                guardado = previo
                                nombre = previo.nombre
                                anterior = null
                            }
                        ) { Text("Deshacer") }
                    }
                }
            }
        }
    }

    // Diapositivas 12–13. Solo Confirmar modifica el perfil.
    if (confirmar) {
        DialogoPerfil(
            nuevo = limpio,
            alCancelar = { confirmar = false },
            alAceptar = {
                // Diapositiva 23. La copia debe hacerse ANTES de sustituir el perfil.
                anterior = guardado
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
