package net.tubalcain.kotlinpracticas.actividad03.ejercicio02

data class Cancion(
    val titulo: String,
    val segundos: Int,
    val favorita: Boolean
)

fun main() {
    val canciones = listOf(
        Cancion("Aurora", 180, true),
        Cancion("Bruma", 240, false),
        Cancion("Norte", 120, true),
        Cancion("Eco", 210, false)
    )

    // Desarrolla aquí el ejercicio.
}