package net.tubalcain.kotlinpracticas.ejemplos

data class Alumno(
    val nombre: String,
    val apellidos: String,
    var estatura: Double,
    var peso: Int,
    var domicilio: String,
    var matriculado: Boolean = true,
    var curso: Int
)

fun main() {
    val nombre: String = "Juan"
    val apellidos: String = "Gonzalez Diaz"
    var peso: Int = 83
    var estatura: Double = 1.75
    var domicilio: String = "Avda. Libertad, 8"
    val curso = 4

    val alumno = Alumno(
        nombre = nombre,
        apellidos = apellidos,
        peso = peso,
        estatura = estatura,
        domicilio = domicilio,
        curso = curso
    )

    println("Datos del alumno:")
    println(alumno)
}