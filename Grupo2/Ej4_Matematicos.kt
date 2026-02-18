/**
 * Ejercicio 4: Operadores Matemáticos
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase Operaciones con métodos para realizar operaciones matemáticas
 * básicas como suma, resta, multiplicación y división, así como operaciones con múltiplos.
 * El programa luego muestra los resultados de estas operaciones.
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo2expo

class Operaciones {

    fun suma(a: Int, b: Int): Int {
        return a + b
    }

    fun resta(a: Int, b: Int): Int {
        return a - b
    }

    fun multiplicacion(a: Int, b: Int): Int {
        return a * b
    }

    fun division(a: Int, b: Int): Int {
        return a / b
    }

    fun division2(a: Double, b: Double): Double {
        return a / b
    }

    fun multiplo(a: Int, b: Int, c: Int): Int {
        return a + b * c
    }

    fun multiplo2(a: Int, b: Int, c: Int): Int {
        return a - b / c
    }
}

fun main(){
    val op = Operaciones()

    println("Suma: ${op.suma(8,8)}")
    println("Resta: ${op.resta(8,8)}")
    println("Multiplicacion: ${op.multiplicacion(8,8)}")
    println("Division: ${op.division(8,8)}")
    println("Division 2: ${op.division2(8.0,7.0)}")
    println("Multiplo: ${op.multiplo(8,4, 7)}")
    println("Multiplo 2: ${op.multiplo2(1,8, 8)}")
}