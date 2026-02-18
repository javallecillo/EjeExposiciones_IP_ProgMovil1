/**
 * Ejercicio 1: Funciones
 * Fecha: 16/06/2024
 * Descripción: Ejemplos de funciones para operaciones matemáticas
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo1expo

fun main() {
    print("Ingrese el numero 1: ")
    val numero1 : Int = readln().toInt()

    print("Ingrese el numero 2: ")
    val numero2 : Int = readln().toInt()

    println("Suma: ${suma(numero1, numero2)}")
    println("Resta: ${resta(numero1, numero2)}")
    println("Multiplicacion: ${multiplicacion(numero1, numero2)}")
    println(division(numero1, numero2))
}

fun suma(a: Int, b: Int): Int {
    return a + b
}

fun resta(a: Int, b: Int): Int {
    return a - b
}

fun multiplicacion(a: Int, b: Int): Int {
    return a * b
}

fun division(a: Int, b: Int) {
    if (b == 0) {
        print("Error: No se puede dividir por cero.")
    } else {
        print(a.toDouble() / b.toDouble())
    }
}
