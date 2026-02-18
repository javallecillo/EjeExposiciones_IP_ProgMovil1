/**
 * Ejercicio 4: Clases y Funciones
 * Descripción: Este ejercicio consiste en crear una clase "Estudiante" con atributos para el nombre y las notas de tres materias.
 * Luego, se deben implementar funciones para calcular el promedio de las notas, determinar si el estudiante aprobó o no (promedio >= 60),
 * y mostrar la información del estudiante.
 * Fecha: 16/02/2026
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo1expo

class Estudiante(val nombre: String?, var nota1: Double, var nota2: Double, var nota3: Double) {

    fun calcularPromedio(): Double {
        return (nota1 + nota2 + nota3) / 3
    }

    fun aprobo(): Boolean {
        return calcularPromedio() >= 60
    }

    fun mostrarInformacion() {
        println("Estudiante: $nombre")
        println("Nota 1: $nota1")
        println("Nota 2: $nota2")
        println("Nota 3: $nota3")
        println("Promedio: ${calcularPromedio()}%")
        println("Aprobo: ${aprobo()}")
    }
}

fun main() {
    print("Ingrese el nombre del estudiante: ")
    val nombre = readln().toString()
    println("\nIngrese las notas del estudiante")
    print("Nota 1: ")
    val nota1 = readln().toDouble()
    print("Nota 2: ")
    val nota2 = readln().toDouble()
    print("Nota 3: ")
    val nota3 = readln().toDouble()

    val estudiante = Estudiante(nombre, nota1, nota2, nota3)
    println("\nInformacion del estudiante")
    estudiante.mostrarInformacion()
}